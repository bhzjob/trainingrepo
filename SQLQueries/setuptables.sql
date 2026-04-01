--department (dept_id PK, dept_name, location)
-- employee   (emp_id PK, name, salary, hire_date, dept_id FK, manager_id FK)
--            project    (project_id PK, project_name, deadline, budget)
--                      employee_project (emp_id FK, project_id FK, role)  -- composite PK

CREATE TABLE IF NOT EXISTS department (
                                          dept_id   INT PRIMARY KEY,
                                          dept_name VARCHAR(100),
                                          location  VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS employee (
                                        emp_id  INT PRIMARY KEY,
                                        name    VARCHAR(100),
                                        salary  DECIMAL(10,2),
                                        hire_date DATE,
                                        dept_id INT,
                                        manager_id INT,
                                        FOREIGN KEY (dept_id) REFERENCES department(dept_id),
                                        FOREIGN KEY (manager_id ) REFERENCES employee(emp_id)
);

CREATE TABLE IF NOT EXISTS project (
    project_id INT PRIMARY KEY ,
    project_name VARCHAR(100),
    deadline DATE,
    budget DECIMAL(10,2)
);

CREATE TABLE IF NOT EXISTS employee_project(
    emp_id INT,
    project_id INT,
    role VARCHAR(20),
    FOREIGN KEY (emp_id) REFERENCES employee(emp_id),
    FOREIGN KEY (project_id) REFERENCES project(project_id)
);

-- Departments (includes Marketing with NO employees — for Exercise 4)
INSERT INTO department VALUES (10, 'Engineering', 'Bengaluru');
INSERT INTO department VALUES (20, 'HR',          'Mumbai');
INSERT INTO department VALUES (30, 'Finance',     'Chennai');
INSERT INTO department VALUES (40, 'Marketing',   'Delhi');

-- Employees
-- Insert manager (emp 5) first — others reference her as manager_id
INSERT INTO employee VALUES (5, 'Priya Sharma', 90000, '2019-01-15', 20,   NULL);
INSERT INTO employee VALUES (1, 'Ravi Kumar',   50000, '2021-06-01', 10,   5);
INSERT INTO employee VALUES (2, 'Arjun Nair',   65000, '2020-03-10', 10,   5);
INSERT INTO employee VALUES (3, 'Sneha Patel',  80000, '2018-11-20', NULL, 5);   -- no dept
INSERT INTO employee VALUES (4, 'Kiran Reddy',  72000, '2022-07-01', 30,   5);
INSERT INTO employee VALUES (6, 'Divya Menon',  55000, '2023-02-14', 10,   5);

-- Projects
INSERT INTO project VALUES (101, 'Payroll System', '2026-06-30', 500000);
INSERT INTO project VALUES (102, 'HR Portal',      '2025-12-31', 300000);
INSERT INTO project VALUES (103, 'Data Warehouse', '2026-09-30', 800000);

-- Employee ↔ Project assignments
INSERT INTO employee_project VALUES (1, 101, 'Backend Developer');
INSERT INTO employee_project VALUES (2, 101, 'Tech Lead');
INSERT INTO employee_project VALUES (2, 103, 'Architect');
INSERT INTO employee_project VALUES (5, 102, 'Project Manager');
INSERT INTO employee_project VALUES (6, 101, 'Junior Developer');
INSERT INTO employee_project VALUES (6, 103, 'Backend Developer');