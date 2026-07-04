#!/usr/bin/env bash
# PreToolUse hook for Bash calls.
# Reads the tool call JSON from stdin, blocks known-dangerous commands.
# Exit code 2 = block the command; Claude sees the stderr message and won't run it.

INPUT=$(cat)
COMMAND=$(echo "$INPUT" | grep -o '"command"[[:space:]]*:[[:space:]]*"[^"]*"' | head -1 | sed -E 's/.*"command"[[:space:]]*:[[:space:]]*"([^"]*)"/\1/')

deny() {
  echo "BLOCKED: $1" >&2
  exit 2
}

case "$COMMAND" in
  *"rm -rf"*"target"*)      deny "refusing to force-remove the build output directory" ;;
  *"mvn"*"-Dspring.profiles.active=prod"*) deny "refusing to run Maven against the prod profile from an agent session" ;;
  *"DROP TABLE"*|*"drop table"*) deny "refusing to run destructive SQL" ;;
  *"git push --force"*|*"git push -f"*) deny "refusing to force-push" ;;
  *"mvnw clean install"*"-DskipTests"*"prod"*) deny "refusing to skip tests on a prod-related build" ;;
esac

exit 0
