# Write your MySQL query statement below
SELECT tweet_id FROM Tweets
WHERE content <> '!'
AND content <> ' '
AND length(content) > 15;