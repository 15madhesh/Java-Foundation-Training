create database telecom_db;
use telecom_db;

create table plans (
    plan_id int primary key,
    plan_name varchar(50),
    monthly_charge decimal(10,2),
    data_limit_gb decimal(10,2)
);

create table subscribers (
    subscriber_id int primary key,
    subscriber_name varchar(50),
    phone_number varchar(15),
    circle varchar(30),
    plan_id int,
    foreign key (plan_id) references plans(plan_id)
);

create table call_records (
    record_id int primary key,
    subscriber_id int,
    call_date date,
    call_minutes decimal(10,2),
    data_used_gb decimal(10,2),
    foreign key (subscriber_id) references subscribers(subscriber_id)
);

create table invoices (
    invoice_id int primary key,
    invoice_number varchar(30),
    subscriber_id int,
    invoice_date date,
    due_date date,
    invoice_amount decimal(10,2),
    payment_status varchar(20),
    foreign key (subscriber_id) references subscribers(subscriber_id)
);

insert into plans values
(1, 'Basic Plan', 199, 2),
(2, 'Smart Plan', 399, 5),
(3, 'Premium Plan', 599, 10),
(4, 'Unlimited Plan', 999, 20);

insert into subscribers values
(101, 'Arun', '9876543210', 'Chennai', 1),
(102, 'Bala', '9876543211', 'Madurai', 2),
(103, 'Kumar', '9876543212', 'Sivakasi', 3),
(104, 'Priya', '9876543213', 'Chennai', 4),
(105, 'Divya', '9876543214', 'Madurai', 2),
(106, 'Ravi', '9876543215', 'Coimbatore', 3),
(107, 'Meena', '9876543216', 'Chennai', 1),
(108, 'Surya', '9876543217', 'Madurai', 4),
(109, 'Vijay', '9876543218', 'Sivakasi', 2),
(110, 'Nithya', '9876543219', 'Coimbatore', 3);

insert into call_records values
(1, 101, '2026-12-01', 45, 1.5),
(2, 101, '2026-12-05', 30, 1.2),
(3, 102, '2026-12-02', 60, 3.0),
(4, 102, '2026-12-10', 40, 2.5),
(5, 103, '2026-12-03', 90, 6.0),
(6, 103, '2026-12-12', 50, 5.5),
(7, 104, '2026-12-04', 120, 12.0),
(8, 105, '2026-12-06', 35, 2.0),
(9, 106, '2026-12-08', 75, 8.0),
(10, 107, '2026-12-09', 25, 1.0),
(11, 109, '2026-12-11', 55, 4.0),
(12, 109, '2026-12-15', 30, 2.0);

insert into invoices values
(1, 'INV-2026-001', 101, '2026-11-01', '2026-11-15', 199, 'Paid'),
(2, 'INV-2026-002', 102, '2026-11-01', '2026-11-15', 399, 'Paid'),
(3, 'INV-2026-003', 103, '2026-11-05', '2026-11-20', 599, 'Unpaid'),
(4, 'INV-2026-004', 104, '2026-11-10', '2026-11-25', 999, 'Paid'),
(5, 'INV-2026-005', 105, '2026-12-01', '2026-12-10', 399, 'Unpaid'),
(6, 'INV-2026-006', 106, '2026-12-01', '2026-12-15', 599, 'Paid'),
(7, 'INV-2026-007', 107, '2026-12-05', '2026-12-20', 199, 'Unpaid'),
(8, 'INV-2026-008', 108, '2026-12-05', '2026-12-25', 999, 'Unpaid'),
(9, 'INV-2026-009', 109, '2026-12-10', '2026-12-30', 399, 'Paid'),
(10, 'INV-2026-010', 110, '2026-12-10', '2026-12-30', 599, 'Paid');

select * from plans;
select * from subscribers;
select * from call_records;
select * from invoices;

-- Task 1

-- 1: find total call minutes for each plan

select p.plan_id, p.plan_name, sum(cr.call_minutes) as total_call_minutes
from plans p
join subscribers s on p.plan_id = s.plan_id join call_records cr on s.subscriber_id = cr.subscriber_id
group by p.plan_id, p.plan_name;

