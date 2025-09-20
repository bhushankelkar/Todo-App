create table users(
    id serial primary key,
    uuid UUID unique not null default gen_random_uuid(),
    username varchar(50) not null,
    email varchar(100) not null,
    full_name varchar(100) not null,
    password varchar(255) not null,
    created_at timestamp default now(),
    updated_at timestamp
)