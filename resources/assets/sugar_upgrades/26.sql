
update hkbgoal set active = 1;
update hkbbudget set active = 1;
update hkbgoaltrx set active = 1;

update hkbvoucher set sync = 0;
update hkbaccount set sync = 0;
update hkbgoal set sync = 0;
update hkbgoaltrx set sync = 0;
update hkbbudget set sync = 0;
update hkbevent set sync = 0;
update hkbcategory set sync = 0;

--
--alter table hkbgoal ADD COLUMN active INT DEFAULT 1;
--alter table hkbbudget ADD COLUMN active INT DEFAULT 1;
--alter table hkbgoaltrx ADD COLUMN active INT DEFAULT 1;



