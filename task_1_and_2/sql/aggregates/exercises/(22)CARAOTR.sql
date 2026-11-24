WITH Calendar AS (
    SELECT generate_series('2012-07-01'::timestamp, '2012-08-31'::timestamp, '1 day'::interval)::date AS date
),
DailyRevenue AS (
    SELECT
        b.starttime::date AS date,
        SUM(
            CASE WHEN b.memid = 0 THEN f.guestcost * b.slots
                 ELSE f.membercost * b.slots END
        ) AS daily_rev
    FROM cd.bookings AS b
    JOIN cd.facilities AS f ON b.facid = f.facid
    GROUP BY b.starttime::date
),
RollingAverage AS (
    SELECT
        c.date,
        AVG(COALESCE(dr.daily_rev, 0)) OVER (
            ORDER BY c.date
            ROWS BETWEEN 14 PRECEDING AND CURRENT ROW
        ) AS revenue
    FROM Calendar AS c
    LEFT JOIN DailyRevenue AS dr ON c.date = dr.date
)
SELECT date, revenue
FROM RollingAverage
WHERE date >= '2012-08-01'::date
ORDER BY date