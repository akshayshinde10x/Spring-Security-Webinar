-- Each row is added only if it is not there yet, so this file is safe to run at every startup
INSERT INTO employee (name, department, salary)
SELECT 'Priya Patil', 'Engineering', 90000 WHERE NOT EXISTS (SELECT 1 FROM employee WHERE name = 'Priya Patil');

INSERT INTO employee (name, department, salary)
SELECT 'Rahul Deshmukh', 'HR', 60000 WHERE NOT EXISTS (SELECT 1 FROM employee WHERE name = 'Rahul Deshmukh');

INSERT INTO employee (name, department, salary)
SELECT 'Sneha Kulkarni', 'Finance', 75000 WHERE NOT EXISTS (SELECT 1 FROM employee WHERE name = 'Sneha Kulkarni');
