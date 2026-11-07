SELECT DISTINCT CONCAT(firstname, ' ', surname), f.name FROM cd.members AS m
JOIN cd.bookings AS b ON m.memid = b.memid
JOIN cd.facilities AS f ON b.facid = f.facid
WHERE f.name LIKE '%Tennis Court%'