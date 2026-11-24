SELECT (SELECT COUNT(*) FROM cd.members), m.firstname, m.surname
FROM cd.members AS m