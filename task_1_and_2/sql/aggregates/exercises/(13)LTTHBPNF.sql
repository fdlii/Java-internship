SELECT f.facid, f.name, CAST(SUM(b.slots) / 2.0 AS NUMERIC(10, 2)) AS sum
FROM cd.bookings AS b
JOIN cd.facilities AS f ON b.facid = f.facid
GROUP BY f.facid
ORDER BY f.facid