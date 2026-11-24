SELECT b.facid, SUM(slots) FROM cd.bookings AS b
GROUP BY b.facid
ORDER BY b.facid