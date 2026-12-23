create database retail;
use retail;

USE retail_sales;

-- Customers Table
CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(50),
    city VARCHAR(50),
    email VARCHAR(100)
);

-- Products Table
CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(50),
    category VARCHAR(50)
);

-- Orders Table
CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

--  Order Items Table
CREATE TABLE order_items (
    item_id INT PRIMARY KEY,
    order_id INT,
    product_id INT,
    quantity INT,
    unit_price DECIMAL(10,2),
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (product_id)REFERENCES products(product_id)
);

-- Payments Table
CREATE TABLE payments (
    payment_id INT PRIMARY KEY,
    order_id INT,
    payment_status VARCHAR(20),
    payment_amount DECIMAL(10,2),
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

INSERT INTO customers VALUES
(101, 'Arun', 'Sivakasi', 'arun@gmail.com'),
(102, 'Bala', 'Madurai', 'bala@gmail.com'),
(103, 'Kumar', 'Chennai', 'kumar@gmail.com'),
(104, 'Priya', 'Sivakasi', 'priya@gmail.com'),
(105, 'Divya', 'Madurai', 'divya@gmail.com'),
(106, 'Ravi', 'Chennai', 'ravi@gmail.com'),
(107, 'Meena', 'Sivakasi', 'meena@gmail.com'),
(108, 'Surya', 'Madurai', 'surya@gmail.com'),
(109, 'Vijay', 'Chennai', 'vijay@gmail.com'),
(110, 'Nithya', 'Sivakasi', 'nithya@gmail.com');

INSERT INTO products VALUES
(1, 'Laptop', 'Electronics'),
(2, 'Mobile', 'Electronics'),
(3, 'Headphones', 'Accessories'),
(4, 'Keyboard', 'Accessories'),
(5, 'Mouse', 'Accessories'),
(6, 'Monitor', 'Electronics'),
(7, 'Printer', 'Electronics'),
(8, 'Chair', 'Furniture'),
(9, 'Table', 'Furniture'),
(10, 'USB Cable', 'Accessories');

INSERT INTO orders VALUES
(1001, 101, '2026-03-01'),
(1002, 102, '2026-03-02'),
(1003, 103, '2026-03-03'),
(1004, 101, '2026-03-05'),
(1005, 104, '2026-03-05'),
(1006, 103, '2026-03-10'),
(1007, 105, '2026-03-10'),
(1008, 101, '2026-03-15'),
(1009, 103, '2026-03-15'),
(1010, 101, '2026-04-01');

INSERT INTO order_items VALUES
(1, 1001, 1, 1, 50000),
(2, 1002, 2, 2, 20000),
(3, 1003, 3, 2, 3000),
(4, 1004, 1, 1, 50000),
(5, 1005, 4, 2, 1500),
(6, 1006, 6, 1, 12000),
(7, 1007, 8, 2, 5000),
(8, 1008, 2, 1, 20000),
(9, 1009, 7, 1, 10000),
(10, 1010, 9, 1, 8000);

INSERT INTO payments VALUES
(1, 1001, 'Paid', 50000),
(2, 1002, 'Paid', 40000),
(3, 1003, 'Paid', 6000),
(4, 1004, 'Paid', 50000),
(5, 1006, 'Paid', 12000),
(6, 1007, 'Paid', 10000),
(7, 1008, 'Paid', 20000),
(8, 1009, 'Paid', 10000);

SELECT * FROM customers;

SELECT * FROM products;

SELECT * FROM orders;

SELECT * FROM order_items;

SELECT * FROM payments;

-- Task 1 :
-- top-5 products by revenue
Select p.product_id, p.product_name, SUM(oi.quantity * oi.unit_price) AS revenue
from products p join order_items oi on p.product_id = oi.product_id
group by p.product_id, p.product_name
order by revenue desc limit 5;

+------------+--------------+-----------+
| product_id | product_name | revenue   |
+------------+--------------+-----------+
|          1 | Laptop       | 100000.00 |
|          2 | Mobile       |  60000.00 |
|          6 | Monitor      |  12000.00 |
|          7 | Printer      |  10000.00 |
|          8 | Chair        |  10000.00 |
+------------+--------------+-----------+
5 rows in set (0.002 sec)

-- month-wise sales
select date_format(o.order_date, '%y-%m') as sales_month,sum(oi.quantity * oi.unit_price) as total_sales
from orders o join order_items oi on o.order_id = oi.order_id
group by date_format(o.order_date, '%y-%m') order by sales_month;

+-------------+-------------+
| sales_month | total_sales |
+-------------+-------------+
| 26-03       |   201000.00 |
| 26-04       |     8000.00 |
+-------------+-------------+
2 rows in set (0.004 sec)

-- customers with more than three orders
select c.customer_id, c.customer_name, count(o.order_id) as total_orders
from customers c join orders o on c.customer_id = o.customer_id
group by c.customer_id, c.customer_name having count(o.order_id) > 3;

+-------------+---------------+--------------+
| customer_id | customer_name | total_orders |
+-------------+---------------+--------------+
|         101 | Arun          |            4 |
+-------------+---------------+--------------+
1 row in set (0.004 sec)

-- average basket value per city
select c.city, round(sum(oi.quantity * oi.unit_price) / count(distinct o.order_id), 2) as average_basket_value
from customers c join orders o on c.customer_id = o.customer_id join order_items oi on o.order_id = oi.order_id
group by c.city;

+----------+----------------------+
| city     | average_basket_value |
+----------+----------------------+
| Chennai  |              9333.33 |
| Madurai  |             25000.00 |
| Sivakasi |             26200.00 |
+----------+----------------------+
3 rows in set (0.008 sec)

-- orders without payment 
select o.order_id, o.customer_id, o.order_date from orders o
left join payments p on o.order_id = p.order_id where p.payment_id is null;

+----------+-------------+------------+
| order_id | customer_id | order_date |
+----------+-------------+------------+
|     1005 |         104 | 2026-03-05 |
|     1010 |         101 | 2026-04-01 |
+----------+-------------+------------+
2 rows in set (0.001 sec)

-- customer with no orders
select c.customer_id, c.customer_name, c.cityfrom customers c
left join orders o on c.customer_id = o.customer_id where o.order_id is null;

+-------------+---------------+----------+
| customer_id | customer_name | city     |
+-------------+---------------+----------+
|         106 | Ravi          | Chennai  |
|         107 | Meena         | Sivakasi |
|         108 | Surya         | Madurai  |
|         109 | Vijay         | Chennai  |
|         110 | Nithya        | Sivakasi |
+-------------+---------------+----------+
5 rows in set (0.001 sec)

-- product-category revenue share
select p.category, sum(oi.quantity * oi.unit_price) as category_revenue, round(sum(oi.quantity * oi.unit_price) * 100 / 
(select sum(quantity * unit_price) from order_items),2 ) as revenue_percentage
from products p join order_items oi on p.product_id = oi.product_id
group by p.category;

+-------------+------------------+--------------------+
| category    | category_revenue | revenue_percentage |
+-------------+------------------+--------------------+
| Electronics |        182000.00 |              87.08 |
| Accessories |          9000.00 |               4.31 |
| Furniture   |         18000.00 |               8.61 |
+-------------+------------------+--------------------+
3 rows in set (0.008 sec)

-- day with the highest sales
select date_format(o.order_date, '%d-%m-%Y') as sales_day, sum(oi.quantity * oi.unit_price) as total_sales
from orders o join order_items oi on o.order_id = oi.order_id
group by date(o.order_date) order by total_sales desc limit 1;

-- Task 2 :

-- upper()
select customer_id, upper(customer_name) as customer_name
from customers;

+-------------+---------------+
| customer_id | customer_name |
+-------------+---------------+
|         101 | ARUN          |
|         102 | BALA          |
|         103 | KUMAR         |
|         104 | PRIYA         |
|         105 | DIVYA         |
|         106 | RAVI          |
|         107 | MEENA         |
|         108 | SURYA         |
|         109 | VIJAY         |
|         110 | NITHYA        |
+-------------+---------------+
10 rows in set (0.004 sec)

-- concat()
select customer_id, concat(customer_name, ' ', city) as customer_details
from customers;

+-------------+------------------+
| customer_id | customer_details |
+-------------+------------------+
|         101 | Arun Sivakasi    |
|         102 | Bala Madurai     |
|         103 | Kumar Chennai    |
|         104 | Priya Sivakasi   |
|         105 | Divya Madurai    |
|         106 | Ravi Chennai     |
|         107 | Meena Sivakasi   |
|         108 | Surya Madurai    |
|         109 | Vijay Chennai    |
|         110 | Nithya Sivakasi  |
+-------------+------------------+
10 rows in set (0.002 sec)

-- datediff()
select order_id, order_date, datediff(curdate(), order_date) as days_since_order
from orders;

+----------+------------+------------------+
| order_id | order_date | days_since_order |
+----------+------------+------------------+
|     1001 | 2026-03-01 |              297 |
|     1002 | 2026-03-02 |              296 |
|     1003 | 2026-03-03 |              295 |
|     1004 | 2026-03-05 |              293 |
|     1005 | 2026-03-05 |              293 |
|     1006 | 2026-03-10 |              288 |
|     1007 | 2026-03-10 |              288 |
|     1008 | 2026-03-15 |              283 |
|     1009 | 2026-03-15 |              283 |
|     1010 | 2026-04-01 |              266 |
+----------+------------+------------------+
10 rows in set (0.003 sec)

-- date_format()
select order_id, date_format(order_date, '%d-%m-%Y') as formatted_date
from orders;

+----------+----------------+
| order_id | formatted_date |
+----------+----------------+
|     1001 | 01-03-2026     |
|     1002 | 02-03-2026     |
|     1003 | 03-03-2026     |
|     1004 | 05-03-2026     |
|     1005 | 05-03-2026     |
|     1006 | 10-03-2026     |
|     1007 | 10-03-2026     |
|     1008 | 15-03-2026     |
|     1009 | 15-03-2026     |
|     1010 | 01-04-2026     |
+----------+----------------+
10 rows in set (0.001 sec)

-- round()
select round(avg(unit_price), 2) as average_price
from order_items;

+---------------+
| average_price |
+---------------+
|      17950.00 |
+---------------+
1 row in set (0.002 sec)

-- Task 3 :

-- Demonstration null behavior

select count(*) as total_rows, count(payment_amount) as non_null_amounts, sum(payment_amount) as total_amount,
avg(payment_amount) as average_amount from payments;

+------------+------------------+--------------+----------------+
| total_rows | non_null_amounts | total_amount | average_amount |
+------------+------------------+--------------+----------------+
|          9 |                8 |    198000.00 |   24750.000000 |
+------------+------------------+--------------+----------------+
1 row in set (0.002 sec)

count(*)					-		Counts all rows, including NULL values.
count(payment_amount)		-		Counts only non-NULL payment amounts.
sum(payment_amount)			-		Adds only non-NULL values.
avg(payment_amount)			-		Calculates average using only non-NULL values.

-- Task 4 : 

-- where :
select * from orders where order_date >= '2026-03-05';

+----------+-------------+------------+
| order_id | customer_id | order_date |
+----------+-------------+------------+
|     1004 |         101 | 2026-03-05 |
|     1005 |         104 | 2026-03-05 |
|     1006 |         103 | 2026-03-10 |
|     1007 |         105 | 2026-03-10 |
|     1008 |         101 | 2026-03-15 |
|     1009 |         103 | 2026-03-15 |
|     1010 |         101 | 2026-04-01 |
+----------+-------------+------------+
7 rows in set (0.003 sec)

-- having()

select c.customer_id, c.customer_name, count(o.order_id) as total_orders
from customers c join orders o on c.customer_id = o.customer_id
group by c.customer_id, c.customer_name having count(o.order_id) > 3;

+-------------+---------------+--------------+
| customer_id | customer_name | total_orders |
+-------------+---------------+--------------+
|         101 | Arun          |            4 |
+-------------+---------------+--------------+
1 row in set (0.001 sec)


WHERE										HAVING
Filters individual rows.					Filters grouped records.
Used before GROUP BY.						Used after GROUP BY.
Cannot directly filter aggregate results.	Can filter aggregate results.
Does not require GROUP BY.					Commonly used with GROUP BY.
Example: where order_date = '2026-03-01'	Example: having count(*) > 3

Task 5 - Document the expected result set for every query.
