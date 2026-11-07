SELECT b.facid, SUM(slots) AS Total_Slots FROM cd.bookings AS b
WHERE b.starttime >= '2012-09-01' AND b.starttime < '2012-10-01'
GROUP BY b.facid
ORDER BY Total_Slots