#!/bin/sh

set -eu

SCRIPT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
ENV_FILE="$SCRIPT_DIR/.env"

if [ ! -f "$ENV_FILE" ]; then
  echo ".env bulunamadı. .env.example dosyasını .env olarak kopyalayıp bilgilerini gir."
  exit 1
fi

set -a
. "$ENV_FILE"
set +a

exec "$SCRIPT_DIR/mvnw" spring-boot:run
