CREATE DATABASE IF NOT EXISTS laundry_shop;
USE laundry_shop;

CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash CHAR(64) NOT NULL,
    role ENUM('ADMIN', 'CUSTOMER') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT UNIQUE,
    first_name VARCHAR(60) NOT NULL,
    last_name VARCHAR(60) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(100),
    address VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS services (
    service_id INT AUTO_INCREMENT PRIMARY KEY,
    service_name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    price_per_kg DECIMAL(10,2) NOT NULL,
    is_active BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS laundry_orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    estimated_pickup DATETIME,
    total_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    status ENUM('RECEIVED', 'WAITING', 'WASHING', 'DRYING', 'FOLDING', 'READY FOR PICKUP', 'COMPLETED', 'CANCELLED') DEFAULT 'RECEIVED',
    notes VARCHAR(255),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE IF NOT EXISTS order_services (
    order_service_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    service_id INT NOT NULL,
    weight_kg DECIMAL(8,2) NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES laundry_orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (service_id) REFERENCES services(service_id)
);

CREATE TABLE IF NOT EXISTS order_status_history (
    history_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    status VARCHAR(40) NOT NULL,
    changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    remarks VARCHAR(255),
    FOREIGN KEY (order_id) REFERENCES laundry_orders(order_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_method ENUM('CASH', 'GCASH', 'BANK TRANSFER', 'OTHER') NOT NULL,
    payment_status ENUM('PENDING', 'PAID', 'REFUNDED') DEFAULT 'PENDING',
    paid_at DATETIME,
    FOREIGN KEY (order_id) REFERENCES laundry_orders(order_id)
);

CREATE TABLE IF NOT EXISTS inventory (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(100) NOT NULL,
    quantity DECIMAL(10,2) NOT NULL DEFAULT 0,
    unit VARCHAR(30) NOT NULL,
    reorder_level DECIMAL(10,2) NOT NULL DEFAULT 0,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS notifications (
    notification_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    order_id INT,
    message VARCHAR(255) NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE,
    FOREIGN KEY (order_id) REFERENCES laundry_orders(order_id) ON DELETE SET NULL
);

INSERT INTO services (service_name, description, price_per_kg)
SELECT 'Wash, Dry and Fold', 'Regular laundry service', 35.00
WHERE NOT EXISTS (SELECT 1 FROM services WHERE service_name = 'Wash, Dry and Fold');

INSERT INTO services (service_name, description, price_per_kg)
SELECT 'Wash and Dry', 'Washing and drying service', 25.00
WHERE NOT EXISTS (SELECT 1 FROM services WHERE service_name = 'Wash and Dry');

INSERT INTO services (service_name, description, price_per_kg)
SELECT 'Dry Cleaning', 'Special garment cleaning service', 80.00
WHERE NOT EXISTS (SELECT 1 FROM services WHERE service_name = 'Dry Cleaning');

INSERT INTO inventory (item_name, quantity, unit, reorder_level)
SELECT 'Detergent', 0, 'liters', 2
WHERE NOT EXISTS (SELECT 1 FROM inventory WHERE item_name = 'Detergent');

INSERT INTO inventory (item_name, quantity, unit, reorder_level)
SELECT 'Fabric Conditioner', 0, 'liters', 2
WHERE NOT EXISTS (SELECT 1 FROM inventory WHERE item_name = 'Fabric Conditioner');

INSERT INTO inventory (item_name, quantity, unit, reorder_level)
SELECT 'Plastic Packaging', 0, 'pieces', 20
WHERE NOT EXISTS (SELECT 1 FROM inventory WHERE item_name = 'Plastic Packaging');

INSERT INTO users (username, password_hash, role)
SELECT 'admin', SHA2('admin123', 256), 'ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');

INSERT INTO users (username, password_hash, role)
SELECT 'customer', SHA2('customer123', 256), 'CUSTOMER'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'customer');

INSERT INTO customers (user_id, first_name, last_name, phone, email, address)
SELECT user_id, 'Sample', 'Customer', '09123456789', 'customer@example.com', 'Santa Rosa, Laguna'
FROM users
WHERE username = 'customer'
AND NOT EXISTS (SELECT 1 FROM customers WHERE user_id = users.user_id);
