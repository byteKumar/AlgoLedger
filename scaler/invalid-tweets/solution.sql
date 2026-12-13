/* YOUR QUERY GOES HERE
   Example: SELECT * FROM EMPLOYEE; 
*/
SELECT 
    tweet_id
FROM 
    tweets
WHERE LENGTH(content) > 15
ORDER BY tweet_id;
