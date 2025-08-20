#!/bin/bash
set -e

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
    CREATE USER book_manager ENCRYPTED PASSWORD 'ktor+exposed';
    CREATE DATABASE book_manager OWNER book_manager;
    GRANT ALL PRIVILEGES ON DATABASE exposed_example TO exposed;
EOSQL