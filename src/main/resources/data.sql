-- Each row is added only if it is not there yet, so this file is safe to run at every startup
INSERT INTO employee (name, department, salary)
SELECT 'Priya Patil', 'Engineering', 90000 WHERE NOT EXISTS (SELECT 1 FROM employee WHERE name = 'Priya Patil');

INSERT INTO employee (name, department, salary)
SELECT 'Rahul Deshmukh', 'HR', 60000 WHERE NOT EXISTS (SELECT 1 FROM employee WHERE name = 'Rahul Deshmukh');

INSERT INTO employee (name, department, salary)
SELECT 'Sneha Kulkarni', 'Finance', 75000 WHERE NOT EXISTS (SELECT 1 FROM employee WHERE name = 'Sneha Kulkarni');

-- Passwords are BCrypt hashes of user123 and admin123
INSERT INTO users (username, password, role)
SELECT 'user', '$2a$10$tSX7wshv9MXAxJTIJrjHFe8KWAyhM.NgFlQvIDkj4JHPkuR7PK2eW', 'USER' WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'user');

INSERT INTO users (username, password, role)
SELECT 'admin', '$2a$10$CbDv5vXidPLzYYTLPxpRW.1s2.00gb6rMmZDoeSGF.ZkbWKYwavC6', 'ADMIN' WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');
