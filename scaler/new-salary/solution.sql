/* YOUR QUERY GOES HERE
   Example: SELECT * FROM employees; 
*/
-- ALTER TABLE employees ADD New_salary INT;
-- UPDATE employees New_salary = ROUND((salary * 20)/100);

select 
    emp_id, 
    name, 
    salary, 
    ROUND(salary+(salary * 20)/100) AS New_salary
from 
    employees 
ORDER BY 
    emp_id ASC;
