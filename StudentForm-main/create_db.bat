@echo off
echo Creating PostgreSQL database via command line...
echo Enter postgres user password when prompted

psql -U postgres -h localhost -c "CREATE DATABASE app2;"
psql -U postgres -h localhost -d app2 -f setup_db_simple.sql

echo Database created. Check pgAdmin and refresh.