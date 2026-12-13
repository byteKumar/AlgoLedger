/* YOUR QUERY GOES HERE
   Example: SELECT * FROM EMPLOYEE; 
*/
SELECT 
    id, 
    movie, 
    description, 
    rating 
FROM 
    Cinema
WHERE 
    MOD(id,2) != 0 
    AND (NOT description = 'boring')
ORDER BY 
    rating DESC,
    id;
