CREATE TABLE products
(
    id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(80) NOT NULL
);

CREATE TABLE materials
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    material   VARCHAR(100) NOT NULL,
    quantity   INT          NOT NULL,
    product_id BIGINT,
    FOREIGN KEY (product_id) REFERENCES products (id)
);