-- Doctors
INSERT INTO doctor (name, specialization, email, active) 
VALUES ('Dr. Ananya Sharma', 'Cardiologist', 'ananya.sharma@example.com', true);

INSERT INTO doctor (name, specialization, email, active) 
VALUES ('Dr. Rohan Verma', 'Dermatologist', 'rohan.verma@example.com', true);

INSERT INTO doctor (name, specialization, email, active) 
VALUES ('Dr. Meera Gupta', 'Pediatrician', 'meera.gupta@example.com', true);

-- Patients
INSERT INTO patients (name, phone, email, date_of_birth) 
VALUES ('Amit Kumar', '9876543210', 'amit.kumar@example.com', '1992-05-14');

INSERT INTO patients (name, phone, email, date_of_birth) 
VALUES ('Priya Singh', '9123456780', 'priya.singh@example.com', '1996-11-22');

-- Appointments
INSERT INTO appointments (doctor_id, patient_id, date, time, status)
VALUES (1, 1, '2025-09-01', '10:30:00', 'BOOKED');

INSERT INTO appointments (doctor_id, patient_id, date, time, status)
VALUES (2, 2, '2025-09-02', '11:15:00', 'BOOKED');
