ALTER TABLE app_user DROP CONSTRAINT fk_credentials;
ALTER TABLE app_user ADD CONSTRAINT fk_credentials
    FOREIGN KEY (credentials_id)
    REFERENCES user_credentials(id)
    ON UPDATE NO ACTION
    ON DELETE NO ACTION;

ALTER TABLE user_subscription DROP CONSTRAINT fk_user;
ALTER TABLE user_subscription ADD CONSTRAINT fk_user
    FOREIGN KEY (user_id)
    REFERENCES app_user(id)
    ON UPDATE NO ACTION
    ON DELETE NO ACTION;

ALTER TABLE user_subscription DROP CONSTRAINT fk_subscription;
ALTER TABLE user_subscription ADD CONSTRAINT fk_subscription
    FOREIGN KEY (subscription_id)
    REFERENCES subscription(id)
    ON UPDATE NO ACTION
    ON DELETE NO ACTION;

ALTER TABLE booking DROP CONSTRAINT fk_user;
ALTER TABLE booking ADD CONSTRAINT fk_user
    FOREIGN KEY (user_id)
    REFERENCES app_user(id)
    ON UPDATE NO ACTION
    ON DELETE NO ACTION;

ALTER TABLE booking DROP CONSTRAINT fk_room;
ALTER TABLE booking ADD CONSTRAINT fk_room
    FOREIGN KEY (room_id)
    REFERENCES room(id)
    ON UPDATE NO ACTION
    ON DELETE NO ACTION;
