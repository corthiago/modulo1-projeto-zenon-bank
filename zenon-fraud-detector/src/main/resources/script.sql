CREATE TABLE IF NOT EXISTS transactions(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    step INT NOT NULL,
    type VARCHAR(20) NOT NULL,
    amount DECIMAL(20, 2) NOT NULL,
    origin_customer_name VARCHAR(50),
    origin_old_balance DECIMAL(20, 2),
    origin_new_balance DECIMAL(20, 2),
    destiny_customer_name VARCHAR(50),
    destiny_old_balance DECIMAL(20, 2),
    destiny_new_balance DECIMAL(20, 2),
    isFraud TINYINT(1) DEFAULT 0,
    isFlaggedFraud TINYINT(1) DEFAULT 0
);