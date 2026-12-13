/* YOUR QUERY GOES HERE
   Example: SELECT * FROM EMPLOYEE; 
*/
SELECT * FROM Customers WHERE (first_name = 'John' OR last_name = 'smith') AND NOT (first_name = 'john' AND last_name = 'smith') ORDER BY customer_id;
