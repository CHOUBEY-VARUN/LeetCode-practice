import os
from pathlib import Path
import shutil
import subprocess
import tempfile
import unittest

from scripts import update_progress as tracker


def git(repo, *args):
    return subprocess.run(["git", *args], cwd=repo, check=True, text=True,
                          capture_output=True).stdout.strip()


class PublishTests(unittest.TestCase):
    def setUp(self):
        temp = tempfile.TemporaryDirectory()
        self.addCleanup(temp.cleanup)
        root = Path(temp.name)
        self.origin = root / "origin.git"
        self.writer = root / "writer"
        self.bot = root / "bot"
        git(root, "init", "--bare", "-b", "main", str(self.origin))
        git(root, "clone", str(self.origin), str(self.writer))
        self.identify(self.writer)
        scripts = self.writer / "scripts"
        scripts.mkdir()
        source = Path(tracker.__file__).parent
        shutil.copy(source / "publish_progress.sh", scripts)
        shutil.copy(source / "update_progress.py", scripts / "tracker.py")
        # Exercise the actual generator offline. Advance origin after generation
        # but before the bot pushes, on the number of attempts selected by the test.
        (scripts / "update_progress.py").write_text("""\
import os
from pathlib import Path
import subprocess
import tracker

tracker.fetch_leetcode_total = lambda: 10
tracker.main()
writer = Path(os.environ["TEST_WRITER"])
number = len(list(writer.glob("*-incoming"))) + 1
if number <= int(os.environ["TEST_RACES"]):
    folder = writer / f"{number}-incoming"
    folder.mkdir()
    (folder / "solution.java").touch()
    with (writer / "README.md").open("a") as readme:
        readme.write(f"Topic {number}\\n")
    for args in [["add", "."], ["commit", "-m", f"LeetHub {number}"], ["push"]]:
        subprocess.run(["git", *args], cwd=writer, check=True)
""")
        (self.writer / "README.md").write_text(
            f"{tracker.START_MARKER}\n{tracker.END_MARKER}\n## Topics\n")
        git(self.writer, "add", ".")
        git(self.writer, "commit", "-m", "initial")
        git(self.writer, "push", "-u", "origin", "main")
        git(root, "clone", "--depth=1", self.origin.as_uri(), str(self.bot))
        self.identify(self.bot)

    def identify(self, repo):
        git(repo, "config", "user.name", "Test")
        git(repo, "config", "user.email", "test@example.org")

    def publish(self, races):
        return subprocess.run(["bash", "scripts/publish_progress.sh"], cwd=self.bot,
                              env=dict(os.environ, TEST_WRITER=str(self.writer), TEST_RACES=str(races)),
                              text=True, stdout=subprocess.PIPE, stderr=subprocess.STDOUT)

    def test_retry_regenerates_then_noop(self):
        run = self.publish(1)
        self.assertEqual(run.returncode, 0, run.stdout)
        self.assertIn("attempt 2/4", run.stdout)
        self.assertIn("[rejected]", run.stdout)
        tip = git(self.origin, "rev-parse", "main")
        self.assertEqual(git(self.origin, "rev-parse", "main^"), git(self.writer, "rev-parse", "HEAD"))
        readme = git(self.origin, "show", "main:README.md")
        self.assertIn("**Documented solutions** | **1**", readme)
        self.assertTrue(readme.endswith("## Topics\nTopic 1"))
        run = self.publish(0)
        self.assertEqual(run.returncode, 0, run.stdout)
        self.assertEqual(git(self.origin, "rev-parse", "main"), tip)

    def test_exhaustion(self):
        run = self.publish(4)
        self.assertNotEqual(run.returncode, 0)
        self.assertIn("rejected on all four attempts", run.stdout)
        self.assertEqual(git(self.origin, "rev-parse", "main"), git(self.writer, "rev-parse", "HEAD"))

    def test_permission_failure(self):
        hook = self.origin / "hooks/pre-receive"
        hook.write_text("#!/bin/sh\necho 'denied by policy' >&2\nexit 1\n")
        hook.chmod(0o755)
        run = self.publish(0)
        self.assertNotEqual(run.returncode, 0)
        self.assertIn("denied by policy", run.stdout)
        self.assertNotIn("attempt 2/4", run.stdout)
