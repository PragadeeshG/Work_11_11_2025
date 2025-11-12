create table if not exists prop_flow_config(
flow_id bigint not null,
flo_name varchar(255) null,
description varchar(255) null,
version varchar(255) null,
status varchar(255) null,
created_by varchar(255) null,
created_date varchar(255) null,
last_modified_by varchar(255) null,
last_modified_date varchar(255) null,
constraint prop_flow_config_pk primary key(flow_id));