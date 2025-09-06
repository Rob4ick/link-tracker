-- liquibase formatted sql

-- changeset author:links-table
CREATE TABLE links (
           id BIGSERIAL PRIMARY KEY,
           url TEXT NOT NULL UNIQUE,
           last_update TIMESTAMP
);

-- changeset author:user-table
CREATE TABLE users (
           id BIGSERIAL PRIMARY KEY,
           telegram_id BIGINT NOT NULL UNIQUE
);

-- changeset author:subscriptions-table
CREATE TABLE subscriptions (
           id BIGSERIAL PRIMARY KEY,
           user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
           link_id BIGINT NOT NULL REFERENCES links(id) ON DELETE CASCADE,
           tags TEXT[] DEFAULT '{}',
           filters TEXT[] DEFAULT '{}',
           UNIQUE (user_id, link_id)
);
