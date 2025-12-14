create table orders
(
    id bigserial,
    user_id bigint not null,
    sum real,
    currency varchar(10),

    primary key (id)
);

create index idx_orders_by_user_id on orders(user_id);

create table orders_products
(
    order_id bigint not null,
    name varchar(150) not null,
    quantity real not null,
	price real not null,
    discount real not null,
    vat real not null,

    foreign key (order_id) references orders(id)
);

create index ixd_orders_products_by_orders on orders_products(order_id);
