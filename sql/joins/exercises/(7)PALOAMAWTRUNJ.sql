SELECT DISTINCT CONCAT(m1.firstname, ' ', m1.surname) AS member,
(SELECT CONCAT(m2.firstname, ' ', m2.surname)
FROM cd.members AS m2
WHERE m2.memid = m1.recommendedby) AS recommender
FROM cd.members AS m1
ORDER BY member