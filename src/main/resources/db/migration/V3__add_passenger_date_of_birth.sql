-- V3: controlled schema update - adds a column without touching or losing existing data
ALTER TABLE passenger ADD COLUMN IF NOT EXISTS date_of_birth DATE;
