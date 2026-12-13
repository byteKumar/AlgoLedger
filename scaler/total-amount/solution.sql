/* YOUR QUERY GOES HERE
   Example: SELECT * FROM orderdetails; 
*/
SELECT 
    orderNumber,
    productCode,
    ROUND(priceEach * quantityOrdered, 2) AS sub_total
FROM 
    orderdetails
ORDER BY
    orderNumber ASC,
    sub_total DESC;