+---------+----------------+--------------------+
| plan_id | plan_name      | total_call_minutes |
+---------+----------------+--------------------+
|       1 | Basic Plan     |             100.00 |
|       2 | Smart Plan     |             220.00 |
|       3 | Premium Plan   |             215.00 |
|       4 | Unlimited Plan |             120.00 |
+---------+----------------+--------------------+
4 rows in set (0.001 sec)

--  2: find subscribers who exceeded their data limit

select s.subscriber_id, s.subscriber_name, p.plan_name, p.data_limit_gb, sum(cr.data_used_gb) as total_data_used
from subscribers s
join plans p on s.plan_id = p.plan_id join call_records cr on s.subscriber_id = cr.subscriber_id
group by s.subscriber_id, s.subscriber_name,p.plan_name, p.data_limit_gb
having sum(cr.data_used_gb) > p.data_limit_gb;

+---------------+-----------------+--------------+---------------+-----------------+
| subscriber_id | subscriber_name | plan_name    | data_limit_gb | total_data_used |
+---------------+-----------------+--------------+---------------+-----------------+
|           101 | Arun            | Basic Plan   |          2.00 |            2.70 |
|           102 | Bala            | Smart Plan   |          5.00 |            5.50 |
|           109 | Vijay           | Smart Plan   |          5.00 |            6.00 |
|           103 | Kumar           | Premium Plan |         10.00 |           11.50 |
+---------------+-----------------+--------------+---------------+-----------------+
4 rows in set (0.001 sec)

-- 3: find month wise revenue

select date_format(invoice_date, '%Y-%m') as invoice_month, sum(invoice_amount) as total_revenue
from invoices where payment_status = 'Paid'
group by year(invoice_date), month(invoice_date)
order by year(invoice_date), month(invoice_date);



-- 4: find invoices overdue by more than 15 days

select invoice_id, invoice_number, subscriber_id, due_date, datediff(curdate(), due_date) as overdue_days
from invoices where payment_status = 'Unpaid'
and datediff(curdate(), due_date) > 15;

+------------+----------------+---------------+------------+--------------+
| invoice_id | invoice_number | subscriber_id | due_date   | overdue_days |
+------------+----------------+---------------+------------+--------------+
|          3 | INV-2026-003   |           103 | 2026-11-20 |           33 |
+------------+----------------+---------------+------------+--------------+
1 row in set (0.002 sec)

-- 5: find subscribers who have no usage records

select s.subscriber_id, s.subscriber_name
from subscribers s
left join call_records cr
on s.subscriber_id = cr.subscriber_id
where cr.record_id is null;

+---------------+-----------------+
| subscriber_id | subscriber_name |
+---------------+-----------------+
|           108 | Surya           |
|           110 | Nithya          |
+---------------+-----------------+
2 rows in set (0.000 sec)

-- 6: calculate average revenue per user (arpu) for each circle

select s.circle, round(sum(i.invoice_amount) / count(distinct s.subscriber_id), 2) as arpu
from subscribers s join invoices i on s.subscriber_id = i.subscriber_id
where i.payment_status = 'Paid'
group by s.circle;

+------------+--------+
| circle     | arpu   |
+------------+--------+
| Chennai    | 599.00 |
| Coimbatore | 599.00 |
| Madurai    | 399.00 |
| Sivakasi   | 399.00 |
+------------+--------+
4 rows in set (0.000 sec)

-- 7: find the number of subscribers using each plan

select p.plan_id, p.plan_name, count(s.subscriber_id) as total_subscribers
from plans p left join subscribers s on p.plan_id = s.plan_id
group by p.plan_id, p.plan_name
order by total_subscribers desc;

+---------+----------------+-------------------+
| plan_id | plan_name      | total_subscribers |
+---------+----------------+-------------------+
|       2 | Smart Plan     |                 3 |
|       3 | Premium Plan   |                 3 |
|       1 | Basic Plan     |                 2 |
|       4 | Unlimited Plan |                 2 |
+---------+----------------+-------------------+
4 rows in set (0.001 sec)

-- 8: find the top 10 subscribers based on data usage

select s.subscriber_id, s.subscriber_name, sum(cr.data_used_gb) as total_data_used
from subscribers s join call_records cr on s.subscriber_id = cr.subscriber_id
group by s.subscriber_id, s.subscriber_name
order by total_data_used desc limit 10;

