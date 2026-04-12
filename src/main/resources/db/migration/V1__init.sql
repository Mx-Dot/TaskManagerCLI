create table if not exists task
(
    id        bigserial primary key,
    name      varchar(255) not null,
    completed boolean not null default false,
    user_id   bigint  not null references app_user (id)
        on delete cascade
);

create table if not exists app_user
(
    id       bigserial primary key,
    username varchar(255) not null unique,
    password varchar(255) not null,
    role     varchar(50)  not null
);
create table if not exists refresh_token
(
    id
                bigserial
        primary
            key,
    token
                varchar(512)             not null unique,
    expiry_date timestamp with time zone not null,
    revoked     boolean                  not null default false,
    user_id     bigint                   not null references app_user (id)
        on delete cascade
);