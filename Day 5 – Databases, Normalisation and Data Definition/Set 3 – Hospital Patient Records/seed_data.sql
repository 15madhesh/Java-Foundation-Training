use hospital_db;

insert into patient (patient_name, address) values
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

insert into department (department_name) values
('Cardiology'),
('Neurology'),
('Pediatrics'),
('Orthopedics'),
('Dermatology'),
('ENT'),
('Oncology'),
('Gynecology'),
('General Medicine'),
('Ophthalmology');

insert into doctor (doctor_name, department_id) values
('Dr. Rajesh', 1),
('Dr. Kumar', 2),
('Dr. Meena', 3),
('Dr. Suresh', 4),
('Dr. Priya', 5),
('Dr. Anand', 6),
('Dr. Divya', 7),
('Dr. Ravi', 8),
('Dr. Karthik', 9),
('Dr. Anitha', 10);

insert into visit
(patient_id, doctor_id, visit_date, diagnosis, prescription) values
(1, 1, '2026-12-01', 'Heart Pain', 'ECG'),
(2, 2, '2026-12-05', 'Headache', 'Tablets'),
(3, 3, '2026-12-08', 'Fever', 'Syrup'),
(4, 4, '2026-12-10', 'Back Pain', 'Pain Relief'),
(5, 5, '2026-11-15', 'Skin Allergy', 'Cream'),
(6, 6, '2026-11-20', 'Ear Pain', 'Ear Drops'),
(7, 7, '2026-10-12', 'Fatigue', 'Medicine'),
(8, 8, '2026-10-18', 'Checkup', 'Scan'),
(9, 9, '2026-09-10', 'Cold', 'Tablets'),
(10, 10, '2026-09-20', 'Eye Pain', 'Eye Drops');

insert into billing (visit_id, bill_amount, status) values
(1, 2000, 'PAID'),
(2, 1000, 'OPEN'),
(3, 500, 'PAID'),
(4, 1500, 'OPEN'),
(5, 800, 'PAID'),
(6, 600, 'OPEN'),
(7, 2500, 'PAID'),
(8, 1200, 'OPEN'),
(9, 700, 'PAID'),
(10, 900, 'OPEN');

select * from patient where patient_id = 1;

update patient set address = 'Madurai' where patient_id = 1;

select * from patient where patient_id = 1;

select * from billing where bill_id = 10;

delete from billing where bill_id = 10;

select * from billing where bill_id = 10;

select p.patient_id, p.patient_name,
       v.visit_date, v.diagnosis
from patient p
join visit v on p.patient_id = v.patient_id
where v.visit_date between '2026-12-01' and '2026-12-31';

select d.doctor_id, d.doctor_name,
       dp.department_name
from doctor d
join department dp
on d.department_id = dp.department_id
order by dp.department_name;

select d.doctor_name, dp.department_name
from doctor d
join department dp
on d.department_id = dp.department_id
where dp.department_name = 'Cardiology';

-- Task 5 : 

Features			SQL											NoSQL

Structure			Tables with rows and columns				Documents, key-value, graphs or columns
Schema				Fixed schema								Flexible schema
Consistency			Strong consistency and ACID transactions	Depends on database
Scalability			vertical and horizontal scaling				designed for horizontal scaling
Relationships		Uses primary keys and foreign keys			Often uses embedded documents
Query language		SQL											Database-specific query methods
Typical use			Hospital management, banking, payroll		Real-time analytics, IoT, social media
Examples			MySQL, PostgreSQL, Oracle					MongoDB, Cassandra, Redis