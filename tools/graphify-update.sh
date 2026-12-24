#!/bin/bash
set -euo pipefail
cd "$(dirname "$0")/.."
command -v graphify >/dev/null || { echo "Install Graphify (graphifyy) first." >&2; exit 1; }
if [ -f graphify-out/graph.json ]; then
  graphify update .
else
  graphify . --code-only --no-label
fi
graphify cluster-only . --no-label
test -s graphify-out/graph.json
test -s graphify-out/GRAPH_REPORT.md
