WITH RECURSIVE temp AS (
  SELECT memid, recommendedby, firstname, surname
  FROM cd.members
  WHERE memid = 20
  UNION
  SELECT m.memid, m.recommendedby, m.firstname, m.surname
  FROM cd.members AS m
  JOIN temp ON m.memid = temp.recommendedby
)
SELECT memid, firstname, surname
FROM temp;