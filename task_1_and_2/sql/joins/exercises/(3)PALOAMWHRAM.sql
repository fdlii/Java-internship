SELECT DISTINCT m2.firstname, m2.surname FROM cd.members AS m1
JOIN cd.members AS m2 ON m2.memid = m1.recommendedby
ORDER BY surname, firstname