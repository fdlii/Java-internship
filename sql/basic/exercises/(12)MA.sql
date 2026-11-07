SELECT firstname, surname, joindate FROM cd.members
WHERE memid = (SELECT MAX(memid) FROM cd.members)
