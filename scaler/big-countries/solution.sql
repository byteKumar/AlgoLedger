/* YOUR QUERY GOES HERE
   Example: SELECT * FROM EMPLOYEE; 
*/
SELECT
    name,
    population,
    area
From
    world
WHERE area > 300000 AND population > 20000000
ORDER BY population;
