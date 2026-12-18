# Write your MySQL query statement below
SELECT W.id FROM Weather W
JOIN Weather D 
ON DATEDIFF(W.recordDate,D.recordDate) = 1 
AND W.temperature > D.temperature;