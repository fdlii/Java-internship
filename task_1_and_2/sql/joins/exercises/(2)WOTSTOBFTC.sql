SELECT starttime AS start, name FROM cd.bookings AS b
JOIN cd.facilities AS f ON b.facid = f.facid
WHERE DATE(starttime) = '2012-09-21' and name LIKE '%Tennis Court%'
ORDER BY starttime