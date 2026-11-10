WITH FacilityRevenue AS (
    SELECT
        f.facid,
        f.name,
        f.initialoutlay,
        f.monthlymaintenance,
        SUM(
            CASE WHEN b.memid = 0 THEN f.guestcost * b.slots
                 ELSE f.membercost * b.slots END
        ) AS total_revenue
    FROM cd.facilities AS f
    JOIN cd.bookings AS b ON f.facid = b.facid
    GROUP BY f.facid, f.name, f.initialoutlay, f.monthlymaintenance
)
SELECT
    name,
    initialoutlay / ((total_revenue / 3.0) - monthlymaintenance) AS months
FROM FacilityRevenue
ORDER BY name