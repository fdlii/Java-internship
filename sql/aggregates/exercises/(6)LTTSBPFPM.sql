SELECT b.facid, EXTRACT(MONTH FROM b.starttime) AS month, SUM(slots) AS Total_Slots
FROM cd.bookings AS b
WHERE EXTRACT(MONTH FROM b.starttime) <> 1
GROUP BY b.facid, month
ORDER BY b.facid, month