SELECT m.firstname, m.surname, ROUND(SUM(b.slots) / 2.0 / 10) * 10 AS hours,
RANK() OVER(ORDER BY ROUND(SUM(b.slots) / 2.0 / 10) * 10 DESC) AS rank
FROM cd.members AS m
JOIN cd.bookings AS b
ON m.memid = b.memid
GROUP BY m.firstname, m.surname
ORDER BY rank, m.surname, m.firstname