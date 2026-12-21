
create table owner (
    id serial,
    tax_code text not null,
    first_name text not null,
    last_name text not null,

    constraint pk_owner primary key (id),
    constraint uq_owner_tax_code unique (tax_code)
);

create table vehicle (
    id serial,
    license_plate text not null,
    brand text not null,
    model text not null,
    owner int not null,

    constraint pk_vehicle primary key (id),
    constraint uq_vehicle_license_plate unique (license_plate),
    constraint fk_vehicle_owner foreign key (owner) references owner(id)
);

create table service (
    id serial,
    vehicle int not null,
    status text not null,
    arrival_at timestamptz default current_timestamp,
    started_at timestamptz,
    finished_at timestamptz,
    delivered_at timestamptz,

    constraint pk_service primary key (id),
    constraint fk_service_vehicle foreign key (vehicle) references vehicle(id)
);