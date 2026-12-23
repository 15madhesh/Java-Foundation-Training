use bank_db;

insert into customer (customer_name, address) values
('Arun', 'Chennai'),
('Bala', 'Madurai'),
('Kumar', 'Sivakasi'),
('Priya', 'Coimbatore'),
('Divya', 'Chennai'),
('Ravi', 'Madurai'),
('Meena', 'Sivakasi'),
('Surya', 'Chennai'),
('Vijay', 'Madurai'),
('Nithya', 'Coimbatore');

insert into branch (branch_name) values
('Chennai Main'),
('Madurai Main'),
('Sivakasi Main'),
('Coimbatore Main'),
('Trichy Main'),
('Salem Main'),
('Erode Main'),
('Tirunelveli Main'),
('Vellore Main'),
('Theni Main');

insert into manager (manager_name, branch_id) values
('Rajesh', 1),
('Suresh', 2),
('Anitha', 3),
('Karthik', 4),
('Priyanka', 5),
('Manoj', 6),
('Deepa', 7),
('Vignesh', 8),
('Sathya', 9),
('Ganesh', 10);

insert into account_type (account_type) values
('Savings'),
('Current'),
('Salary');

insert into account
(account_number, customer_id, account_type_id, branch_id, manager_id, balance)
values
('ACC101', 1, 1, 1, 1, 50000),
('ACC102', 2, 2, 2, 2, 75000),
('ACC103', 1, 1, 1, 1, 30000),
('ACC104', 3, 3, 3, 3, 40000),
('ACC105', 4, 1, 4, 4, 90000),
('ACC106', 5, 2, 1, 1, 120000),
('ACC107', 6, 1, 2, 2, 25000),
('ACC108', 7, 3, 3, 3, 60000),
('ACC109', 8, 1, 1, 1, 150000),
('ACC110', 9, 2, 2, 2, 80000);

-- update account balance

update account set balance = 95000
where account_number = 'ACC101';

select * from account
where account_number = 'ACC101';
+------------+----------------+-------------+-----------------+-----------+------------+----------+-------------+
| account_id | account_number | customer_id | account_type_id | branch_id | manager_id | balance  | opened_date |
+------------+----------------+-------------+-----------------+-----------+------------+----------+-------------+
|          1 | ACC101         |           1 |               1 |         1 |          1 | 95000.00 | 2026-10-05  |
+------------+----------------+-------------+-----------------+-----------+------------+----------+-------------+
1 row in set (0.001 sec)


-- delete an account

delete from account
where account_number = 'ACC110';

select * from account;
+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
| account_id | account_number | customer_id | account_type_id | branch_id | manager_id | balance   | opened_date |
+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
|          1 | ACC101         |           1 |               1 |         1 |          1 |  95000.00 | 2026-10-05  |
|          2 | ACC102         |           2 |               2 |         2 |          2 |  75000.00 | 2026-10-10  |
|          3 | ACC103         |           1 |               1 |         1 |          1 |  30000.00 | 2026-10-15  |
|          4 | ACC104         |           3 |               3 |         3 |          3 |  40000.00 | 2026-11-01  |
|          5 | ACC105         |           4 |               1 |         4 |          4 |  90000.00 | 2026-11-05  |
|          6 | ACC106         |           5 |               2 |         1 |          1 | 120000.00 | 2026-11-10  |
|          7 | ACC107         |           6 |               1 |         2 |          2 |  25000.00 | 2026-12-01  |
|          8 | ACC108         |           7 |               3 |         3 |          3 |  60000.00 | 2026-12-05  |
|          9 | ACC109         |           8 |               1 |         1 |          1 | 150000.00 | 2026-12-10  |
+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
9 rows in set (0.000 sec)

-- accounts with balance above 50000 and account type savings

select * from account where balance > 50000 and account_type_id = 1;

+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
| account_id | account_number | customer_id | account_type_id | branch_id | manager_id | balance   | opened_date |
+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
|          1 | ACC101         |           1 |               1 |         1 |          1 |  95000.00 | 2026-10-05  |
|          5 | ACC105         |           4 |               1 |         4 |          4 |  90000.00 | 2026-11-05  |
|          9 | ACC109         |           8 |               1 |         1 |          1 | 150000.00 | 2026-12-10  |
+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
3 rows in set (0.000 sec)

--  find accounts belonging to customer 1 or customer 2

select * from account where customer_id = 1 or customer_id = 2;

+------------+----------------+-------------+-----------------+-----------+------------+----------+-------------+
| account_id | account_number | customer_id | account_type_id | branch_id | manager_id | balance  | opened_date |
+------------+----------------+-------------+-----------------+-----------+------------+----------+-------------+
|          1 | ACC101         |           1 |               1 |         1 |          1 | 95000.00 | 2026-10-05  |
|          3 | ACC103         |           1 |               1 |         1 |          1 | 30000.00 | 2026-10-15  |
|          2 | ACC102         |           2 |               2 |         2 |          2 | 75000.00 | 2026-10-10  |
+------------+----------------+-------------+-----------------+-----------+------------+----------+-------------+
3 rows in set (0.002 sec)

