use bank_db;
-- add kyc_status column to customer table

alter table customer
add kyc_status varchar(20) default 'Pending';

select * from customer;

+-------------+---------------+------------+------------+
| customer_id | customer_name | address    | kyc_status |
+-------------+---------------+------------+------------+
|           1 | Arun          | Chennai    | Pending    |
|           2 | Bala          | Madurai    | Pending    |
|           3 | Kumar         | Sivakasi   | Pending    |
|           4 | Priya         | Coimbatore | Pending    |
|           5 | Divya         | Chennai    | Pending    |
|           6 | Ravi          | Madurai    | Pending    |
|           7 | Meena         | Sivakasi   | Pending    |
|           8 | Surya         | Chennai    | Pending    |
|           9 | Vijay         | Madurai    | Pending    |
|          10 | Nithya        | Coimbatore | Pending    |
+-------------+---------------+------------+------------+
10 rows in set (0.000 sec)

update customer
set kyc_status = 'Verified'
where customer_id in (1, 2, 3);

select customer_id, customer_name, kyc_status
from customer;

+-------------+---------------+------------+
| customer_id | customer_name | kyc_status |
+-------------+---------------+------------+
|           1 | Arun          | Verified   |
|           2 | Bala          | Verified   |
|           3 | Kumar         | Verified   |
|           4 | Priya         | Pending    |
|           5 | Divya         | Pending    |
|           6 | Ravi          | Pending    |
|           7 | Meena         | Pending    |
|           8 | Surya         | Pending    |
|           9 | Vijay         | Pending    |
|          10 | Nithya        | Pending    |
+-------------+---------------+------------+
10 rows in set (0.001 sec)

rename table manager to relationship_manager;

show tables;

+----------------------+
| Tables_in_bank_db    |
+----------------------+
| account              |
| account_type         |
| branch               |
| customer             |
| relationship_manager |
+----------------------+
5 rows in set (0.001 sec)

select constraint_name, table_name, column_name
from information_schema.key_column_usage
where table_schema = 'bank_db'
and table_name = 'account'
and referenced_table_name is not null;

+-----------------+------------+-----------------+
| CONSTRAINT_NAME | TABLE_NAME | COLUMN_NAME     |
+-----------------+------------+-----------------+
| account_ibfk_1  | account    | customer_id     |
| account_ibfk_2  | account    | account_type_id |
| account_ibfk_3  | account    | branch_id       |
| account_ibfk_4  | account    | manager_id      |
+-----------------+------------+-----------------+
4 rows in set (0.002 sec)


alter table account
drop foreign key account_ibfk_3;

desc account;
+-----------------+---------------+------+-----+---------+----------------+
| Field           | Type          | Null | Key | Default | Extra          |
+-----------------+---------------+------+-----+---------+----------------+
| account_id      | int           | NO   | PRI | NULL    | auto_increment |
| account_number  | varchar(20)   | NO   | UNI | NULL    |                |
| customer_id     | int           | NO   | MUL | NULL    |                |
| account_type_id | int           | NO   | MUL | NULL    |                |
| branch_id       | int           | NO   | MUL | NULL    |                |
| manager_id      | int           | NO   | MUL | NULL    |                |
| balance         | decimal(12,2) | NO   |     | 0.00    |                |
| opened_date     | date          | YES  |     | NULL    |                |
+-----------------+---------------+------+-----+---------+----------------+
8 rows in set (0.005 sec)

select constraint_name, column_name, referenced_table_name
from information_schema.key_column_usage where table_schema = 'bank_db'
and table_name = 'account' and referenced_table_name is not null;
+-----------------+-----------------+-----------------------+
| CONSTRAINT_NAME | COLUMN_NAME     | REFERENCED_TABLE_NAME |
+-----------------+-----------------+-----------------------+
| account_ibfk_1  | customer_id     | customer              |
| account_ibfk_2  | account_type_id | account_type          |
| account_ibfk_4  | manager_id      | relationship_manager  |
+-----------------+-----------------+-----------------------+
3 rows in set (0.002 sec)