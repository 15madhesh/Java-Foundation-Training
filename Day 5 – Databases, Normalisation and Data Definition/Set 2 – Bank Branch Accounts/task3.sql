use bank_db;

create table test_accounts (
    id int auto_increment primary key,
    account_name varchar(50)
) engine = innodb;

insert into test_accounts (account_name) values
('Arun'), ('Bala'), ('Kumar');

select * from test_accounts;
+----+--------------+
| id | account_name |
+----+--------------+
|  1 | Arun         |
|  2 | Bala         |
|  3 | Kumar        |
+----+--------------+
3 rows in set (0.001 sec)
delete from test_accounts;

insert into test_accounts (account_name) values ('Priya');
select * from test_accounts;
+----+--------------+
| id | account_name |
+----+--------------+
|  4 | Priya        |
+----+--------------+
1 row in set (0.000 sec)

truncate table test_accounts;

insert into test_accounts (account_name) values ('Ravi');

select * from test_accounts;
+----+--------------+
| id | account_name |
+----+--------------+
|  1 | Ravi         |
+----+--------------+
1 row in set (0.000 sec)

drop table test_accounts;

show tables;

Operations	Removes records		Removes table 	structure	Resets AUTO_INCREMENT	Rollback
DELETE		Yes					No				No			Yes 					inside an active transaction
TRUNCATE	Yes					No				Yes			No 						causes implicit commit
DROP		Yes					Yes				Yes			No						causes implicit commit