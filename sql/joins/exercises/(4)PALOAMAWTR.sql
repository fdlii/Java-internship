SELECT m1.firstname AS memfname, m1.surname AS memsname, m2.firstname AS recfname, m2.surname AS recsname
FROM cd.members AS m1
LEFT JOIN cd.members AS m2 ON m2.memid = m1.recommendedby
ORDER BY m1.surname, m1.firstname, m2.surname, m2.firstname