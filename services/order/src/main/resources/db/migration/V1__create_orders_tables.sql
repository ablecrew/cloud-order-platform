CREATE TABLE orders (
                        id            UUID          PRIMARY KEY,
                        customer_id   UUID          NOT NULL,
                        status        VARCHAR(20)   NOT NULL,
                        currency      CHAR(3)       NOT NULL,
                        total_amount  NUMERIC(12,2) NOT NULL,
                        version       BIGINT        NOT NULL DEFAULT 0,
                        created_at    TIMESTAMPTZ   NOT NULL,
                        updated_at    TIMESTAMPTZ   NOT NULL,
                        CONSTRAINT chk_orders_status
                            CHECK (status IN ('CREATED', 'PAID', 'SHIPPED', 'CANCELLED')),
                        CONSTRAINT chk_orders_total_amount
                            CHECK (total_amount >= 0)
);

CREATE INDEX idx_orders_customer_id ON orders (customer_id);

CREATE TABLE order_items (
                             id            UUID          PRIMARY KEY,
                             order_id      UUID          NOT NULL REFERENCES orders (id),
                             product_id    UUID          NOT NULL,
                             product_name  VARCHAR(255)  NOT NULL,
                             quantity      INT           NOT NULL,
                             unit_price    NUMERIC(12,2) NOT NULL,
                             CONSTRAINT chk_order_items_quantity   CHECK (quantity > 0),
                             CONSTRAINT chk_order_items_unit_price CHECK (unit_price >= 0)
);

CREATE INDEX idx_order_items_order_id ON order_items (order_id);