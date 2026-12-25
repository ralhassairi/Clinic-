DROP DATABASE IF EXISTS smart_clinic;
CREATE DATABASE smart_clinic CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE smart_clinic;
SET NAMES utf8mb4;

CREATE TABLE clinic_doctors (
    doctor_id       INT AUTO_INCREMENT PRIMARY KEY,
    full_name       VARCHAR(100) NOT NULL,
    phone           VARCHAR(20)  NULL UNIQUE,
    specialization  VARCHAR(60)  NOT NULL,
    room_number     VARCHAR(10)  NOT NULL,
    work_start      TIME NOT NULL,
    work_end        TIME NOT NULL,
    status          ENUM('AVAILABLE','UNAVAILABLE') NOT NULL DEFAULT 'AVAILABLE',
    CONSTRAINT chk_doctor_hours CHECK (work_end > work_start)
) ENGINE=InnoDB AUTO_INCREMENT = 101;

CREATE TABLE clinic_patients (
    patient_id   INT AUTO_INCREMENT PRIMARY KEY,
    file_number  VARCHAR(20)  NOT NULL UNIQUE,
    full_name    VARCHAR(100) NOT NULL,
    phone        VARCHAR(20)  NULL,
    birth_date   DATE         NULL,
    gender       ENUM('M','F') NULL,
    created_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_patient_name CHECK (CHAR_LENGTH(TRIM(full_name)) > 0)
) ENGINE=InnoDB;

CREATE TABLE appointment_slots (
    slot_id     INT AUTO_INCREMENT PRIMARY KEY,
    doctor_id   INT      NOT NULL,
    patient_id  INT      NULL,
    slot_start  DATETIME NOT NULL,
    slot_end    DATETIME NOT NULL,
    status      ENUM('FREE','SCHEDULED','CONFIRMED','CHECKED_IN','COMPLETED','CANCELLED')
                NOT NULL DEFAULT 'FREE',

    active_start DATETIME GENERATED ALWAYS AS (
        CASE WHEN status <> 'CANCELLED' THEN slot_start END
    ) STORED,
    CONSTRAINT fk_slot_doctor  FOREIGN KEY (doctor_id)  REFERENCES clinic_doctors(doctor_id),
    CONSTRAINT fk_slot_patient FOREIGN KEY (patient_id) REFERENCES clinic_patients(patient_id),
    CONSTRAINT uq_doctor_time  UNIQUE (doctor_id, active_start),
    CONSTRAINT uq_patient_time UNIQUE (patient_id, active_start),
    CONSTRAINT chk_slot_time   CHECK (slot_end > slot_start),
    CONSTRAINT chk_slot_state  CHECK (
           (status = 'FREE' AND patient_id IS NULL)
        OR (status IN ('SCHEDULED','CONFIRMED','CHECKED_IN','COMPLETED') AND patient_id IS NOT NULL)
        OR  status = 'CANCELLED')
) ENGINE=InnoDB;

CREATE TABLE triage_queue (
    ticket_id       INT AUTO_INCREMENT PRIMARY KEY,
    patient_id      INT NOT NULL,
    doctor_id       INT NULL,
    slot_id         INT NULL,
    priority_level  ENUM('URGENT','STANDARD') NOT NULL DEFAULT 'STANDARD',
    status          ENUM('WAITING','NEXT_UP','CALLED','IN_PROGRESS','DONE','CANCELLED')
                    NOT NULL DEFAULT 'WAITING',
    arrival_time    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    called_time     DATETIME NULL,
    finished_time   DATETIME NULL,

    active_patient  INT GENERATED ALWAYS AS (
        CASE WHEN status IN ('WAITING','NEXT_UP','CALLED','IN_PROGRESS') THEN patient_id END
    ) VIRTUAL,
    CONSTRAINT fk_queue_patient FOREIGN KEY (patient_id) REFERENCES clinic_patients(patient_id),
    CONSTRAINT fk_queue_doctor  FOREIGN KEY (doctor_id)  REFERENCES clinic_doctors(doctor_id),
    CONSTRAINT fk_queue_slot    FOREIGN KEY (slot_id)    REFERENCES appointment_slots(slot_id),
    CONSTRAINT uq_active_ticket UNIQUE (active_patient),
    CONSTRAINT chk_queue_doctor CHECK (status IN ('WAITING','NEXT_UP','CANCELLED') OR doctor_id IS NOT NULL),
    INDEX idx_queue_order (status, priority_level, arrival_time)
) ENGINE=InnoDB AUTO_INCREMENT = 101;

