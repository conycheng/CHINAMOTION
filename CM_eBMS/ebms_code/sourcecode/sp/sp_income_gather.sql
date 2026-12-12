-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_income_gather( 
        v_b_date        IN      VARCHAR2, 
        v_e_date        IN      VARCHAR2, 
    ai_respcode   OUT   NUMBER, 
    as_resptext   OUT   VARCHAR2 
) IS 
ls_debug         VARCHAR2(100); 
ls_supply_id      VARCHAR2(10); 
ls_supply_name     VARCHAR2(60); 
ls_tran_site         VARCHAR2(10); 
ls_site_name     VARCHAR2(60); 
ln_amount          NUMBER(12,2); 
ln_exist_amount    NUMBER(12,2); 
ln_new_amount     NUMBER(12,2); 
ls_flag        VARCHAR2(1); 
 
CURSOR C_INCOME_GATHER01 IS 
       SELECT V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME, 
       --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM V_ALL_SUPPLY,RETAIL_TRAN,RETAIL_GOODS_DETAIL,SUPPLIER,STORE 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
     and V_ALL_SUPPLY.MODEL_TYPE='01' 
         and RETAIL_GOODS_DETAIL.GOODS_SN=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
     and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
       GROUP BY V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME 
       ORDER BY V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME; 
 
CURSOR C_INCOME_GATHER02 IS 
       SELECT V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME, 
       --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM V_ALL_SUPPLY,RETAIL_TRAN,RETAIL_GOODS_DETAIL,SUPPLIER,STORE 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
     and V_ALL_SUPPLY.MODEL_TYPE='02' 
         and RETAIL_GOODS_DETAIL.STORE_BATCH_CODE=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
     and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
       GROUP BY V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME 
       ORDER BY V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME; 
 
CURSOR C_INCOME_GATHER03 IS 
       SELECT V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME, 
       --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM V_ALL_SUPPLY,RETAIL_TRAN,RETAIL_GOODS_DETAIL,SUPPLIER,STORE 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
     and (V_ALL_SUPPLY.MODEL_TYPE='03' or V_ALL_SUPPLY.MODEL_TYPE='04') 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=V_ALL_SUPPLY.MODEL_CODE 
         and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
     and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
       GROUP BY V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME 
       ORDER BY V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME; 
 
BEGIN 
 ls_debug := 'Delete from income_gather_temp False!'; 
 DELETE income_gather_temp; 
 COMMIT; 
 
 ls_debug := 'Open c_income_gather01 False!'; 
 OPEN c_income_gather01; 
 LOOP 
   ls_supply_id := ''; 
    ls_supply_name := ''; 
    ls_tran_site := ''; 
    ls_site_name := ''; 
     ln_amount := 0; 
 
    ls_debug := 'Fetch c_income_gather01 False!'; 
    FETCH c_income_gather01 into ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ln_amount; 
    EXIT WHEN c_income_gather01%NOTFOUND; 
 
   ls_debug := 'Insert into income_gather_temp False!'; 
   INSERT INTO INCOME_GATHER_TEMP (SUPPLY_ID,SUPPLY_NAME,TRAN_SITE,SITE_NAME,AMOUNT) 
   VALUES (ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ln_amount); 
   commit; 
 END LOOP; 
 CLOSE c_income_gather01; 
 
 ls_debug := 'Open c_income_gather02 False!'; 
 OPEN c_income_gather02; 
 LOOP 
   ls_supply_id := ''; 
    ls_supply_name := ''; 
    ls_tran_site := ''; 
    ls_site_name := ''; 
     ln_amount := 0; 
 
    ls_debug := 'Fetch c_income_gather02 False!'; 
    FETCH c_income_gather02 into ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ln_amount; 
    EXIT WHEN c_income_gather02%NOTFOUND; 
 
   begin 
     select amount into ln_exist_amount 
     from income_gather_temp 
     where supply_id=ls_supply_id and 
        supply_name=ls_supply_name and 
        tran_site=ls_tran_site and 
        site_name=ls_site_name; 
     ls_flag:='Y'; 
   exception when others then 
      ls_flag:='N'; 
   end; 
 
   if ls_flag='Y' then 
      ls_debug := 'Update income_gather_temp False!'; 
      ln_new_amount := ln_exist_amount + ln_amount; 
      Update income_gather_temp 
      Set amount=ln_new_amount 
     where supply_id=ls_supply_id and 
        supply_name=ls_supply_name and 
        tran_site=ls_tran_site and 
        site_name=ls_site_name; 
     commit; 
   else 
    ls_debug := 'Insert into income_gather_temp False!'; 
    INSERT INTO INCOME_GATHER_TEMP (SUPPLY_ID,SUPPLY_NAME,TRAN_SITE,SITE_NAME,AMOUNT) 
     VALUES (ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ln_amount); 
    commit; 
   end if; 
 END LOOP; 
 CLOSE c_income_gather02; 
 
 ls_debug := 'Open c_income_gather03 False!'; 
 OPEN c_income_gather03; 
 LOOP 
   ls_supply_id := ''; 
    ls_supply_name := ''; 
    ls_tran_site := ''; 
    ls_site_name := ''; 
     ln_amount := 0; 
 
    ls_debug := 'Fetch c_income_gather03 False!'; 
    FETCH c_income_gather03 into ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ln_amount; 
    EXIT WHEN c_income_gather03%NOTFOUND; 
 
   begin 
     select amount into ln_exist_amount 
     from income_gather_temp 
     where supply_id=ls_supply_id and 
        supply_name=ls_supply_name and 
        tran_site=ls_tran_site and 
        site_name=ls_site_name; 
     ls_flag:='Y'; 
   exception when others then 
      ls_flag:='N'; 
   end; 
 
   if ls_flag='Y' then 
      ls_debug := 'Update income_gather_temp False!'; 
      ln_new_amount := ln_exist_amount + ln_amount; 
      Update income_gather_temp 
      Set amount=ln_new_amount 
     where supply_id=ls_supply_id and 
        supply_name=ls_supply_name and 
        tran_site=ls_tran_site and 
        site_name=ls_site_name; 
     commit; 
   else 
    ls_debug := 'Insert into income_gather_temp False!'; 
    INSERT INTO INCOME_GATHER_TEMP (SUPPLY_ID,SUPPLY_NAME,TRAN_SITE,SITE_NAME,AMOUNT) 
     VALUES (ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ln_amount); 
    commit; 
   end if; 
 END LOOP; 
 CLOSE c_income_gather03; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
