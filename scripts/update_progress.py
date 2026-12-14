
import json
import re
import sys
from datetime import datetime, timezone
from pathlib import Path
from urllib.request import Request, urlopen
from urllib.error import HTTPError, URLError

# Repository configuration
ROOT = Path(__file__).resolve().parent.parent
README = ROOT / "README.md"

LEETCODE_USERNAME = "VarunCode21"

START_MARKER = "<!-- LEETCODE_PROGRESS_START -->"
END_MARKER = "<!-- LEETCODE_PROGRESS_END -->"


def fetch_leetcode_total():
    """Fetch the total number of solved problems from LeetCode."""

    query = """
    query userProgress($username: String!) {
        matchedUser(username: $username) {
            submitStats {
                acSubmissionNum {
                    difficulty
                    count
                }
            }
        }
    }
    """

    variables = {
        "username": LEETCODE_USERNAME
    }

    payload = {
        "query": query,
        "variables": variables
    }

    request = Request(
        "https://leetcode.com/graphql",
        data=json.dumps(payload).encode("utf-8"),
        headers={
            "Content-Type": "application/json",
            "User-Agent": "Mozilla/5.0",
            "Referer": f"https://leetcode.com/{LEETCODE_USERNAME}/"
        },
        method="POST"
    )

    try:
        with urlopen(request, timeout=30) as response:
            data = json.loads(response.read().decode("utf-8"))

        if data.get("errors"):
            raise RuntimeError("LeetCode returned GraphQL errors.")
        counts = data["data"]["matchedUser"]["submitStats"]["acSubmissionNum"]
        if not isinstance(counts, list):
            raise ValueError("Expected a list of submission counts.")
        totals = [row["count"] for row in counts if row["difficulty"] == "All"]
        if len(totals) != 1 or type(totals[0]) is not int or totals[0] < 0:
            raise ValueError("Expected one nonnegative integer total.")
        return totals[0]

    except (HTTPError, URLError, TimeoutError, ValueError, AttributeError,
            KeyError, TypeError) as error:
        raise RuntimeError(
            f"Could not fetch LeetCode progress: {error}"
        ) from error


def count_documented_solutions():
    """Count problem folders containing at least one Java file."""

    count = 0

    for folder in ROOT.iterdir():

        if not folder.is_dir():
            continue

        if not re.match(r"^\d{1,5}-.+", folder.name):
            continue

        if any(path.is_file() for path in folder.glob("*.java")):
            count += 1

    return count


def update_readme(leetcode_total, documented_total):
    """Replace only the progress section in README.md."""

    readme = README.read_bytes().decode("utf-8")

    if readme.count(START_MARKER) != 1:
        raise RuntimeError("Start marker missing or duplicated.")

    if readme.count(END_MARKER) != 1:
        raise RuntimeError("End marker missing or duplicated.")

    start = readme.index(START_MARKER)
    end = readme.index(END_MARKER)
    if end < start:
        raise RuntimeError("Progress markers are out of order.")
    end += len(END_MARKER)
    current = readme[start:end]
    timestamp = re.search(r"^\*Last updated: (\d{4}-\d\d-\d\d \d\d:\d\d UTC)\*\r?$",
                          current, re.MULTILINE)

    template = f"""{START_MARKER}
## LeetCode Progress

| Metric | Count | Meaning |
| --- | ---: | --- |
| **LeetCode profile** | **{leetcode_total}** | Total solved problems on [my LeetCode profile](https://leetcode.com/u/{LEETCODE_USERNAME}/). |
| **Documented solutions** | **{documented_total}** | Problems with a committed Java solution in this repository. |

*Last updated: {{updated_at}}*

[View all documented solutions](https://github.com/CHOUBEY-VARUN/LeetCode-practice)

{END_MARKER}"""
    if "\r\n" in current:
        template = template.replace("\n", "\r\n")
    if timestamp and template.format(updated_at=timestamp[1]) == current:
        return False

    now = datetime.now(timezone.utc).strftime("%Y-%m-%d %H:%M UTC")
    section = template.format(updated_at=now)
    README.write_bytes((readme[:start] + section + readme[end:]).encode("utf-8"))
    return True


def main():
    print("Fetching LeetCode profile progress...")

    leetcode_total = fetch_leetcode_total()

    print("Counting documented Java solutions...")

    documented_total = count_documented_solutions()

    print(f"LeetCode profile: {leetcode_total}")
    print(f"Documented solutions: {documented_total}")

    changed = update_readme(leetcode_total, documented_total)
    print("README.md updated." if changed else "Progress already current.")


if __name__ == "__main__":
    try:
        main()
    except Exception as error:
        print(f"ERROR: {error}", file=sys.stderr)
        sys.exit(1)
