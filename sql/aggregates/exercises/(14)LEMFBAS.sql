SELECT m.surname, m.firstname, m.memid, MIN(b.starttime)
FROM cd.members AS m
JOIN cd.bookings AS b
ON m.memid = b.memid
WHERE EXTRACT(MONTH FROM b.starttime) = 9
GROUP BY m.memid