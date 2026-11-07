SELECT name, 'expensive' FROM cd.facilities WHERE monthlymaintenance > 100
UNION
SELECT name, 'cheap' FROM cd.facilities WHERE monthlymaintenance < 100
