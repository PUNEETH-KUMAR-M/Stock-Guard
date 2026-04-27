INSERT INTO fraud_rules (rule_name, rule_code, score, is_active, created_at, updated_at)
SELECT 'Same IP with 3+ accounts', 'SAME_IP_3_ACCOUNTS', 25, true, NOW(), NOW()
WHERE NOT EXISTS (SELECT 1 FROM fraud_rules WHERE rule_code = 'SAME_IP_3_ACCOUNTS');

INSERT INTO fraud_rules (rule_name, rule_code, score, is_active, created_at, updated_at)
SELECT 'Too many COD cancellations', 'TOO_MANY_COD_CANCELLATIONS', 20, true, NOW(), NOW()
WHERE NOT EXISTS (SELECT 1 FROM fraud_rules WHERE rule_code = 'TOO_MANY_COD_CANCELLATIONS');

INSERT INTO fraud_rules (rule_name, rule_code, score, is_active, created_at, updated_at)
SELECT 'High return rate', 'HIGH_RETURN_RATE', 15, true, NOW(), NOW()
WHERE NOT EXISTS (SELECT 1 FROM fraud_rules WHERE rule_code = 'HIGH_RETURN_RATE');

INSERT INTO fraud_rules (rule_name, rule_code, score, is_active, created_at, updated_at)
SELECT 'Too many orders in short time', 'TOO_MANY_ORDERS_SHORT_TIME', 30, true, NOW(), NOW()
WHERE NOT EXISTS (SELECT 1 FROM fraud_rules WHERE rule_code = 'TOO_MANY_ORDERS_SHORT_TIME');

INSERT INTO customers (name, email, phone, city, state, pincode, address, created_at, updated_at)
SELECT 'Demo Customer', 'demo.customer@stockguard.com', '9999999999', 'Bengaluru', 'Karnataka', '560001',
       'MG Road', NOW(), NOW()
WHERE NOT EXISTS (SELECT 1 FROM customers WHERE email = 'demo.customer@stockguard.com');
