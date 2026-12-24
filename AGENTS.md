# LiteStream macOS

Use `graphify-out/graph.json` as the first navigation aid, then verify relevant source and tests before editing. Treat inferred edges as hypotheses.

Keep `graphify-out/` in the project. Run `./tools/graphify-update.sh` after source changes and before handoff or commit. Review the report for suspicious dependencies, missing implementations, and cycles.

Use local code-only extraction. Do not send project documents or media to a model. Run `./mac/tools/check.sh` and report its real exit status. Install the optional Git hook with `git config core.hooksPath .githooks` after initializing or cloning the repository.
