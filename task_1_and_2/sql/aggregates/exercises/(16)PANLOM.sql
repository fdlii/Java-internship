SELECT ROW_NUMBER(*) OVER(ORDER BY m.joindate), m.firstname, m.surname
FROM cd.members AS m