import io
import json
import tempfile
import unittest
from pathlib import Path
from unittest.mock import patch
from urllib.error import URLError

from scripts import update_progress as tracker


class ProgressTests(unittest.TestCase):
    def setUp(self):
        temp = tempfile.TemporaryDirectory()
        self.addCleanup(temp.cleanup)
        self.root = Path(temp.name)
        self.readme = self.root / "README.md"
        self.prefix = b"Intro \xc3\xa9\r\n"
        self.suffix = b"\r\n## LeetCode Topics\nNo terminal newline"
        self.write_block(tracker.START_MARKER + "\r\nold\r\n" + tracker.END_MARKER)
        for name, path in [("ROOT", self.root), ("README", self.readme)]:
            binding = patch.object(tracker, name, path)
            binding.start()
            self.addCleanup(binding.stop)

    def write_block(self, block):
        self.readme.write_bytes(self.prefix + block.encode() + self.suffix)

    def test_count_problem_folders(self):
        for name in ["1-one/a.java", "1-one/b.java", "0002-two/z.java",
                     "3-empty/README.md", "scripts/code.java", "4-nested/src/n.java"]:
            path = self.root / name
            path.parent.mkdir(exist_ok=True, parents=True)
            path.touch()
        self.assertEqual(tracker.count_documented_solutions(), 2)

    def test_update_and_noop(self):
        data = {"data": {"matchedUser": {"submitStats": {
            "acSubmissionNum": [{"difficulty": "All", "count": 42}]}}}}
        with patch.object(tracker, "urlopen", return_value=io.BytesIO(json.dumps(data).encode())):
            tracker.main()
        result = self.readme.read_bytes()
        self.assertIn(b"**LeetCode profile** | **42**", result)
        self.assertIn(b"**Documented solutions** | **0**", result)
        self.assertTrue(result.startswith(self.prefix))
        self.assertTrue(result.endswith(self.suffix))
        with patch.object(tracker, "datetime") as clock, patch.object(Path, "write_bytes") as write:
            self.assertFalse(tracker.update_readme(42, 0))
            clock.now.assert_not_called()
            write.assert_not_called()
        self.assertEqual(result, self.readme.read_bytes())
        self.assertTrue(tracker.update_readme(42, 1))
        self.assertIn(b"**Documented solutions** | **1**", self.readme.read_bytes())

    def test_invalid_markers(self):
        start, end = tracker.START_MARKER, tracker.END_MARKER
        for block in [start, end, start + start + end, start + end + end, end + start]:
            with self.subTest(block=block):
                self.write_block(block)
                before = self.readme.read_bytes()
                with self.assertRaises(RuntimeError):
                    tracker.update_readme(1, 2)
                self.assertEqual(self.readme.read_bytes(), before)

    def test_api_errors_preserve_readme(self):
        before = self.readme.read_bytes()
        responses = [b"invalid JSON", b"null", b'{"data":{"matchedUser":null}}']
        for totals in [[], [False], [-1], ["42"], [1, 2], [None]]:
            rows = [{"difficulty": "All", "count": n} for n in totals]
            data = {"data": {"matchedUser": {"submitStats": {"acSubmissionNum": rows}}}}
            responses.append(json.dumps(data).encode())
        responses.append(json.dumps({**data, "errors": [{"message": "partial"}]}).encode())
        for raw in responses:
            with self.subTest(raw=raw), patch.object(tracker, "urlopen", return_value=io.BytesIO(raw)):
                with self.assertRaises(RuntimeError):
                    tracker.main()
                self.assertEqual(self.readme.read_bytes(), before)
        with patch.object(tracker, "urlopen", side_effect=URLError("offline")):
            with self.assertRaises(RuntimeError):
                tracker.main()
        self.assertEqual(self.readme.read_bytes(), before)
