create table if not exists refresh_token
(
    id
    bigserial
    primary
    key,
    token
    varchar
(
    512
) not null unique,
    expiry_date timestamp with time zone not null,
                              revoked boolean not null default false,
                              user_id bigint not null references app_user(id)
                          on delete cascade
    );