ALTER TABLE accounts
    ADD COLUMN IF NOT EXISTS currency VARCHAR(255) DEFAULT 'USD';
UPDATE accounts SET currency = 'USD' WHERE currency IS NULL;
ALTER TABLE accounts
    ALTER COLUMN currency SET NOT NULL;

ALTER TABLE users
    ADD COLUMN IF NOT EXISTS failed_login_attempts INTEGER DEFAULT 0;
UPDATE users SET failed_login_attempts = 0 WHERE failed_login_attempts IS NULL;
ALTER TABLE users
    ALTER COLUMN failed_login_attempts SET NOT NULL;

ALTER TABLE accounts
    ADD COLUMN IF NOT EXISTS daily_limit DECIMAL(19, 4);

ALTER TABLE accounts
    ADD COLUMN IF NOT EXISTS interest_rate DECIMAL(5, 2) DEFAULT 1.50;