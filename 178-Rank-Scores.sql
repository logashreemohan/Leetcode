# Write your MySQL query statement below
SELECT
  Score,
  DENSE_RANK() over (Order by score DESC) As `rank`
  from scores
  order by score DESC;


































