create database tradepulse_db;
use tradepulse_db;

create table trader (
    traderid int primary key auto_increment,
    firstname varchar(50),
    lastname varchar(50),
    accountbalance decimal(15,2)
);

create table instrument (
    instrumentid int primary key auto_increment,
    symbol varchar(10) unique,
    companyname varchar(100),
    tradingstatus varchar(20) default 'open'
);

create table orders (
    orderid bigint primary key auto_increment,
    traderid int,
    instrumentid int,
    side varchar(4),
    ordertype varchar(10),
    price decimal(12,4),
    quantity int,
    remainingquantity int,
    submittedat datetime(6),
    status varchar(20) default 'open',
    foreign key (traderid) references trader(traderid),
    foreign key (instrumentid) references instrument(instrumentid),
    index idx_order_book (instrumentid, side, price)
);

create table trade (
    tradeid bigint primary key auto_increment,
    buyorderid bigint,
    sellorderid bigint,
    instrumentid int,
    price decimal(12,4),
    quantity int,
    executedat datetime(6),
    foreign key (buyorderid) references orders(orderid),
    foreign key (sellorderid) references orders(orderid),
    foreign key (instrumentid) references instrument(instrumentid)
);

create table pricelevel (
    levelid int primary key auto_increment,
    instrumentid int,
    side varchar(4),
    price decimal(12,4),
    totalquantity int,
    foreign key (instrumentid) references instrument(instrumentid)
);

show tables;