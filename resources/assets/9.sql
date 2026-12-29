CREATE TABLE IF NOT EXISTS HKBGOALTRX ( ID INTEGER PRIMARY KEY AUTOINCREMENT , DESCRIPTION TEXT, ACCOUNTID INTEGER, AMOUNT FLOAT, GOALID INTEGER, HKBVCHID INTEGER, ISDEPOSIT INTEGER, TRXDATE TEXT, TRXDAY TEXT, TRXMONTH TEXT, TRXYEAR TEXT );
CREATE TABLE IF NOT EXISTS HKBGOAL ( ID INTEGER PRIMARY KEY AUTOINCREMENT , ACTUALENDDATE TEXT, AMOUNT FLOAT, CREATEDON TEXT, CURRENCY TEXT, DESCRIPTION TEXT, FLEX1 TEXT, FLEX2 TEXT, GOALTYPE TEXT, TARGETENDDATE TEXT, TITLE TEXT );
CREATE TABLE IF NOT EXISTS HKBBUDGET ( ID INTEGER PRIMARY KEY AUTOINCREMENT , BUDGETMONTH INTEGER, BUDGETVALUE FLOAT, BUDGETYEAR INTEGER, CATEGORYID INTEGER );


--->>Changing Voucher Table--->
ALTER TABLE HKBVOUCHER ADD COLUMN UPDATEDON text;
ALTER TABLE HKBVOUCHER ADD COLUMN VCHYEAR integer;
ALTER TABLE HKBVOUCHER ADD COLUMN VCHDAY integer;
ALTER TABLE HKBVOUCHER ADD COLUMN flex1 TEXT;
ALTER TABLE HKBVOUCHER ADD COLUMN flex2 TEXT;
ALTER TABLE HKBVOUCHER ADD COLUMN flex3 TEXT;
ALTER TABLE HKBVOUCHER ADD COLUMN flex4 TEXT;
update HKBVOUCHER set VCHAMOUNT = -1 * VCHAMOUNT where VCHTYPE="Expense";
update hkbvoucher set vchyear = 2017;
update hkbvoucher set updatedon = createdon;
update hkbvoucher set vchday = strftime("%d",datetime(substr(vchdate, 7, 4) || '-' || substr(vchdate, 4, 2) || '-' || substr(vchdate, 1, 2)));
--->>Adding column in accounts and category --->
ALTER TABLE hkbaccount
  ADD active int;
  ALTER TABLE hkbaccount
  ADD acctype TEXT;
  ALTER TABLE hkbaccount
  ADD glaccno TEXT;
    ALTER TABLE hkbaccount
  ADD accnature TEXT;
      ALTER TABLE hkbaccount
  ADD descr TEXT;
  ALTER TABLE hkbaccount
  ADD boxicon TEXT;
  ALTER TABLE hkbaccount
  ADD flex1 TEXT;
  ALTER TABLE hkbaccount
  ADD flex2 TEXT;
  ALTER TABLE hkbaccount
  ADD boxcolor TEXT;
    ALTER TABLE hkbaccount
  ADD openingbalance double;
  update hkbaccount set active = 1;


 ALTER TABLE hkbcategory
  ADD active integer;
  ALTER TABLE hkbcategory
  ADD flex1 TEXT;
  ALTER TABLE hkbcategory
  ADD cattype TEXT;
  ALTER TABLE hkbcategory
  ADD descr TEXT;
   ALTER TABLE hkbcategory
  ADD glaccno TEXT;
  ALTER TABLE hkbcategory
  ADD flex2 TEXT;
   update hkbcategory set active = 1;


  ALTER TABLE hkbparty
  ADD ptytype TEXT;
  ALTER TABLE hkbparty
  ADD glaccno TEXT;
    ALTER TABLE hkbparty
  ADD descr TEXT;
  ALTER TABLE hkbparty
  ADD boxicon TEXT;
  ALTER TABLE hkbparty
  ADD flex1 TEXT;
  ALTER TABLE hkbparty
  ADD flex2 TEXT;
  ALTER TABLE hkbparty
  ADD boxcolor TEXT;
  ALTER TABLE hkbparty
  ADD active int;




--->>Copying budget to new table(From June to Oct--->
INSERT INTO hkbbudget (categoryid,budgetvalue,budgetmonth,budgetyear)
SELECT id,budgetamount,5,2017
FROM   hkbcategory;

INSERT INTO hkbbudget (categoryid,budgetvalue,budgetmonth,budgetyear)
SELECT id,budgetamount,6,2017
FROM   hkbcategory;

INSERT INTO hkbbudget (categoryid,budgetvalue,budgetmonth,budgetyear)
SELECT id,budgetamount,7,2017
FROM   hkbcategory;

INSERT INTO hkbbudget (categoryid,budgetvalue,budgetmonth,budgetyear)
SELECT id,budgetamount,8,2017
FROM   hkbcategory;

INSERT INTO hkbbudget (categoryid,budgetvalue,budgetmonth,budgetyear)
SELECT id,budgetamount,9,2017
FROM   hkbcategory;

INSERT INTO hkbbudget (categoryid,budgetvalue,budgetmonth,budgetyear)
SELECT id,budgetamount,10,2017
FROM   hkbcategory;
--->>sum of accounts--->

 update hkbaccount set balanceamount = (
Select (SELECT ifnull(SUM(vchamount),0)
FROM   hkbvoucher where accountid = hkbaccount.id ) from hkbcategory limit 1);
--->>sum of category--->


update hkbcategory set balanceamount = (
Select (SELECT ifnull(SUM(vchamount),0)
FROM   hkbvoucher where categoryid = hkbcategory.id ) from hkbaccount limit 1);












