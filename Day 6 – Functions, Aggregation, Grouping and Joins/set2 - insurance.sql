create database insurance;

use insurance;

create table customers (
    customer_id int primary key,
    customer_name varchar(50),
    dob date,
    city varchar(50),
    phone varchar(15)
);

create table products (
    product_id int primary key,
    product_name varchar(50),
    product_type varchar(30)
);

create table agents (
    agent_id int primary key,
    agent_name varchar(50),
    city varchar(50)
);

create table policies (
    policy_id int primary key,
    policy_number varchar(30),
    customer_id int,
    product_id int,
    agent_id int,
    start_date date,
    expiry_date date,
    policy_status varchar(20),
    foreign key (customer_id) references customers(customer_id),
    foreign key (product_id) references products(product_id),
    foreign key (agent_id) references agents(agent_id)
);

create table premiums (
    premium_id int primary key,
    policy_id int,
    premium_amount decimal(10,2),
    payment_date date,
    payment_status varchar(20),
    foreign key (policy_id) references policies(policy_id)
);

create table claims (
    claim_id int primary key,
    policy_id int,
    claim_amount decimal(10,2),
    claim_date date,
    claim_status varchar(20),
    foreign key (policy_id) references policies(policy_id)
);

insert into customers values
(101, 'Arun', '1990-05-12', 'Chennai', '9876543210'),
(102, 'Bala', '1985-08-20', 'Madurai', '9876543211'),
(103, 'Kumar', '2000-03-15', 'Sivakasi', '9876543212'),
(104, 'Priya', '1995-11-25', 'Chennai', '9876543213'),
(105, 'Divya', '1978-07-10', 'Madurai', '9876543214'),
(106, 'Ravi', '1965-02-18', 'Sivakasi', '9876543215'),
(107, 'Meena', '2003-09-05', 'Chennai', '9876543216'),
(108, 'Surya', '1988-12-30', 'Madurai', '9876543217'),
(109, 'Vijay', '1998-06-22', 'Sivakasi', '9876543218'),
(110, 'Nithya', '1972-04-14', 'Chennai', '9876543219');

insert into products values
(1, 'Health Insurance', 'Health'),
(2, 'Life Insurance', 'Life'),
(3, 'Car Insurance', 'Motor'),
(4, 'Bike Insurance', 'Motor'),
(5, 'Travel Insurance', 'Travel'),
(6, 'Family Health Plan', 'Health'),
(7, 'Term Insurance', 'Life'),
(8, 'Vehicle Protection', 'Motor'),
(9, 'Senior Health Plan', 'Health'),
(10, 'International Travel', 'Travel');

insert into agents values
(201, 'Rajesh', 'Chennai'),
(202, 'Suresh', 'Madurai'),
(203, 'Anitha', 'Sivakasi'),
(204, 'Karthik', 'Chennai'),
(205, 'Priyanka', 'Madurai'),
(206, 'Manoj', 'Sivakasi'),
(207, 'Deepa', 'Chennai'),
(208, 'Vignesh', 'Madurai'),
(209, 'Sathya', 'Sivakasi'),
(210, 'Ganesh', 'Chennai');

insert into policies values
(1001, 'POL-2026-001', 101, 1, 201, '2026-01-01', '2026-12-28', 'Active'),
(1002, 'POL-2026-002', 102, 2, 202, '2026-02-01', '2027-01-05', 'Active'),
(1003, 'POL-2026-003', 101, 3, 203, '2026-03-01', '2027-06-15', 'Active'),
(1004, 'POL-2026-004', 103, 4, 201, '2026-04-01', '2026-12-30', 'Active'),
(1005, 'POL-2026-005', 104, 5, 204, '2026-05-01', '2027-01-15', 'Active'),
(1006, 'POL-2026-006', 105, 6, 205, '2026-06-01', '2027-08-20', 'Active'),
(1007, 'POL-2026-007', 106, 7, 202, '2026-07-01', '2026-11-30', 'Expired'),
(1008, 'POL-2026-008', 107, 8, 206, '2026-08-01', '2027-02-10', 'Active'),
(1009, 'POL-2026-009', 108, 9, 207, '2026-09-01', '2027-01-20', 'Active'),
(1010, 'POL-2026-010', 109, 10, 208, '2026-10-01', '2027-05-25', 'Active');

