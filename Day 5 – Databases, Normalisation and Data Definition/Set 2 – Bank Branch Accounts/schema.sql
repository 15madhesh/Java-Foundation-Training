
create database bank_db;
use bank_db;

create table customer (
    customer_id int auto_increment primary key,
    customer_name varchar(50) not null,
    address varchar(100) not null
) engine = innodb;

create table branch (
    branch_id int auto_increment primary key,
    branch_name varchar(50) unique not null
) engine = innodb;

create table manager (
    manager_id int auto_increment primary key,
    manager_name varchar(50) not null,
    branch_id int not null,

    foreign key (branch_id)
    references branch(branch_id)
    on delete restrict
    on update cascade
) engine = innodb;

create table account_type (
    account_type_id int auto_increment primary key,
    account_type varchar(30) unique not null,

    check (account_type in ('Savings', 'Current', 'Salary'))
) engine = innodb;

create table account (
    account_id int auto_increment primary key,
    account_number varchar(20) unique not null,
    customer_id int not null,
    account_type_id int not null,
    branch_id int not null,
    manager_id int not null,
    balance decimal(12,2) not null default 0.00,
    check (balance >= 0),
    foreign key (customer_id) references customer(customer_id)
    on delete restrict
    on update cascade,
    foreign key (account_type_id) references account_type(account_type_id)
    on delete restrict
    on update cascade,
	foreign key (branch_id) references branch(branch_id)
    on delete restrict
    on update cascade,
    foreign key (manager_id) references manager(manager_id)
    on delete restrict
    on update cascade
) engine = innodb;

show tables;

desc customer;
desc branch;
desc manager;
desc account_type;
desc account;

Data type						Purpose
INT AUTO_INCREMENT				Automatically generates IDs
VARCHAR(50)						Stores customer and manager names
VARCHAR(100)					Stores customer address
VARCHAR(20)						Stores account numbers
DECIMAL(12,2)					Stores accurate monetary balances
NOT NULL						Prevents missing mandatory values
UNIQUE							Prevents duplicate account numbers and branch names
CHECK							Restricts negative balances and invalid account types