SELECT f.facid, SUM(b.slots) AS sum
FROM cd.bookings AS b
JOIN cd.facilities AS f ON b.facid = f.facid
GROUP BY f.facid
ORDER BY sum DESC
LIMIT 1