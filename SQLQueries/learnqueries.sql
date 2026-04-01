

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


-- List all employees with
-- their department name and location. Include employees who haven't been assigned to a department yet.

SELECT e.name, d.dept_name, d.location from employee e
    LEFT JOIN department d ON e.dept_id= d.dept_id;
--     WHERE d.dept_id IS NULL

--     For each department, show the department name, number of employees,
--     average salary, and the highest salary. Only show departments that have at least 2 employees.


SELECT d.dept_name , COUNT(e.emp_id) as number_of_emps,
       ROUND(AVG(e.salary)) as avg_salary,
       MAX(e.salary) as highest_salary
FROM department d JOIN employee e ON d.dept_id = e.dept_id
GROUP BY d.dept_name HAVING COUNT(e.emp_id) >=2;


-- List every employee's name, their department, and every
-- project they're working on along with their role. Only show Engineering department employees.


SELECT e.name , d.dept_name, project_name , ep.role from employee e
    JOIN department d on e.dept_id = d.dept_id
    JOIN employee_project ep ON e.emp_id = ep.emp_id
    JOIN project p ON ep.project_id = p.project_id
    WHERE d.dept_name = 'Engineering'
    ORDER BY e.name, p.project_name;


--     Find all departments that currently have NO employees assigned to them.

SELECT d.dept_name from department d
LEFT JOIN employee e ON d.dept_id = e.dept_id
WHERE e.dept_id IS NULL;

-- Show each employee's name, their salary, and their manager's name.
-- Employees with no manager should still appear (show NULL for manager).

UPDATE EMPLOYEE SET manager_id = 3 where emp_id = 1;

SELECT e.name , e.salary , m.name from employee e
LEFT JOIN employee m ON e.manager_id=m.emp_id;

-- The following query is running slowly on a 2-million-row employee table.
-- Identify ALL the problems and rewrite it.

SELECT *
FROM employee
WHERE UPPER(name) = 'RAVI KUMAR'
   OR salary * 12 > 1200000;


CREATE INDEX emp_name_idx ON employee(name);

SELECT * -- required info
FROM employee
WHERE name = 'RAVI KUMAR'
    OR salary > 100000;


--Query Optimization

-- Your application runs these 3 queries thousands of times per minute. Design the minimum set of indexes needed.

-- Query A:
SELECT name, salary FROM employee WHERE dept_id = 10 AND salary > 50000;


-- Query B:
SELECT * FROM employee WHERE name = 'Ravi Kumar';

-- Query C:
SELECT e.name, p.project_name
FROM employee e
         INNER JOIN employee_project ep ON e.emp_id = ep.emp_id
         INNER JOIN project p ON ep.project_id = p.project_id
WHERE p.deadline < CURRENT_DATE;


--Solution
CREATE INDEX emp_dept_sal ON employee(dept_id, salary);

CREATE INDEX emp_name_idx ON employee(name);

CREATE INDEX emp_pj_eid ON employee_project(emp_id);
CREATE INDEX emp_pj_pid ON employee_project(project_id);
CREATE INDEX proj_dl_idx ON project(deadline);


--Quick fix questions
-- This query has 4 problems. Find them all and rewrite it.
SELECT *
FROM employee e, department d
WHERE e.dept_id = d.dept_id
  AND UPPER(e.name) LIKE '%KUMAR%'
  AND e.salary * 12 > 600000;

--Ans

SELECT e.name,e.salary
FROM employee e JOIN department d ON e.dept_id=d.dept_id
    WHERE e.name LIKE 'KUMAR%'
    AND e.salary > 50000;


--Minimum index question

-- Query A: find employees hired after a date in a specific dept
SELECT name, salary
FROM employee
WHERE dept_id = 10 AND hire_date > '2021-01-01';

CREATE INDEX idx_dept_hiredt ON employee(dept_id,hire_date);

-- Query B: find all projects over budget (budget > 400000), ordered by deadline
SELECT project_name, deadline
FROM project
WHERE budget > 400000
ORDER BY deadline ASC;

CREATE INDEX idx_proj_bug_deadline ON project(budget,deadline);

-- Query C: find how many employees each manager manages
SELECT manager_id, COUNT(*) AS direct_reports
FROM employee
WHERE manager_id IS NOT NULL
GROUP BY manager_id;

CREATE INDEX idx_emp ON employee(manager_id);


--FIX N+1 Query problem

-- Step 1 (runs once):
SELECT project_id, project_name FROM project;

-- Step 2 (runs once per project — N times):
SELECT COUNT(*) FROM employee_project WHERE project_id = ?;


SELECT p.project_id, p.project_name, COUNT(ep.emp_id) FROM project p
    JOIN employee_project ep ON
    p.project_id = ep.project_id
    GROUP BY p.project_id, p.project_name;



---FULL WORKFLOW
EXPLAIN PLAN FOR
SELECT e.name, d.dept_name, COUNT(ep.project_id) AS projects
FROM employee e
         INNER JOIN department d         ON e.dept_id     = d.dept_id
         INNER JOIN employee_project ep  ON e.emp_id      = ep.emp_id
WHERE d.location = 'Bengaluru'
GROUP BY e.name, d.dept_name
HAVING COUNT(ep.project_id) > 0
ORDER BY projects DESC;

-- Filter on location needs an index:
CREATE INDEX idx_dept_location ON department(location);

-- Join columns in employee_project:
CREATE INDEX idx_ep_emp ON employee_project(emp_id);
CREATE INDEX idx_ep_project ON employee_project(project_id);
