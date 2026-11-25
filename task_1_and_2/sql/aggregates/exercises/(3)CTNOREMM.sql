SELECT m.recommendedby, COUNT(m.memid) FROM cd.members AS m
WHERE m.recommendedby IS NOT NULL
GROUP BY m.recommendedby
ORDER BY m.recommendedby