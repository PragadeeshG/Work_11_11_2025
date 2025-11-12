create table if not exists prop_flow_component_config(
component_id bigint not null,
flow_id bigint null,
component_type varchar(255) null,
label varchar(255) null,
placeholder varchar(255) null,
default_value varchar(255) null,
is_required char null,
order_index bigint null,
config_json varchar(255) null,
constraint prop_flow_component_config_pk primary key(component_id));