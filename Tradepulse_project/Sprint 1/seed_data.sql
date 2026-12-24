use tradepulse_db;

insert into trader (traderid, firstname, lastname, accountbalance) values
(1, 'arun', 'kumar', 50000.00),
(2, 'bala', 'raj', 75000.00),
(3, 'charan', 'kumar', 60000.00),
(4, 'deepak', 'raj', 90000.00),
(5, 'eshwar', 'kumar', 45000.00),
(6, 'fahad', 'ali', 80000.00),
(7, 'ganesh', 'murugan', 55000.00),
(8, 'hari', 'prasad', 70000.00),
(9, 'karthik', 'raja', 65000.00),
(10, 'lokesh', 'kumar', 85000.00);

insert into instrument (instrumentid, symbol, companyname, tradingstatus) values
(1, 'tcs', 'tata consultancy services', 'open'),
(2, 'infosys', 'infosys limited', 'open'),
(3, 'reliance', 'reliance industries', 'open'),
(4, 'hdfcbank', 'hdfc bank', 'open'),
(5, 'icicibank', 'icici bank', 'open'),
(6, 'wipro', 'wipro limited', 'open'),
(7, 'itc', 'itc limited', 'open'),
(8, 'sbin', 'state bank of india', 'open'),
(9, 'tata steel', 'tata steel limited', 'open'),
(10, 'adani', 'adani enterprises', 'open');

insert into orders (orderid, traderid, instrumentid, side, ordertype, price,
quantity, remainingquantity, submittedat, status) values
(1, 1, 1, 'buy', 'limit', 3500.0000, 100, 0, '2026-12-24 09:15:00', 'filled'),
(2, 2, 1, 'sell', 'limit', 3500.0000, 100, 0, '2026-12-24 09:15:05', 'filled'),
(3, 3, 2, 'buy', 'limit', 1800.0000, 50, 0, '2026-12-24 09:16:00', 'filled'),
(4, 4, 2, 'sell', 'limit', 1800.0000, 50, 0, '2026-12-24 09:16:05', 'filled'),
(5, 5, 3, 'buy', 'limit', 2500.0000, 75, 0, '2026-12-24 09:17:00', 'filled'),
(6, 6, 3, 'sell', 'limit', 2500.0000, 75, 0, '2026-12-24 09:17:05', 'filled'),
(7, 7, 4, 'buy', 'limit', 1700.0000, 60, 0, '2026-12-24 09:18:00', 'filled'),
(8, 8, 4, 'sell', 'limit', 1700.0000, 60, 0, '2026-12-24 09:18:05', 'filled'),
(9, 9, 5, 'buy', 'limit', 1200.0000, 80, 0, '2026-12-24 09:19:00', 'filled'),
(10, 10, 5, 'sell', 'limit', 1200.0000, 80, 0, '2026-12-24 09:19:05', 'filled');

insert into trade (tradeid, buyorderid, sellorderid, instrumentid, price, quantity, executedat) values
(1, 1, 2, 1, 3500.0000, 100, '2026-12-24 09:15:06'),
(2, 3, 4, 2, 1800.0000, 50, '2026-12-24 09:16:06'),
(3, 5, 6, 3, 2500.0000, 75, '2026-12-24 09:17:06'),
(4, 7, 8, 4, 1700.0000, 60, '2026-12-24 09:18:06'),
(5, 9, 10, 5, 1200.0000, 80, '2026-12-24 09:19:06'),
(6, 1, 2, 1, 3500.0000, 10, '2026-12-24 09:20:00'),
(7, 3, 4, 2, 1800.0000, 10, '2026-12-24 09:21:00'),
(8, 5, 6, 3, 2500.0000, 15, '2026-12-24 09:22:00'),
(9, 7, 8, 4, 1700.0000, 20, '2026-12-24 09:23:00'),
(10, 9, 10, 5, 1200.0000, 25, '2026-12-24 09:24:00');

insert into pricelevel (levelid, instrumentid, side, price, totalquantity) values
(1, 1, 'buy', 3490.0000, 200),
(2, 2, 'sell', 1810.0000, 150),
(3, 3, 'buy', 2490.0000, 300),
(4, 4, 'sell', 1710.0000, 250),
(5, 5, 'buy', 1190.0000, 180),
(6, 6, 'sell', 520.0000, 400),
(7, 7, 'buy', 450.0000, 350),
(8, 8, 'sell', 850.0000, 220),
(9, 9, 'buy', 160.0000, 500),
(10, 10, 'sell', 2400.0000, 100);

select * from trader;

select * from instrument;

select * from orders;

select * from trade;

select * from pricelevel;
