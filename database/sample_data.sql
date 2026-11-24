-- Optional demonstration records for a fresh LEMS database.
-- Run after lems_db_schema.sql. INSERT IGNORE avoids duplicate primary keys.
USE lems_db;

INSERT IGNORE INTO students (student_id, name, email, password) VALUES
('CS001','Ali Ahmed','ali@example.com','12345'),
('CS002','Sara Khan','sara@example.com','12345'),
('CS003','Ahmed Raza','ahmed@example.com','12345'),
('CS004','Ayesha Malik','ayesha@example.com','12345'),
('CS005','Usman Tariq','usman@example.com','12345'),
('CS006','Hira Shah','hira@example.com','12345'),
('CS007','Hamza Ali','hamza@example.com','12345'),
('CS008','Zoya Hassan','zoya@example.com','12345');

INSERT IGNORE INTO equipment
(equipment_id, name, category, total_quantity, available_quantity, equipment_condition, location, description) VALUES
(101,'Desktop Computer','Computer',30,30,'Good','Computer Lab 1','Laboratory desktop computer'),
(102,'Laptop','Computer',10,10,'Good','Computer Lab 1','Portable laboratory laptop'),
(103,'Monitor','Computer',30,30,'Good','Computer Lab 1','Computer display monitor'),
(104,'Keyboard','Computer Accessory',35,35,'Good','Computer Lab 1','USB keyboard'),
(105,'Mouse','Computer Accessory',35,35,'Good','Computer Lab 1','USB mouse'),
(106,'Printer','Peripheral',3,3,'Good','Computer Lab 1','Shared laboratory printer'),
(107,'Projector','Display',2,2,'Good','Computer Lab 1','Classroom projector'),
(108,'Network Router','Networking',5,5,'Good','Networking Lab','Network router for practicals'),
(109,'Network Switch','Networking',6,6,'Good','Networking Lab','Ethernet network switch'),
(110,'Ethernet Cable','Networking',40,40,'Good','Networking Lab','Ethernet patch cable'),
(111,'RJ45 Connector','Networking',100,100,'Good','Networking Lab','RJ45 connector'),
(112,'Crimping Tool','Networking',8,8,'Good','Networking Lab','Cable crimping tool'),
(113,'Arduino Uno','Electronics',10,10,'Good','Electronics Lab','Arduino development board'),
(114,'Raspberry Pi','Electronics',5,5,'Good','Electronics Lab','Single-board computer'),
(115,'Breadboard','Electronics',15,15,'Good','Electronics Lab','Solderless prototyping board'),
(116,'Multimeter','Electronics',8,8,'Good','Electronics Lab','Digital multimeter'),
(117,'UPS','Power',5,5,'Good','Computer Lab 1','Uninterruptible power supply'),
(118,'HDMI Cable','Accessory',12,12,'Good','Computer Lab 1','HDMI connection cable'),
(119,'External Hard Drive','Storage',6,6,'Good','Computer Lab 1','External data storage drive'),
(120,'Graphics Tablet','Peripheral',4,4,'Good','Design Lab','Digital drawing tablet');

INSERT IGNORE INTO borrow_requests (request_id, student_id, equipment_id, priority, status) VALUES
(1,'CS001',101,1,'PENDING'),
(2,'CS002',108,2,'PENDING'),
(3,'CS003',113,1,'APPROVED'),
(4,'CS004',110,3,'REJECTED'),
(5,'CS005',102,2,'PENDING'),
(6,'CS006',115,1,'PENDING'),
(7,'CS007',109,2,'APPROVED'),
(8,'CS008',116,3,'PENDING');

INSERT INTO penalties (student_id, amount, reason, status)
SELECT 'CS001',500.00,'Late return of equipment','PENDING'
WHERE NOT EXISTS (SELECT 1 FROM penalties WHERE student_id='CS001' AND reason='Late return of equipment');
INSERT INTO penalties (student_id, amount, reason, status)
SELECT 'CS003',300.00,'Minor equipment damage','PAID'
WHERE NOT EXISTS (SELECT 1 FROM penalties WHERE student_id='CS003' AND reason='Minor equipment damage');
INSERT INTO penalties (student_id, amount, reason, status)
SELECT 'CS005',200.00,'Missing accessory','PENDING'
WHERE NOT EXISTS (SELECT 1 FROM penalties WHERE student_id='CS005' AND reason='Missing accessory');
INSERT INTO penalties (student_id, amount, reason, status)
SELECT 'CS007',450.00,'Late return of equipment','PAID'
WHERE NOT EXISTS (SELECT 1 FROM penalties WHERE student_id='CS007' AND reason='Late return of equipment');

INSERT INTO request_history (request_id, action, reason, performed_by)
SELECT 3,'APPROVED','Equipment available','Lab Assistant'
WHERE NOT EXISTS (SELECT 1 FROM request_history WHERE request_id=3 AND action='APPROVED');
INSERT INTO request_history (request_id, action, reason, performed_by)
SELECT 4,'REJECTED','Equipment not available','Lab Assistant'
WHERE NOT EXISTS (SELECT 1 FROM request_history WHERE request_id=4 AND action='REJECTED');
INSERT INTO request_history (request_id, action, reason, performed_by)
SELECT 7,'APPROVED','Request accepted','Lab Assistant'
WHERE NOT EXISTS (SELECT 1 FROM request_history WHERE request_id=7 AND action='APPROVED');

INSERT INTO activity_history (activity, performed_by)
SELECT 'Equipment inventory initialized','Admin'
WHERE NOT EXISTS (SELECT 1 FROM activity_history WHERE activity='Equipment inventory initialized');
