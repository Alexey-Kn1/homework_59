create table users
(
    id bigserial,
    full_name varchar(150) not null,
    delivery_address varchar(500) not null,
    phone_number varchar(20) not null,
    email varchar(50) not null,

    primary key (id)
)
