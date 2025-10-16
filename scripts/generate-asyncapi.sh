#!/usr/bin/env bash
set -e

# Start app in background
mvn -q -DskipTests spring-boot:run &
PID=$!

# Wait for Springwolf to come up
for i in {1..30}; do
  if curl -sf http://localhost:8080/springwolf/docs.yaml > /dev/null; then
    break
  fi
  sleep 2
done

# Fetch spec
mkdir -p target/asyncapi
curl -s http://localhost:8080/springwolf/docs.yaml -o target/asyncapi/asyncapi.yaml

kill $PID || true
echo "✅ AsyncAPI exported to target/asyncapi/asyncapi.yaml"