insert into premiums values
(1, 1001, 10000, '2026-01-01', 'Paid'),
(2, 1002, 15000, '2026-02-01', 'Paid'),
(3, 1003, 8000, '2026-03-01', 'Paid'),
(4, 1004, 7000, '2026-04-01', 'Paid'),
(5, 1005, 5000, '2026-05-01', 'Paid'),
(6, 1006, 12000, '2026-06-01', 'Paid'),
(7, 1007, 18000, '2026-07-01', 'Paid'),
(8, 1008, 6000, '2026-08-01', 'Paid'),
(9, 1009, 9000, '2026-09-01', 'Paid'),
(10, 1010, 4000, '2026-10-01', 'Paid');

insert into claims values
(1, 1001, 8000, '2026-02-10', 'Approved'),
(2, 1001, 2000, '2026-03-15', 'Approved'),
(3, 1002, 5000, '2026-04-20', 'Approved'),
(4, 1003, 3000, '2026-05-10', 'Approved'),
(5, 1004, 6000, '2026-06-15', 'Approved'),
(6, 1005, 4500, '2026-07-20', 'Approved'),
(7, 1006, 10000, '2026-08-25', 'Approved'),
(8, 1008, 2000, '2026-09-10', 'Pending'),
(9, 1009, 7000, '2026-10-15', 'Approved'),
(10, 1002, 3000, '2026-11-20', 'Approved');

select * from customers;

select * from products;

select * from agents;

select * from policies;

select * from premiums;

select * from claims;

-- Task 1

-- 1: find policies expiring in the next 30 days

select policy_id, policy_number, customer_id, expiry_date
from policies where policy_status = 'Active'
and expiry_date between curdate() and date_add(curdate(), interval 30 day);

+-----------+---------------+-------------+-------------+
| policy_id | policy_number | customer_id | expiry_date |
+-----------+---------------+-------------+-------------+
|      1001 | POL-2026-001  |         101 | 2026-12-28  |
|      1002 | POL-2026-002  |         102 | 2027-01-05  |
|      1004 | POL-2026-004  |         103 | 2026-12-30  |
|      1005 | POL-2026-005  |         104 | 2027-01-15  |
|      1009 | POL-2026-009  |         108 | 2027-01-20  |
+-----------+---------------+-------------+-------------+
5 rows in set (0.001 sec)

-- 2: calculate total premium collected for each product

select pr.product_id, pr.product_name, sum(pm.premium_amount) as total_premium
from products pr join policies p on pr.product_id = p.product_id
join premiums pm on p.policy_id = pm.policy_id
group by pr.product_id, pr.product_name order by total_premium desc;

+------------+----------------------+---------------+
| product_id | product_name         | total_premium |
+------------+----------------------+---------------+
|          7 | Term Insurance       |      18000.00 |
|          2 | Life Insurance       |      15000.00 |
|          6 | Family Health Plan   |      12000.00 |
|          1 | Health Insurance     |      10000.00 |
|          9 | Senior Health Plan   |       9000.00 |
|          3 | Car Insurance        |       8000.00 |
|          4 | Bike Insurance       |       7000.00 |
|          8 | Vehicle Protection   |       6000.00 |
|          5 | Travel Insurance     |       5000.00 |
|         10 | International Travel |       4000.00 |
+------------+----------------------+---------------+
10 rows in set (0.001 sec)

-- 3: find customers having more than one active policy

select c.customer_id, c.customer_name, count(p.policy_id) as total_policies
from customers c join policies p on c.customer_id = p.customer_id
where p.policy_status = 'Active'
group by c.customer_id, c.customer_name having count(p.policy_id) > 1;

+-------------+---------------+----------------+
| customer_id | customer_name | total_policies |
+-------------+---------------+----------------+
|         101 | Arun          |              2 |
+-------------+---------------+----------------+
1 row in set (0.002 sec)

-- 4: calculate claim ratio for each product

select pr.product_name, sum(coalesce(cl.claim_amount, 0)) as total_claim, sum(pm.premium_amount) as total_premium,
round(sum(coalesce(cl.claim_amount, 0)) * 100 / sum(pm.premium_amount), 2) as claim_ratio
from products pr join policies p on pr.product_id = p.product_id join premiums pm on p.policy_id = pm.policy_id
left join claims cl on p.policy_id = cl.policy_id group by pr.product_id, pr.product_name;

