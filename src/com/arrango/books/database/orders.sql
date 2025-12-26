CREATE TABLE orders (
  id bigint PRIMARY KEY NOT NULL AUTO_INCREMENT,
  customer_name varchar(255) DEFAULT NULL,
  order_token varchar(15) UNIQUE NOT NULL,
  status enum('success', 'pending') DEFAULT 'pending',
  total_amount decimal(10,2) DEFAULT NULL,
  ordered_at datetime NOT NULL
);