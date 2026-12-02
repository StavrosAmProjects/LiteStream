# Graphify code map

This repository keeps a local-AST map of supported source files in `graphify-out/graph.json` and a navigation summary in `graphify-out/GRAPH_REPORT.md`. The checked-in map is an aid for code navigation; it is not a test result or a substitute for reading the relevant source.

## Quick workflow

1. Query the map before broad searches when tracing a feature or its callers:

   ```sh
   graphify query "How does Live TV browsing reach playback?" --budget 700
   ```

2. Confirm important relationships in the source files and tests before changing code.
3. After source changes, refresh the local code graph and regenerate its report:

   ```sh
   graphify update . --no-cluster
   graphify cluster-only . --no-label --no-viz
   ```

4. Review the report and query results, then commit only `graphify-out/graph.json` and `graphify-out/GRAPH_REPORT.md`. The cache and build-state files stay local.

The map is generated with Graphify's `--code-only` extraction and no external semantic model. Unsupported files and files flagged as sensitive are excluded. Some parser findings are partial; check the report and source before relying on an edge.