+----------------------+-------------+---------------+-------------+
| product_name         | total_claim | total_premium | claim_ratio |
+----------------------+-------------+---------------+-------------+
| Health Insurance     |    10000.00 |      20000.00 |       50.00 |
| Life Insurance       |     8000.00 |      30000.00 |       26.67 |
| Car Insurance        |     3000.00 |       8000.00 |       37.50 |
| Bike Insurance       |     6000.00 |       7000.00 |       85.71 |
| Travel Insurance     |     4500.00 |       5000.00 |       90.00 |
| Family Health Plan   |    10000.00 |      12000.00 |       83.33 |
| Term Insurance       |        0.00 |      18000.00 |        0.00 |
| Vehicle Protection   |     2000.00 |       6000.00 |       33.33 |
| Senior Health Plan   |     7000.00 |       9000.00 |       77.78 |
| International Travel |        0.00 |       4000.00 |        0.00 |
+----------------------+-------------+---------------+-------------+
10 rows in set (0.002 sec)

-- 5: find policies that do not have any claims

select p.policy_id, p.policy_number, p.customer_id, pr.product_name
from policies p join products pr on p.product_id = pr.product_id
left join claims cl on p.policy_id = cl.policy_id
where cl.claim_id is null;

+-----------+---------------+-------------+----------------------+
| policy_id | policy_number | customer_id | product_name         |
+-----------+---------------+-------------+----------------------+
|      1007 | POL-2026-007  |         106 | Term Insurance       |
|      1010 | POL-2026-010  |         109 | International Travel |
+-----------+---------------+-------------+----------------------+
2 rows in set (0.001 sec)

-- ques 6: find average premium based on customer age band

select
    case
        when timestampdiff(year, c.dob, curdate()) < 30 then 'below 30'
        when timestampdiff(year, c.dob, curdate()) between 30 and 49 then '30-49'
        else '50 and above'
    end as age_band,
    round(avg(pm.premium_amount), 2) as average_premium
from customers c join policies p on c.customer_id = p.customer_id
join premiums pm on p.policy_id = pm.policy_id group by age_band;

+--------------+-----------------+
| age_band     | average_premium |
+--------------+-----------------+
| 30-49        |         9833.33 |
| below 30     |         5666.67 |
| 50 and above |        18000.00 |
+--------------+-----------------+
3 rows in set (0.005 sec)

-- 7: find the number of new policies created each month

select date_format(start_date, '%Y-%m') as policy_month, count(policy_id) as total_policies
from policies group by year(start_date), month(start_date) order by year(start_date), month(start_date);

-- 8: find the top 5 agents based on total premium

select a.agent_id, a.agent_name, sum(pm.premium_amount) as total_premium
from agents a join policies p on a.agent_id = p.agent_id
join premiums pm on p.policy_id = pm.policy_id
group by a.agent_id, a.agent_name order by total_premium desc limit 5;

+----------+------------+---------------+
| agent_id | agent_name | total_premium |
+----------+------------+---------------+
|      202 | Suresh     |      33000.00 |
|      201 | Rajesh     |      17000.00 |
|      205 | Priyanka   |      12000.00 |
|      207 | Deepa      |       9000.00 |
|      203 | Anitha     |       8000.00 |
+----------+------------+---------------+
5 rows in set (0.001 sec)

-- Task 2


-- 1: display policy expiry date and renewal reminder date date_add()

select policy_id, policy_number, expiry_date, date_add(expiry_date, interval 30 day) as renewal_reminder_date
from policies;

