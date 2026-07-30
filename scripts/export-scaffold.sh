#!/usr/bin/env bash
#
# Export a single scaffold tier into a fresh, standalone git repository.
#
# The exported repo contains ONLY the chosen tier's tracked files, squashed into
# a single initial commit — no other branches, no history, and none of the tier-
# orchestration tooling (this script / the overview README, which live only on
# `main`). That makes it safe to hand to a candidate: the other tiers are not
# discoverable from the export.
#
set -euo pipefail

TIERS=("minimal" "standard" "full")

usage() {
  cat >&2 <<EOF
Usage: $(basename "$0") <tier> <destination-dir>

  tier          One of: ${TIERS[*]}
  destination   Path to create the new repo in (must not already exist)

Example:
  $(basename "$0") standard ~/interview-start
EOF
  exit 1
}

[ $# -eq 2 ] || usage
tier="$1"
dest="$2"

# Validate the requested tier.
valid=false
for t in "${TIERS[@]}"; do
  [ "$t" = "$tier" ] && valid=true
done
if [ "$valid" != true ]; then
  echo "error: unknown tier '$tier' (expected one of: ${TIERS[*]})" >&2
  exit 1
fi

branch="scaffold/$tier"

# Must be run from inside this repo.
repo_root="$(git rev-parse --show-toplevel 2>/dev/null)" || {
  echo "error: not inside a git repository" >&2
  exit 1
}

# The tier branch must exist.
if ! git -C "$repo_root" rev-parse --verify --quiet "$branch" >/dev/null; then
  echo "error: branch '$branch' not found in $repo_root" >&2
  exit 1
fi

# Never clobber an existing path.
if [ -e "$dest" ]; then
  echo "error: destination '$dest' already exists" >&2
  exit 1
fi

mkdir -p "$dest"

# Snapshot the branch's tracked files only (git archive carries no .git dir and
# no history), then initialize a clean repo with one commit.
git -C "$repo_root" archive --format=tar "$branch" | tar -x -C "$dest"
git -C "$dest" init -q
git -C "$dest" add -A
git -C "$dest" \
  -c user.name="Interview Template" \
  -c user.email="noreply@example.com" \
  commit -q -m "Initial commit"

echo "Exported '$branch' -> $dest"
echo "  standalone repo, single commit, no other tiers are discoverable."
