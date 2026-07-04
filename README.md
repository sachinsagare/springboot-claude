# Spring Boot + Claude Code Starter

A minimal Spring Boot app pre-wired with a Claude Code setup (skill, subagents,
hooks) tuned for lower token usage and consistent code style.

## First-time setup
```bash
# 1. Add the Maven wrapper (not included here — generate once with a local Maven install):
mvn -N io.takari:maven:wrapper -Dmaven=3.9.9

# 2. Make hook scripts executable
chmod +x scripts/*.sh

# 3. Build & run
./mvnw spring-boot:run
# App: http://localhost:8080/api/greeting?name=YourName

# 4. Run tests
./mvnw test
```

## What's included

| Path | Purpose |
|---|---|
| `CLAUDE.md` | Always-loaded project context: build commands, module layout, team norms |
| `.claude/skills/spring-boot-conventions/SKILL.md` | Coding conventions — auto-loads only when Claude is touching Spring Boot code |
| `.claude/agents/spring-test-runner.md` | Runs tests in an isolated context, reports only failures |
| `.claude/agents/spring-dependency-auditor.md` | Checks `pom.xml` for outdated/vulnerable deps, returns a short summary |
| `.claude/agents/spring-code-reviewer.md` | Reviews changed files against conventions before a PR |
| `.claude/settings.json` | Hooks: auto-format on edit, block dangerous commands, block unattended prod-config edits, load git status at session start |
| `scripts/block-dangerous-mvn.sh` | Blocks destructive Bash commands (force-push, prod builds skipping tests, etc.) |
| `scripts/block-prod-config-edit.sh` | Blocks silent edits to `application-prod.yml` |

## Why this saves tokens
- **CLAUDE.md** stays short — only what's needed every single turn.
- **The skill** only loads into context when Claude is actually working on Spring Boot code.
- **Subagents** run test suites, dependency checks, and reviews in their own context window — only a short summary comes back to your main conversation, not raw Maven/log output.
- **Hooks** enforce formatting and safety rules deterministically (a shell script), so Claude doesn't need to be told or reminded — no tokens spent re-explaining rules each session.

## Customizing
- Edit `.claude/skills/spring-boot-conventions/SKILL.md` to match your team's actual conventions.
- Add more subagents (e.g. `spring-migration-writer` for Flyway/Liquibase) the same way — a markdown file with YAML frontmatter in `.claude/agents/`.
- Add more hooks in `.claude/settings.json` for anything else that should be non-negotiable (e.g. blocking edits to `.env`, requiring a test file alongside any new service class).