+-----------+---------------+-------------+-----------------------+
| policy_id | policy_number | expiry_date | renewal_reminder_date |
+-----------+---------------+-------------+-----------------------+
|      1001 | POL-2026-001  | 2026-12-28  | 2027-01-27            |
|      1002 | POL-2026-002  | 2027-01-05  | 2027-02-04            |
|      1003 | POL-2026-003  | 2027-06-15  | 2027-07-15            |
|      1004 | POL-2026-004  | 2026-12-30  | 2027-01-29            |
|      1005 | POL-2026-005  | 2027-01-15  | 2027-02-14            |
|      1006 | POL-2026-006  | 2027-08-20  | 2027-09-19            |
|      1007 | POL-2026-007  | 2026-11-30  | 2026-12-30            |
|      1008 | POL-2026-008  | 2027-02-10  | 2027-03-12            |
|      1009 | POL-2026-009  | 2027-01-20  | 2027-02-19            |
|      1010 | POL-2026-010  | 2027-05-25  | 2027-06-24            |
+-----------+---------------+-------------+-----------------------+
10 rows in set (0.001 sec)

-- 2: find the number of days remaining for each policy datediff()

select policy_id, policy_number, expiry_date, datediff(expiry_date, curdate()) as remaining_days
from policies;

+-----------+---------------+-------------+----------------+
| policy_id | policy_number | expiry_date | remaining_days |
+-----------+---------------+-------------+----------------+
|      1001 | POL-2026-001  | 2026-12-28  |              5 |
|      1002 | POL-2026-002  | 2027-01-05  |             13 |
|      1003 | POL-2026-003  | 2027-06-15  |            174 |
|      1004 | POL-2026-004  | 2026-12-30  |              7 |
|      1005 | POL-2026-005  | 2027-01-15  |             23 |
|      1006 | POL-2026-006  | 2027-08-20  |            240 |
|      1007 | POL-2026-007  | 2026-11-30  |            -23 |
|      1008 | POL-2026-008  | 2027-02-10  |             49 |
|      1009 | POL-2026-009  | 2027-01-20  |             28 |
|      1010 | POL-2026-010  | 2027-05-25  |            153 |
+-----------+---------------+-------------+----------------+
10 rows in set (0.001 sec)

-- 3: divide customers into different age groups case()

select customer_id, customer_name,
       timestampdiff(year, dob, curdate()) as age,
       case
           when timestampdiff(year, dob, curdate()) < 30 then 'below 30'
           when timestampdiff(year, dob, curdate()) between 30 and 49 then '30-49'
           else '50 and above'
       end as age_band
from customers;

+-------------+---------------+------+--------------+
| customer_id | customer_name | age  | age_band     |
+-------------+---------------+------+--------------+
|         101 | Arun          |   36 | 30-49        |
|         102 | Bala          |   41 | 30-49        |
|         103 | Kumar         |   26 | below 30     |
|         104 | Priya         |   31 | 30-49        |
|         105 | Divya         |   48 | 30-49        |
|         106 | Ravi          |   61 | 50 and above |
|         107 | Meena         |   23 | below 30     |
|         108 | Surya         |   37 | 30-49        |
|         109 | Vijay         |   28 | below 30     |
|         110 | Nithya        |   54 | 50 and above |
+-------------+---------------+------+--------------+
10 rows in set (0.001 sec)

-- 4: display customer name and city as a single column concat()

select customer_id, concat(customer_name, ' ', city) as customer_details
from customers;

+-------------+------------------+
| customer_id | customer_details |
+-------------+------------------+
|         101 | Arun Chennai     |
|         102 | Bala Madurai     |
|         103 | Kumar Sivakasi   |
|         104 | Priya Chennai    |
|         105 | Divya Madurai    |
|         106 | Ravi Sivakasi    |
|         107 | Meena Chennai    |
|         108 | Surya Madurai    |
|         109 | Vijay Sivakasi   |
|         110 | Nithya Chennai   |
+-------------+------------------+
10 rows in set (0.001 sec)

-- 5: display policy numbers with only the last three characters visible substring()

select policy_id, concat('XXXX-', substring(policy_number, -3)) as masked_policy_number
from policies;

+-----------+----------------------+
| policy_id | masked_policy_number |
+-----------+----------------------+
|      1001 | XXXX-001             |
|      1002 | XXXX-002             |
|      1003 | XXXX-003             |
|      1004 | XXXX-004             |
|      1005 | XXXX-005             |
|      1006 | XXXX-006             |
|      1007 | XXXX-007             |
|      1008 | XXXX-008             |
|      1009 | XXXX-009             |
|      1010 | XXXX-010             |
+-----------+----------------------+
10 rows in set (0.002 sec)

-- Task 3 :
--  1: find products whose claim ratio is above 60 percent

