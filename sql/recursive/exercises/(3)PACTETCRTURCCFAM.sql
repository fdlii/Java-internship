WITH RECURSIVE recommenders (member, recommender) AS (
    SELECT memid, recommendedby
    FROM cd.members
    WHERE recommendedby IS NOT NULL
    UNION ALL
    SELECT r.member, m.recommendedby
    FROM cd.members AS m
    JOIN recommenders AS r ON m.memid = r.recommender
    WHERE m.recommendedby IS NOT NULL
)
SELECT
    r.member,
    r.recommender,
    m.firstname,
    m.surname
FROM recommenders AS r
JOIN cd.members AS m ON r.recommender = m.memid
WHERE r.member IN (12, 22)
ORDER BY r.member, r.recommender DESC;