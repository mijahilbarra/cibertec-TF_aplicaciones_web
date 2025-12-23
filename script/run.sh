#!/bin/bash
set -euo pipefail

root_dir="$(cd "$(dirname "$0")/.." && pwd)"

DB_NAME="${DB_NAME:-BD2_Li}"
DB_ROOT_USER="${DB_ROOT_USER:-root}"
DB_ROOT_PASS="${DB_ROOT_PASS:-cibertec}"
DB_APP_USER="${DB_APP_USER:-cibertec}"
DB_APP_PASS="${DB_APP_PASS:-cibertec}"
MYSQL_CONTAINER="${MYSQL_CONTAINER:-t2-mysql}"
MYSQL_IMAGE="${MYSQL_IMAGE:-mysql:8.0}"
MYSQL_PORT="${MYSQL_PORT:-3306}"
NG_CLI_ANALYTICS="${NG_CLI_ANALYTICS:-false}"

stop_processes() {
  if [[ -n "${BACK_PID:-}" ]] && kill -0 "$BACK_PID" 2>/dev/null; then
    kill "$BACK_PID" 2>/dev/null || true
  fi
  if [[ -n "${FRONT_PID:-}" ]] && kill -0 "$FRONT_PID" 2>/dev/null; then
    kill "$FRONT_PID" 2>/dev/null || true
  fi
}

trap stop_processes INT TERM EXIT

echo "Resetting database..."
if ! command -v docker >/dev/null 2>&1; then
  echo "Docker is required to run MySQL. Please install Docker and re-run."
  exit 1
fi

if ! docker ps -a --format '{{.Names}}' | grep -qx "$MYSQL_CONTAINER"; then
  echo "Starting MySQL container $MYSQL_CONTAINER..."
  docker run -d \
    --name "$MYSQL_CONTAINER" \
    -e MYSQL_ROOT_PASSWORD="$DB_ROOT_PASS" \
    -e MYSQL_DATABASE="$DB_NAME" \
    -e MYSQL_USER="$DB_APP_USER" \
    -e MYSQL_PASSWORD="$DB_APP_PASS" \
    -p "$MYSQL_PORT":3306 \
    "$MYSQL_IMAGE" >/dev/null
elif ! docker ps --format '{{.Names}}' | grep -qx "$MYSQL_CONTAINER"; then
  echo "Starting existing MySQL container $MYSQL_CONTAINER..."
  docker start "$MYSQL_CONTAINER" >/dev/null
fi

echo "Waiting for MySQL to be ready..."
for _ in {1..30}; do
  if docker exec -i -e MYSQL_PWD="$DB_ROOT_PASS" "$MYSQL_CONTAINER" mysqladmin ping -u "$DB_ROOT_USER" --silent >/dev/null 2>&1; then
    break
  fi
  sleep 2
done

docker exec -i -e MYSQL_PWD="$DB_ROOT_PASS" "$MYSQL_CONTAINER" mysql -u "$DB_ROOT_USER" \
  -e "DROP DATABASE IF EXISTS ${DB_NAME};"
docker exec -i -e MYSQL_PWD="$DB_ROOT_PASS" "$MYSQL_CONTAINER" mysql -u "$DB_ROOT_USER" \
  -e "CREATE DATABASE IF NOT EXISTS ${DB_NAME} CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci; \
CREATE USER IF NOT EXISTS '${DB_APP_USER}'@'%' IDENTIFIED BY '${DB_APP_PASS}'; \
CREATE USER IF NOT EXISTS '${DB_APP_USER}'@'localhost' IDENTIFIED BY '${DB_APP_PASS}'; \
GRANT ALL PRIVILEGES ON ${DB_NAME}.* TO '${DB_APP_USER}'@'%'; \
GRANT ALL PRIVILEGES ON ${DB_NAME}.* TO '${DB_APP_USER}'@'localhost'; \
FLUSH PRIVILEGES;"
docker exec -i -e MYSQL_PWD="$DB_ROOT_PASS" "$MYSQL_CONTAINER" mysql -u "$DB_ROOT_USER" < "$root_dir/backend/src/main/resources/BD2_Li.sql"

"$root_dir/backend/mvnw" -q spring-boot:run -f "$root_dir/backend/pom.xml" &
BACK_PID=$!

echo "Backend started (pid $BACK_PID)."

NG_CLI_ANALYTICS="$NG_CLI_ANALYTICS" npm --prefix "$root_dir/frontend" start &
FRONT_PID=$!

echo "Frontend started (pid $FRONT_PID)."

wait "$BACK_PID" "$FRONT_PID"
