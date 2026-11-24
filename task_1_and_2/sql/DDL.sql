CREATE TABLE IF NOT EXISTS cd.members (
    memid SERIAL PRIMARY KEY,
    surname VARCHAR(200) NOT NULL,
    firstname VARCHAR(200) NOT NULL,
    address VARCHAR(300),
    zipcode INTEGER,
    telephone VARCHAR(20),
    recommendedby INTEGER,
    joindate TIMESTAMP,

    CONSTRAINT fk_recommendedby
        FOREIGN KEY (recommendedby)
        REFERENCES cd.members(memid)
)

CREATE TABLE IF NOT EXISTS cd.facilities (
    facid SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    membercost NUMERIC NOT NULL,
    guestcost NUMERIC NOT NULL,
    initialoutlay NUMERIC NOT NULL,
    monthlymaintenance NUMERIC NOT NULL,
)

CREATE TABLE IF NOT EXISTS cd.bookings (
    facid INTEGER NOT NULL,
    memid INTEGER NOT NULL,
    starttime TIMESTAMP NOT NULL,
    slots INTEGER NOT NULL,

    CONSTRAINT fk_facid
        FOREIGN KEY (facid)
        REFERENCES cd.facilities(facid),

    CONSTRAINT fk_memid
            FOREIGN KEY (memid)
            REFERENCES cd.members(memid)
)