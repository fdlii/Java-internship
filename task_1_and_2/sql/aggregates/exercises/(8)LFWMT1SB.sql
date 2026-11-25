SELECT f.facid, SUM(b.slots) FROM cd.facilities AS f
JOIN cd.bookings AS b ON b.facid = f.facid
GROUP BY f.facid
HAVING SUM(b.slots) > 1000
ORDER BY f.facid