select pr.product_id, pr.product_name,
       sum(coalesce(cl.total_claim, 0)) as total_claim,
       sum(pm.premium_amount) as total_premium,
       round( sum(coalesce(cl.total_claim, 0)) * 100 / sum(pm.premium_amount), 2 ) as claim_ratio
from products pr join policies p on pr.product_id = p.product_id
join premiums pm on p.policy_id = pm.policy_id
left join (
    select policy_id, sum(claim_amount) as total_claim
    from claims
    group by policy_id
) cl on p.policy_id = cl.policy_id
group by pr.product_id, pr.product_name
having claim_ratio > 60;

+------------+--------------------+-------------+---------------+-------------+
| product_id | product_name       | total_claim | total_premium | claim_ratio |
+------------+--------------------+-------------+---------------+-------------+
|          1 | Health Insurance   |    10000.00 |      10000.00 |      100.00 |
|          4 | Bike Insurance     |     6000.00 |       7000.00 |       85.71 |
|          5 | Travel Insurance   |     4500.00 |       5000.00 |       90.00 |
|          6 | Family Health Plan |    10000.00 |      12000.00 |       83.33 |
|          9 | Senior Health Plan |     7000.00 |       9000.00 |       77.78 |
+------------+--------------------+-------------+---------------+-------------+
5 rows in set (0.004 sec)

-- Task 4 :

--  1: display policies along with customer details (inner join)
--  displays only policies that have matching customer records in both tables.

select p.policy_id, p.policy_number, c.customer_name, c.city
from policies p
inner join customers c on p.customer_id = c.customer_id;

+-----------+---------------+---------------+----------+
| policy_id | policy_number | customer_name | city     |
+-----------+---------------+---------------+----------+
|      1001 | POL-2026-001  | Arun          | Chennai  |
|      1002 | POL-2026-002  | Bala          | Madurai  |
|      1003 | POL-2026-003  | Arun          | Chennai  |
|      1004 | POL-2026-004  | Kumar         | Sivakasi |
|      1005 | POL-2026-005  | Priya         | Chennai  |
|      1006 | POL-2026-006  | Divya         | Madurai  |
|      1007 | POL-2026-007  | Ravi          | Sivakasi |
|      1008 | POL-2026-008  | Meena         | Chennai  |
|      1009 | POL-2026-009  | Surya         | Madurai  |
|      1010 | POL-2026-010  | Vijay         | Sivakasi |
+-----------+---------------+---------------+----------+
10 rows in set (0.001 sec)

-- 2: display all policies including policies without claims (left join)
-- It displays all policies, even when no claim exists. Missing claim details are displayed as NULL.

select p.policy_id, p.policy_number, cl.claim_id, cl.claim_amount
from policies p
left join claims cl on p.policy_id = cl.policy_id;

+-----------+---------------+----------+--------------+
| policy_id | policy_number | claim_id | claim_amount |
+-----------+---------------+----------+--------------+
|      1001 | POL-2026-001  |        1 |      8000.00 |
|      1001 | POL-2026-001  |        2 |      2000.00 |
|      1002 | POL-2026-002  |        3 |      5000.00 |
|      1002 | POL-2026-002  |       10 |      3000.00 |
|      1003 | POL-2026-003  |        4 |      3000.00 |
|      1004 | POL-2026-004  |        5 |      6000.00 |
|      1005 | POL-2026-005  |        6 |      4500.00 |
|      1006 | POL-2026-006  |        7 |     10000.00 |
|      1007 | POL-2026-007  |     NULL |         NULL |
|      1008 | POL-2026-008  |        8 |      2000.00 |
|      1009 | POL-2026-009  |        9 |      7000.00 |
|      1010 | POL-2026-010  |     NULL |         NULL |
+-----------+---------------+----------+--------------+
12 rows in set (0.001 sec)

-- 3: display all possible product and agent combinations (cross join)
-- combines every product with every agent without requiring a matching condition. 
-- With 10 products and 10 agents, it generates 100 combinations.

select pr.product_name, a.agent_name
from products pr
cross join agents a;

