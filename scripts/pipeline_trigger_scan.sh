#!/usr/bin/env bash
set -euo pipefail

echo "Triggering simulated KNOX scan for lab repository"
echo "workspace=${REPO_WORKSPACE:-unknown} repo=${REPO_SLUG:-unknown} branch=${REPO_BRANCH:-unknown}"
