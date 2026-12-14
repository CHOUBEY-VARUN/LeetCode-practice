#!/usr/bin/env bash
# Run in a clean, disposable CI checkout with an authenticated origin.
set -euo pipefail
export LC_ALL=C

status=$(git status --porcelain)
if [[ -n $status ]]; then
  echo "Progress publishing requires a clean checkout." >&2
  exit 1
fi

for attempt in 1 2 3 4; do
  echo "Fetching main for progress update (attempt $attempt/4)"
  git fetch --no-tags origin refs/heads/main
  git checkout --detach FETCH_HEAD
  base=$(git rev-parse HEAD)
  python -B scripts/update_progress.py
  changes=$(git status --porcelain -- README.md)
  if [[ -z $changes ]]; then
    echo "Progress already current."
    exit 0
  fi

  git add -- README.md
  git commit -m "Update LeetCode progress counter"
  if result=$(git push --porcelain origin HEAD:refs/heads/main); then
    echo "$result"
    exit 0
  fi
  echo "$result" >&2
  case "$result" in
    *$'\t[rejected] (fetch first)'*|*$'\t[rejected] (non-fast-forward)'*) ;;
    *$'\t[remote rejected] (failed to update ref)'*)
      # Another writer can also win after push has negotiated the old tip.
      git fetch --no-tags origin refs/heads/main
      tip=$(git rev-parse FETCH_HEAD)
      if [[ $tip == "$base" ]]; then
        echo "Remote failed to update its ref while main was still at $base." >&2
        exit 1
      fi
      ;;
    *)
      echo "Push failed without a branch advancement rejection." >&2
      exit 1
      ;;
  esac
  if (( attempt < 4 )); then
    echo "Remote main changed. Regenerating after ${attempt}s."
    sleep "$attempt"
  fi
done
echo "Progress push rejected on all four attempts." >&2
exit 1
