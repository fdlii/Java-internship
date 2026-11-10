SELECT CONCAT(firstname, ' ', surname) AS member, f.name AS facility,
CASE
  WHEN m.memid = 0 THEN f.guestcost * b.slots
  ELSE f.membercost * b.slots
END AS cost
FROM cd.members AS m
JOIN cd.bookings AS b ON m.memid = b.memid
JOIN cd.facilities AS f ON b.facid = f.facid
WHERE DATE(b.starttime) = '2012-09-14' AND
CASE WHEN m.memid = 0 THEN f.guestcost * b.slots ELSE f.membercost * b.slots END > 30
ORDER BY cost DESC