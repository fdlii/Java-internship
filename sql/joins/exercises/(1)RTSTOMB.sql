SELECT starttime FROM cd.bookings AS b
JOIN cd.members AS m ON b.memid = m.memid
WHERE firstname = 'David' AND surname = 'Farrell'