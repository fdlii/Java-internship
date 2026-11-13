EXPLAIN SELECT * FROM app_user
JOIN user_credentials ON app_user.credentials_id = user_credentials.id
WHERE user_credentials.id = 1;

EXPLAIN SELECT * FROM app_user
JOIN booking ON app_user.id = booking.user_id
WHERE app_user.id = 1;

EXPLAIN SELECT * FROM room
JOIN booking ON room.id = booking.room_id
WHERE room.id = 1;

EXPLAIN SELECT * FROM app_user
JOIN user_subscription ON app_user.id = user_subscription.user_id
WHERE app_user.id = 1;

EXPLAIN SELECT * FROM subscription
JOIN user_subscription ON subscription.id = user_subscription.subscription_id
WHERE subscription.id = 1;