#!/usr/bin/env bash
set -euo pipefail

# ------------------------------------------------------------------------------
# Get issues by org ID (Snyk REST API)
# https://docs.snyk.io/snyk-api/reference/issues#get-orgs-org_id-issues
# ------------------------------------------------------------------------------
# Usage: get-issues-by-org-id.sh <organization_id> <project_id>
# Writes the API response (JSON) to STDOUT. Requests type=code issues only.
# Filters by scan_item.type=project and scan_item.id=<project_id>.

organization_id="${1:?usage: $0 <organization_id> <project_id>}"
project_id="${2:?usage: $0 <organization_id> <project_id>}"

SNYK_TOKEN="${SNYK_TOKEN:?SNYK_TOKEN must be set}"

api_version="2024-10-15"
base_url="${SNYK_API:-https://api.snyk.io}/rest/orgs/${organization_id}/issues"
url="${base_url}?version=${api_version}&type=code&scan_item.type=project&scan_item.id=${project_id}"

curl -s -L --request GET \
  --url "$url" \
  --header "Authorization: token ${SNYK_TOKEN}" \
  --header "Content-Type: application/vnd.api+json"
