#!/bin/bash
set -e

SUBJECT="commerce.orders.v1-value"
SCHEMA_FILE="src/main/avro/order-created.avsc"

echo "=== 1. Setting compatibility policy for $SUBJECT ==="
curl -s -X PUT "http://localhost:8081/config/$SUBJECT" \
  -H "Content-Type: application/vnd.schemaregistry.v1+json" \
  -d '{"compatibility":"FULL_TRANSITIVE"}'
echo ""
echo ""

echo "=== 2. Registering schema ==="
jq -Rs '{schemaType:"AVRO", schema:.}' "$SCHEMA_FILE" \
  | curl -s -X POST "http://localhost:8081/subjects/$SUBJECT/versions" \
  -H "Content-Type: application/vnd.schemaregistry.v1+json" \
  -d @-
echo ""
echo ""

echo "=== 3. Verifying: all registered subjects ==="
curl -s "http://localhost:8081/subjects"
echo ""
echo ""

echo "=== 4. Verifying: latest version of our subject ==="
curl -s "http://localhost:8081/subjects/$SUBJECT/versions/latest" | jq
