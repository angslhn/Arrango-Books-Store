CREATE TABLE order_details (
  id bigint PRIMARY KEY NOT NULL AUTO_INCREMENT,
  order_id bigint NOT NULL,
  book_id bigint NOT NULL,
  quantity int NOT NULL,
  price_at_purchase decimal(10,2) NOT NULL,
  FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
  FOREIGN KEY (book_id) REFERENCES books(id)
);