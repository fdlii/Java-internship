SELECT
    f.name,
    RANK() OVER(
        ORDER BY SUM(
            CASE WHEN b.memid = 0 THEN f.guestcost * b.slots
            ELSE f.membercost * b.slots END
        ) DESC
    ) AS rank
FROM cd.bookings AS b
JOIN cd.facilities AS f ON b.facid = f.facid
GROUP BY f.name
ORDER BY rank
LIMIT 3