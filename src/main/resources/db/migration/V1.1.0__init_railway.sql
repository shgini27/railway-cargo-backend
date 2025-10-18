create sequence hibernate_sequence start 3 increment 1;
create table users
(
    id                 int8         not null,
    user_id            varchar(255) not null,
    active             boolean      not null,
    email              varchar(120) not null,
    encrypted_password varchar(255) not null,
    first_name         varchar(50)  not null,
    last_name          varchar(50)  not null,
    activation_code    varchar(255),
    created_at         timestamp,
    deleted_at         timestamp,
    updated_at         timestamp,
    primary key (id)
);
create table user_role
(
    user_id int8 not null,
    roles   varchar(255)
);
create table cargo_handbook (
    id int8 not null,
    code varchar(255) not null,
    latin_name varchar(255) not null,
    russian_name varchar(255) not null,
    primary key (id)
);
create table carriage_type (
    id int8 not null,
    d_name varchar(255),
    dl varchar(255) not null,
    gr float4 not null,
    name varchar(255),
    osn varchar(255) not null,
    rod_vag varchar(255) not null,
    sort int4 not null,
    tr1 float4 not null,
    type varchar(255) not null,
    uch_rod int4 not null,
    zone1 int4 not null,
    zone2a int4 not null,
    zone2b int4 not null,
    zone3a int4 not null,
    zone3b int4 not null,
    zone4a int4 not null,
    zone4b int4 not null,
    zone5a int4 not null,
    zone5b int4 not null,
    zone6a int4 not null,
    zone6b int4 not null,
    zone7a int4 not null,
    zone7b int4 not null,
    start_carriage int4 not null,
    end_carriage int4 not null,
    primary key (id)
);
create table route_handbook (
    id int8 not null,
    code varchar(255) not null,
    key_name varchar(255),
    name varchar(255) not null,
    sob varchar(255) not null,
    primary key (id)
);
create table station_handbook (
    id int8 not null,
    administration varchar(255) not null,
    code varchar(255) not null,
    country varchar(255) not null,
    name varchar(255) not null,
    passport varchar(255),
    route varchar(255) not null,
    russian_name varchar(255) not null,
    primary key (id)
);
create table carriage_rent
(
    id                 int8         not null,
    carriage_no        varchar(255) not null,
    renter_name        varchar(255) not null,
    renter_code        varchar(255) not null,
    rent_date          varchar(255),
    return_date        varchar(255),
    from_date          timestamp,
    to_date            timestamp,
    primary key (id)
);

alter table if exists users
    drop constraint if exists UK_users_email;
alter table if exists users
    add constraint UK_users_email unique (email);
alter table if exists users
    drop constraint if exists UK_users_encrypted_password;
alter table if exists users
    add constraint UK_users_encrypted_password unique (encrypted_password);
alter table if exists users
    drop constraint if exists UK_users_user_id;
alter table if exists users
    add constraint UK_users_user_id unique (user_id);
alter table if exists user_role
    add constraint FK_user_role_users foreign key (user_id) references users;
alter table if exists cargo_handbook
    drop constraint if exists UK_cargo_handbook_code;
alter table if exists cargo_handbook
    add constraint UK_cargo_handbook_code unique (code);
alter table if exists route_handbook
    drop constraint if exists UK_route_handbook_code;
alter table if exists route_handbook
    add constraint UK_route_handbook_code unique (code);
alter table if exists station_handbook
    drop constraint if exists UK_station_handbook_code;
alter table if exists station_handbook
    add constraint UK_station_handbook_code unique (code);