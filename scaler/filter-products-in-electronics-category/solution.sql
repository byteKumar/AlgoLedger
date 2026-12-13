/* YOUR QUERY GOES HERE
   Example: SELECT * FROM EMPLOYEE; 
*/
SELECT * from Products WHERE ((category = 'Electronics' AND price > 500) OR (category = 'Apparel' AND price < 50) ) ORDER BY product_id;