-- find accounts belonging to selected branches

select * from account
where branch_id in (1, 2, 3);

+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
| account_id | account_number | customer_id | account_type_id | branch_id | manager_id | balance   | opened_date |
+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
|          1 | ACC101         |           1 |               1 |         1 |          1 |  95000.00 | 2026-10-05  |
|          2 | ACC102         |           2 |               2 |         2 |          2 |  75000.00 | 2026-10-10  |
|          3 | ACC103         |           1 |               1 |         1 |          1 |  30000.00 | 2026-10-15  |
|          4 | ACC104         |           3 |               3 |         3 |          3 |  40000.00 | 2026-11-01  |
|          6 | ACC106         |           5 |               2 |         1 |          1 | 120000.00 | 2026-11-10  |
|          7 | ACC107         |           6 |               1 |         2 |          2 |  25000.00 | 2026-12-01  |
|          8 | ACC108         |           7 |               3 |         3 |          3 |  60000.00 | 2026-12-05  |
|          9 | ACC109         |           8 |               1 |         1 |          1 | 150000.00 | 2026-12-10  |
+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
8 rows in set (0.002 sec)


--  find accounts with balance between 30000 and 100000

select * from account
where balance between 30000 and 100000;

+------------+----------------+-------------+-----------------+-----------+------------+----------+-------------+
| account_id | account_number | customer_id | account_type_id | branch_id | manager_id | balance  | opened_date |
+------------+----------------+-------------+-----------------+-----------+------------+----------+-------------+
|          1 | ACC101         |           1 |               1 |         1 |          1 | 95000.00 | 2026-10-05  |
|          2 | ACC102         |           2 |               2 |         2 |          2 | 75000.00 | 2026-10-10  |
|          3 | ACC103         |           1 |               1 |         1 |          1 | 30000.00 | 2026-10-15  |
|          4 | ACC104         |           3 |               3 |         3 |          3 | 40000.00 | 2026-11-01  |
|          5 | ACC105         |           4 |               1 |         4 |          4 | 90000.00 | 2026-11-05  |
|          8 | ACC108         |           7 |               3 |         3 |          3 | 60000.00 | 2026-12-05  |
+------------+----------------+-------------+-----------------+-----------+------------+----------+-------------+
6 rows in set (0.000 sec)

-- find account numbers starting with ACC10

select * from account
where account_number like 'ACC10%';

+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
| account_id | account_number | customer_id | account_type_id | branch_id | manager_id | balance   | opened_date |
+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
|          1 | ACC101         |           1 |               1 |         1 |          1 |  95000.00 | 2026-10-05  |
|          2 | ACC102         |           2 |               2 |         2 |          2 |  75000.00 | 2026-10-10  |
|          3 | ACC103         |           1 |               1 |         1 |          1 |  30000.00 | 2026-10-15  |
|          4 | ACC104         |           3 |               3 |         3 |          3 |  40000.00 | 2026-11-01  |
|          5 | ACC105         |           4 |               1 |         4 |          4 |  90000.00 | 2026-11-05  |
|          6 | ACC106         |           5 |               2 |         1 |          1 | 120000.00 | 2026-11-10  |
|          7 | ACC107         |           6 |               1 |         2 |          2 |  25000.00 | 2026-12-01  |
|          8 | ACC108         |           7 |               3 |         3 |          3 |  60000.00 | 2026-12-05  |
|          9 | ACC109         |           8 |               1 |         1 |          1 | 150000.00 | 2026-12-10  |
+------------+----------------+-------------+-----------------+-----------+------------+-----------+-------------+
9 rows in set (0.000 sec)

-- find accounts opened in the last quarter with balance above 50000

select account_number, customer_id, balance, opened_date
from account where opened_date between '2026-10-01' and '2026-12-31' and balance > 50000;

+----------------+-------------+-----------+-------------+
| account_number | customer_id | balance   | opened_date |
+----------------+-------------+-----------+-------------+
| ACC101         |           1 |  95000.00 | 2026-10-05  |
| ACC102         |           2 |  75000.00 | 2026-10-10  |
| ACC105         |           4 |  90000.00 | 2026-11-05  |
| ACC106         |           5 | 120000.00 | 2026-11-10  |
| ACC108         |           7 |  60000.00 | 2026-12-05  |
| ACC109         |           8 | 150000.00 | 2026-12-10  |
+----------------+-------------+-----------+-------------+
6 rows in set (0.001 sec)
