USE food_del_db;

SELECT
    restaurant_id,
    SUM(total_amount) AS total_revenue
FROM orders
GROUP BY restaurant_id;

SELECT
    customer_id,
    COUNT(*) AS total_orders
FROM orders
GROUP BY customer_id
HAVING COUNT(*) > 50;

SELECT
    r.restaurant_name,
    SUM(o.total_amount) AS total_revenue
FROM restaurants r
INNER JOIN orders o
    ON r.restaurant_id = o.restaurant_id
GROUP BY r.restaurant_id, r.restaurant_name;

CREATE OR REPLACE VIEW order_summary AS
SELECT
    c.customer_name,
    o.order_id,
    o.order_date,
    r.restaurant_name,
    o.total_amount
FROM customers c
INNER JOIN orders o
    ON c.customer_id = o.customer_id
INNER JOIN restaurants r
    ON o.restaurant_id = r.restaurant_id;

SELECT * FROM order_summary;

CREATE INDEX idx_order_status
ON orders(order_date, status);