INSERT INTO clinic_doctors (doctor_id, full_name, specialization, room_number, work_start, work_end, status) VALUES
(101, 'Dr. Mohamed Rajab', 'Family Medicine',   '102', '09:00', '16:00', 'AVAILABLE'),
(102, 'Dr. Razan Omar',    'Internal Medicine', '104', '08:30', '14:30', 'AVAILABLE'),
(103, 'Dr. Ali Al-Mahjoub','Pediatrics',        '108', '09:00', '17:00', 'AVAILABLE'),
(104, 'Dr. Dania Al-Taher','Dermatology',       '112', '10:00', '16:00', 'UNAVAILABLE');

INSERT INTO clinic_patients (patient_id, file_number, full_name) VALUES
(1,  'P-0001', 'Adam Ouhida'),
(2,  'P-0002', 'Mohamed Ali'),
(3,  'P-0003', 'Younis Faraj'),
(4,  'P-0004', 'Sofia Martin'),
(5,  'P-0005', 'Ahmed AL-Azoumi'),
(6,  'P-0006', 'Khadija Diaf'),
(7,  'P-0007', 'Leila Ahmed'),
(8,  'P-0008', 'Mousab Salama'),
(9,  'P-0009', 'Mai Basheer'),
(10, 'P-0010', 'Mohammed Adel'),
(11, 'P-0011', 'Alaa Ben Zaid');

INSERT INTO appointment_slots (doctor_id, patient_id, slot_start, slot_end, status) VALUES
(101, 1, '2026-05-18 09:30:00', '2026-05-18 09:45:00', 'CONFIRMED'),
(103, 2, '2026-05-18 09:45:00', '2026-05-18 10:00:00', 'CHECKED_IN'),
(101, 3, '2026-05-18 10:00:00', '2026-05-18 10:15:00', 'CONFIRMED'),
(101, 4, '2026-05-18 10:15:00', '2026-05-18 10:30:00', 'CONFIRMED'),
(101, 5, '2026-05-18 10:30:00', '2026-05-18 10:45:00', 'SCHEDULED'),
(102, 6, '2026-05-18 10:45:00', '2026-05-18 11:00:00', 'SCHEDULED'),
(102, NULL, '2026-05-18 11:00:00', '2026-05-18 11:15:00', 'FREE');

INSERT INTO triage_queue (ticket_id, patient_id, priority_level, status, arrival_time) VALUES
(104, 9,  'STANDARD', 'WAITING', '2026-05-18 08:50:00'),
(105, 10, 'STANDARD', 'WAITING', '2026-05-18 08:55:00'),
(106, 7,  'URGENT',   'NEXT_UP', '2026-05-18 09:00:00'),
(107, 11, 'STANDARD', 'WAITING', '2026-05-18 09:05:00'),
(108, 8,  'URGENT',   'WAITING', '2026-05-18 09:10:00');

CREATE VIEW v_upcoming_appointments AS
SELECT p.full_name AS patient_name, d.full_name AS doctor,
       DATE_FORMAT(s.slot_start, '%b %e, %Y') AS appt_date,
       DATE_FORMAT(s.slot_start, '%l:%i %p')  AS appt_time,
       s.status, s.slot_start
FROM appointment_slots s
JOIN clinic_doctors  d ON d.doctor_id  = s.doctor_id
JOIN clinic_patients p ON p.patient_id = s.patient_id
WHERE s.status IN ('SCHEDULED','CONFIRMED','CHECKED_IN')
ORDER BY s.slot_start;

CREATE VIEW v_waiting_queue AS
SELECT CONCAT('Q-', t.ticket_id) AS ticket_number, p.full_name AS patient_name,
       t.priority_level, t.status AS waiting_status
FROM triage_queue t
JOIN clinic_patients p ON p.patient_id = t.patient_id
WHERE t.status IN ('WAITING','NEXT_UP')
ORDER BY t.priority_level, t.arrival_time, t.ticket_id;

CREATE VIEW v_doctors_list AS
SELECT CONCAT('D-', doctor_id) AS doctor_id, full_name AS doctor_name, specialization,
       room_number,
       CONCAT(DATE_FORMAT(work_start,'%l:%i %p'), ' – ', DATE_FORMAT(work_end,'%l:%i %p')) AS working_hours,
       status AS availability_status
FROM clinic_doctors;
