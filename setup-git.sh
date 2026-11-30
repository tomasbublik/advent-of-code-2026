#!/bin/sh
set -eu

cd "$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"

expected_origin='https://github.com/tomasbublik/advent-of-code-2026.git'

if [ ! -e .git ]; then
    git init -b main
fi

if origin=$(git config --local --get remote.origin.url); then
    case "$origin" in
        "$expected_origin"|https://github.com/tomasbublik/advent-of-code-2026|git@github.com:tomasbublik/advent-of-code-2026.git) ;;
        *) printf 'Unexpected origin: %s\n' "$origin" >&2; exit 1 ;;
    esac
else
    git remote add origin "$expected_origin"
fi

git config --local user.name 'Tomáš Bublík'
git config --local user.email 'tomas.bublik@gmail.com'

# This public repository can be fetched without cached GitHub credentials.
git -c credential.helper= fetch --no-tags origin

if ! git rev-parse --verify HEAD >/dev/null 2>&1; then
    # Attach the existing history while preserving all prepared working files.
    git reset --mixed origin/main
    git branch --set-upstream-to=origin/main main
fi

printf '\nRepository-local identity:\n'
git config --local --get user.name
git config --local --get user.email
printf '\n'
git status --short --branch
