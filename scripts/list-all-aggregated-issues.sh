#!/usr/bin/env bash
set -euo pipefail

# ------------------------------------------------------------------------------
# List all aggregated issues for a Snyk project (v1 API)
# https://docs.snyk.io/snyk-api/reference/projects-v1#post-org-orgid-project-projectid-aggregated-issues
# ------------------------------------------------------------------------------
# Usage: list-all-aggregated-issues.sh <organization_id> <project_id>
# Writes the API response (JSON) to STDOUT.

organization_id="${1:?usage: $0 <organization_id> <project_id>}"
project_id="${2:?usage: $0 <organization_id> <project_id>}"

SNYK_TOKEN="${SNYK_TOKEN:?SNYK_TOKEN must be set}"

base_url="${SNYK_API:-https://api.snyk.io}"
url="${base_url}/v1/org/${organization_id}/project/${project_id}/aggregated-issues"

curl -s -L --request POST \
  --url "$url" \
  --header "Authorization: token ${SNYK_TOKEN}" \
  --header "Content-Type: application/json" \
  --data '{"includeDescription":true}'
