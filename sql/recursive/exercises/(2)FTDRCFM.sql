WITH RECURSIVE down_chain AS (
    SELECT memid, firstname, surname
    FROM cd.members
    WHERE recommendedby = 1
    UNION ALL
    SELECT m.memid, m.firstname, m.surname
    FROM cd.members AS m
    JOIN down_chain AS dc ON m.recommendedby = dc.memid
)
SELECT memid, firstname, surname
FROM down_chain
ORDER BY memid;