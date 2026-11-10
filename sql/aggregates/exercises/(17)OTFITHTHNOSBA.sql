SELECT f.facid, SUM(b.slots) as total
FROM cd.bookings AS b
JOIN cd.facilities AS f ON b.facid = f.facid
GROUP BY f.facid
ORDER BY total DESC
LIMIT 1