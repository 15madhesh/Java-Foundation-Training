create database hospital_db;
use hospital_db;

create table patient (
    patient_id int auto_increment primary key,
    patient_name varchar(50) not null,
    address varchar(100) not null
) engine = innodb;

create table department (
    department_id int auto_increment primary key,
    department_name varchar(50) unique not null
) engine = innodb;

create table doctor (
    doctor_id int auto_increment primary key,
    doctor_name varchar(50) not null,
    department_id int not null,
    foreign key (department_id) references department(department_id)
) engine = innodb;

create table visit (
    visit_id int auto_increment primary key,
    patient_id int not null,
    doctor_id int not null,
    visit_date date not null,
    diagnosis varchar(100),
    prescription varchar(100),
    check (visit_date >= '2000-01-01'),
    foreign key (patient_id) references patient(patient_id),
    foreign key (doctor_id) references doctor(doctor_id)
) engine = innodb;

create table billing (
    bill_id int auto_increment primary key,
    visit_id int unique not null,
    bill_amount decimal(10,2) not null default 0.00,
    status varchar(20) not null default 'OPEN',
    check (bill_amount >= 0),
    check (status in ('OPEN', 'PAID', 'CANCELLED')),
    foreign key (visit_id) references visit(visit_id)
) engine = innodb;

show tables;

desc patient;
desc department;
desc doctor;
desc visit;
desc billing;

-- Task 3 :

-- ques 1: create user defined database

create database hospital_test;
show databases;
-- ques 2: create test table

use hospital_test;

create table test_patient (
    patient_id int auto_increment primary key,
    patient_name varchar(50)
);

insert into test_patient (patient_name) values
('Arun'), ('Bala'), ('Kumar');
select * from test_patient;

rename table test_patient to patient_test;

show tables;

select * from patient_test;

drop database hospital_test;

show databases;

create database hospital_test;

use hospital_test;

show databases;

CREATE DATABASE			Creates a new database
RENAME TABLE			Changes the table name
DROP DATABASE			Deletes the database and its tables
Recreate database		Creates an empty database again