+---------------+-----------------+-----------------+
| subscriber_id | subscriber_name | total_data_used |
+---------------+-----------------+-----------------+
|           104 | Priya           |           12.00 |
|           103 | Kumar           |           11.50 |
|           106 | Ravi            |            8.00 |
|           109 | Vijay           |            6.00 |
|           102 | Bala            |            5.50 |
|           101 | Arun            |            2.70 |
|           105 | Divya           |            2.00 |
|           107 | Meena           |            1.00 |
+---------------+-----------------+-----------------+
8 rows in set (0.001 sec)

-- Task 3 :
-- 1: find total data usage using sum

select sum(cr.data_used_gb) as total_data_usage
from subscribers s
left join call_records cr
on s.subscriber_id = cr.subscriber_id;

+------------------+
| total_data_usage |
+------------------+
|            48.70 |
+------------------+
1 row in set (0.001 sec)

-- 2: find average data usage using avg

select avg(cr.data_used_gb) as average_data_usage
from subscribers s
left join call_records cr
on s.subscriber_id = cr.subscriber_id;

+--------------------+
| average_data_usage |
+--------------------+
|           4.058333 |
+--------------------+
1 row in set (0.000 sec)

-- ques 3: replace null values with 0 using ifnull

select s.subscriber_id, s.subscriber_name, ifnull(sum(cr.data_used_gb), 0) as total_data_used
from subscribers s left join call_records cr
on s.subscriber_id = cr.subscriber_id
group by s.subscriber_id, s.subscriber_name;

+---------------+-----------------+-----------------+
| subscriber_id | subscriber_name | total_data_used |
+---------------+-----------------+-----------------+
|           101 | Arun            |            2.70 |
|           102 | Bala            |            5.50 |
|           103 | Kumar           |           11.50 |
|           104 | Priya           |           12.00 |
|           105 | Divya           |            2.00 |
|           106 | Ravi            |            8.00 |
|           107 | Meena           |            1.00 |
|           108 | Surya           |            0.00 |
|           109 | Vijay           |            6.00 |
|           110 | Nithya          |            0.00 |
+---------------+-----------------+-----------------+
10 rows in set (0.001 sec)

-- 4: replace null values with 0 using coalesce

select s.subscriber_id, s.subscriber_name, coalesce(sum(cr.data_used_gb), 0) as total_data_used
from subscribers s left join call_records cr on s.subscriber_id = cr.subscriber_id
group by s.subscriber_id, s.subscriber_name;

+---------------+-----------------+-----------------+
| subscriber_id | subscriber_name | total_data_used |
+---------------+-----------------+-----------------+
|           101 | Arun            |            2.70 |
|           102 | Bala            |            5.50 |
|           103 | Kumar           |           11.50 |
|           104 | Priya           |           12.00 |
|           105 | Divya           |            2.00 |
|           106 | Ravi            |            8.00 |
|           107 | Meena           |            1.00 |
|           108 | Surya           |            0.00 |
|           109 | Vijay           |            6.00 |
|           110 | Nithya          |            0.00 |
+---------------+-----------------+-----------------+
10 rows in set (0.001 sec)

-- 5: calculate average data usage by treating missing usage as 0

select avg(ifnull(cr.data_used_gb, 0)) as average_data_usage
from subscribers s left join call_records cr
on s.subscriber_id = cr.subscriber_id;

+--------------------+
| average_data_usage |
+--------------------+
|           3.478571 |
+--------------------+
1 row in set (0.001 sec)

-- Task 4 :
-- 1: show total revenue for each plan and circle

select p.plan_name, s.circle, sum(i.invoice_amount) as total_revenue
from plans p join subscribers s on p.plan_id = s.plan_id
join invoices i on s.subscriber_id = i.subscriber_id
where i.payment_status = 'Paid'
group by p.plan_name, s.circle order by p.plan_name, s.circle;

+----------------+------------+---------------+
| plan_name      | circle     | total_revenue |
+----------------+------------+---------------+
| Basic Plan     | Chennai    |        199.00 |
| Premium Plan   | Coimbatore |       1198.00 |
| Smart Plan     | Madurai    |        399.00 |
| Smart Plan     | Sivakasi   |        399.00 |
| Unlimited Plan | Chennai    |        999.00 |
+----------------+------------+---------------+
5 rows in set (0.001 sec)

-- Task 5 : Expected output for each query.