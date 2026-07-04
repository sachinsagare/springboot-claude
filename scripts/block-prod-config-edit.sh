#!/usr/bin/env bash
# PreToolUse hook for Edit/Write/MultiEdit.
# Blocks unattended edits to application-prod.yml.

INPUT=$(cat)
FILE_PATH=$(echo "$INPUT" | grep -o '"file_path"[[:space:]]*:[[:space:]]*"[^"]*"' | head -1 | sed -E 's/.*"file_path"[[:space:]]*:[[:space:]]*"([^"]*)"/\1/')

if [[ "$FILE_PATH" == *"application-prod.yml"* ]]; then
  echo "BLOCKED: editing application-prod.yml requires explicit human confirmation outside this session." >&2
  exit 2
fi

exit 0