+----------------------+------------+
| product_name         | agent_name |
+----------------------+------------+
| International Travel | Rajesh     |
| Senior Health Plan   | Rajesh     |
| Vehicle Protection   | Rajesh     |
| Term Insurance       | Rajesh     |
| Family Health Plan   | Rajesh     |
| Travel Insurance     | Rajesh     |
| Bike Insurance       | Rajesh     |
| Car Insurance        | Rajesh     |
| Life Insurance       | Rajesh     |
| Health Insurance     | Rajesh     |
| International Travel | Suresh     |
| Senior Health Plan   | Suresh     |
| Vehicle Protection   | Suresh     |
| Term Insurance       | Suresh     |
| Family Health Plan   | Suresh     |
| Travel Insurance     | Suresh     |
| Bike Insurance       | Suresh     |
| Car Insurance        | Suresh     |
| Life Insurance       | Suresh     |
| Health Insurance     | Suresh     |
| International Travel | Anitha     |
| Senior Health Plan   | Anitha     |
| Vehicle Protection   | Anitha     |
| Term Insurance       | Anitha     |
| Family Health Plan   | Anitha     |
| Travel Insurance     | Anitha     |
| Bike Insurance       | Anitha     |
| Car Insurance        | Anitha     |
| Life Insurance       | Anitha     |
| Health Insurance     | Anitha     |
| International Travel | Karthik    |
| Senior Health Plan   | Karthik    |
| Vehicle Protection   | Karthik    |
| Term Insurance       | Karthik    |
| Family Health Plan   | Karthik    |
| Travel Insurance     | Karthik    |
| Bike Insurance       | Karthik    |
| Car Insurance        | Karthik    |
| Life Insurance       | Karthik    |
| Health Insurance     | Karthik    |
| International Travel | Priyanka   |
| Senior Health Plan   | Priyanka   |
| Vehicle Protection   | Priyanka   |
| Term Insurance       | Priyanka   |
| Family Health Plan   | Priyanka   |
| Travel Insurance     | Priyanka   |
| Bike Insurance       | Priyanka   |
| Car Insurance        | Priyanka   |
| Life Insurance       | Priyanka   |
| Health Insurance     | Priyanka   |
| International Travel | Manoj      |
| Senior Health Plan   | Manoj      |
| Vehicle Protection   | Manoj      |
| Term Insurance       | Manoj      |
| Family Health Plan   | Manoj      |
| Travel Insurance     | Manoj      |
| Bike Insurance       | Manoj      |
| Car Insurance        | Manoj      |
| Life Insurance       | Manoj      |
| Health Insurance     | Manoj      |
| International Travel | Deepa      |
| Senior Health Plan   | Deepa      |
| Vehicle Protection   | Deepa      |
| Term Insurance       | Deepa      |
| Family Health Plan   | Deepa      |
| Travel Insurance     | Deepa      |
| Bike Insurance       | Deepa      |
| Car Insurance        | Deepa      |
| Life Insurance       | Deepa      |
| Health Insurance     | Deepa      |
| International Travel | Vignesh    |
| Senior Health Plan   | Vignesh    |
| Vehicle Protection   | Vignesh    |
| Term Insurance       | Vignesh    |
| Family Health Plan   | Vignesh    |
| Travel Insurance     | Vignesh    |
| Bike Insurance       | Vignesh    |
| Car Insurance        | Vignesh    |
| Life Insurance       | Vignesh    |
| Health Insurance     | Vignesh    |
| International Travel | Sathya     |
| Senior Health Plan   | Sathya     |
| Vehicle Protection   | Sathya     |
| Term Insurance       | Sathya     |
| Family Health Plan   | Sathya     |
| Travel Insurance     | Sathya     |
| Bike Insurance       | Sathya     |
| Car Insurance        | Sathya     |
| Life Insurance       | Sathya     |
| Health Insurance     | Sathya     |
| International Travel | Ganesh     |
| Senior Health Plan   | Ganesh     |
| Vehicle Protection   | Ganesh     |
| Term Insurance       | Ganesh     |
| Family Health Plan   | Ganesh     |
| Travel Insurance     | Ganesh     |
| Bike Insurance       | Ganesh     |
| Car Insurance        | Ganesh     |
| Life Insurance       | Ganesh     |
| Health Insurance     | Ganesh     |
+----------------------+------------+
100 rows in set (0.002 sec)

-- Task 5 : Output of each query.