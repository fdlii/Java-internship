SELECT
    f.name,
    CASE NTILE(3) OVER(
        ORDER BY SUM(
            CASE WHEN b.memid = 0 THEN f.guestcost * b.slots
                 ELSE f.membercost * b.slots END
        ) DESC
    )
        WHEN 1 THEN 'high'
        WHEN 2 THEN 'average'
        WHEN 3 THEN 'low'
    END AS revenue
FROM cd.bookings AS b
JOIN cd.facilities AS f ON b.facid = f.facid
GROUP BY f.name
ORDER BY
    CASE NTILE(3) OVER(
        ORDER BY SUM(
            CASE WHEN b.memid = 0 THEN f.guestcost * b.slots
                 ELSE f.membercost * b.slots END
        ) DESC
    )
        WHEN 1 THEN 1
        WHEN 2 THEN 2
        WHEN 3 THEN 3
    END, f.name