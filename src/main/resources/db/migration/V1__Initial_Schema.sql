CREATE TABLE t_category (
    category_id BIGSERIAL PRIMARY KEY,
    category_name VARCHAR(255) NOT NULL
);

CREATE TABLE t_item (
    item_id BIGSERIAL PRIMARY KEY,
    item_name VARCHAR(255) NOT NULL,
    item_price FLOAT NOT NULL,
    category_id BIGINT,
    CONSTRAINT fk_item_category FOREIGN KEY (category_id)
        REFERENCES t_category(category_id)
);

CREATE TABLE t_customer (
    customer_id BIGSERIAL PRIMARY KEY,
    customer_name VARCHAR(255) NOT NULL,
    customer_email VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE customer_cart (
    customer_id BIGINT NOT NULL,
    item_id BIGINT NOT NULL,
    PRIMARY KEY (customer_id, item_id),
    CONSTRAINT fk_customer_cart_customer FOREIGN KEY (customer_id)
        REFERENCES t_customer(customer_id) ON DELETE CASCADE,
    CONSTRAINT fk_customer_cart_item FOREIGN KEY (item_id)
        REFERENCES t_item(item_id) ON DELETE CASCADE
);

CREATE TABLE t_permission (
      permission_id BIGSERIAL PRIMARY KEY,
      role VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE t_user (
        user_id BIGSERIAL PRIMARY KEY,
        user_name VARCHAR(255) NOT NULL,
        login VARCHAR(255) NOT NULL UNIQUE,
        password VARCHAR(255) NOT NULL,
        customer_id BIGINT,
        CONSTRAINT fk_user_customer FOREIGN KEY (customer_id)
            REFERENCES t_customer(customer_id)
);

CREATE TABLE t_user_permissions (
        user_id BIGINT NOT NULL,
        permission_id BIGINT NOT NULL,
        PRIMARY KEY (user_id, permission_id),
        CONSTRAINT fk_user_permissions_user FOREIGN KEY (user_id)
            REFERENCES t_user(user_id) ON DELETE CASCADE,
        CONSTRAINT fk_user_permissions_permission FOREIGN KEY (permission_id)
            REFERENCES t_permission(permission_id) ON DELETE CASCADE
);

INSERT INTO t_permission (role) VALUES ('ROLE_USER');
INSERT INTO t_permission (role) VALUES ('ROLE_ADMIN');

INSERT INTO t_user (user_name, login, password)
VALUES (
           'Admin User',
           'admin',
           '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'
       );

INSERT INTO t_user_permissions (user_id, permission_id)
VALUES (1, 1), (1, 2);