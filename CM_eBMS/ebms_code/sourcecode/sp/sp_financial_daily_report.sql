-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_financial_daily_report( 
        v_b_date        IN      VARCHAR2, 
        v_e_date        IN      VARCHAR2, 
        v_tran_site   IN      VARCHAR2, 
        v_user_id    IN   VARCHAR2, 
    ai_respcode   OUT   NUMBER, 
    as_resptext   OUT   VARCHAR2 
) IS 
ls_debug         VARCHAR2(100); 
ls_model_code     VARCHAR2(15); 
ls_model_name        VARCHAR2(40); 
ln_qty        NUMBER(7); 
ln_sin_price     NUMBER(7,2); 
ln_sale_price     NUMBER(7,2); 
ln_amount       NUMBER(9,2); 
ls_supply_id     VARCHAR2(15); 
ls_supply_name    VARCHAR2(50); 
ls_tran_site     VARCHAR2(10); 
ls_site_name     VARCHAR2(40); 
ls_user_id      VARCHAR2(10); 
ls_user_name     VARCHAR2(40); 
ls_tran_date     VARCHAR2(20); 
ls_flag        VARCHAR2(1); 
 
CURSOR C_SALE_REPORT_SITE1 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME, 
        NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        BASIC_PRICE.BASIC_UNITPRICE, 
        RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY, 
        ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME, 
        RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,RETAIL_TRAN.PERS_USERNAME,EMPLOYEE.PERS_NAME, 
        TO_CHAR(RETAIL_TRAN.RETAIL_TRAN_TIME,'yyyy-mm-dd HH24:MI:SS') 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE,V_ALL_SUPPLY,SUPPLIER,BASIC_PRICE,EMPLOYEE 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=BASIC_PRICE.MODEL_CODE 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE
     		and RETAIL_GOODS_DETAIL.GOODS_SN=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.MODEL_TYPE='01' 
         and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
         and RETAIL_TRAN.PERS_USERNAME=EMPLOYEE.PERS_USERNAME 
         and (RETAIL_TRAN.STOR_ID=v_tran_site or v_tran_site='0') 
         and (BASIC_PRICE.STOR_ID='0')  
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       ORDER BY MODEL.MODEL_CODE,RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY; 
 
CURSOR C_SALE_REPORT_SITE2 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME, 
        NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        BASIC_PRICE.BASIC_UNITPRICE, 
        RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY, 
        ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME, 
        RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,RETAIL_TRAN.PERS_USERNAME,EMPLOYEE.PERS_NAME, 
        TO_CHAR(RETAIL_TRAN.RETAIL_TRAN_TIME,'yyyy-mm-dd HH24:MI:SS') 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE,V_ALL_SUPPLY,SUPPLIER,BASIC_PRICE,EMPLOYEE 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=BASIC_PRICE.MODEL_CODE 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
     and RETAIL_GOODS_DETAIL.STORE_BATCH_CODE=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.MODEL_TYPE='02' 
         and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
         and RETAIL_TRAN.PERS_USERNAME=EMPLOYEE.PERS_USERNAME 
         and (RETAIL_TRAN.STOR_ID=v_tran_site or v_tran_site='0') 
         
         and (BASIC_PRICE.STOR_ID='0')  
         
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       ORDER BY MODEL.MODEL_CODE,RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY; 
 
CURSOR C_SALE_REPORT_SITE3 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME, 
        NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        NVL(BASIC_PRICE.BASIC_UNITPRICE,0), 
        NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0), 
        ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        NVL(V_ALL_SUPPLY.SUPPLY_ID,'NO'),NVL(SUPPLIER.SUPPLY_NAME,'无'), 
        RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,RETAIL_TRAN.PERS_USERNAME,EMPLOYEE.PERS_NAME, 
        TO_CHAR(RETAIL_TRAN.RETAIL_TRAN_TIME,'yyyy-mm-dd HH24:MI:SS') 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE,V_ALL_SUPPLY,SUPPLIER,BASIC_PRICE,EMPLOYEE 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=BASIC_PRICE.MODEL_CODE(+) 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
     and RETAIL_GOODS_DETAIL.MODEL_CODE=V_ALL_SUPPLY.MODEL_CODE 
         and (V_ALL_SUPPLY.MODEL_TYPE='03' or V_ALL_SUPPLY.MODEL_TYPE='04') 
         and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID(+) 
         and RETAIL_TRAN.PERS_USERNAME=EMPLOYEE.PERS_USERNAME 
         and (RETAIL_TRAN.STOR_ID=v_tran_site or v_tran_site='0') 
         and (BASIC_PRICE.STOR_ID='0')  
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       ORDER BY MODEL.MODEL_CODE,RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY; 
 
CURSOR C_SALE_REPORT_USER1 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME, 
        NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        BASIC_PRICE.BASIC_UNITPRICE, 
        RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY, 
        ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME, 
        RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,RETAIL_TRAN.PERS_USERNAME,EMPLOYEE.PERS_NAME, 
        TO_CHAR(RETAIL_TRAN.RETAIL_TRAN_TIME,'yyyy-mm-dd HH24:MI:SS') 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE,V_ALL_SUPPLY,SUPPLIER,BASIC_PRICE,EMPLOYEE 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=BASIC_PRICE.MODEL_CODE 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
     and RETAIL_GOODS_DETAIL.GOODS_SN=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.MODEL_TYPE='01' 
         and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
         and RETAIL_TRAN.PERS_USERNAME=EMPLOYEE.PERS_USERNAME 
         and (RETAIL_TRAN.PERS_USERNAME=v_user_id or v_user_id='ALL') 
         
         and (BASIC_PRICE.STOR_ID='0')  
         
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       ORDER BY MODEL.MODEL_CODE,RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY; 
 
CURSOR C_SALE_REPORT_USER2 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME, 
        NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        BASIC_PRICE.BASIC_UNITPRICE, 
        RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY, 
        ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME, 
        RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,RETAIL_TRAN.PERS_USERNAME,EMPLOYEE.PERS_NAME, 
        TO_CHAR(RETAIL_TRAN.RETAIL_TRAN_TIME,'yyyy-mm-dd HH24:MI:SS') 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE,V_ALL_SUPPLY,SUPPLIER,BASIC_PRICE,EMPLOYEE 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=BASIC_PRICE.MODEL_CODE 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
     and RETAIL_GOODS_DETAIL.STORE_BATCH_CODE=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.MODEL_TYPE='02' 
         and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
         and RETAIL_TRAN.PERS_USERNAME=EMPLOYEE.PERS_USERNAME 
         and (RETAIL_TRAN.PERS_USERNAME=v_user_id or v_user_id='ALL') 
         
         and (BASIC_PRICE.STOR_ID='0')  
         
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       ORDER BY MODEL.MODEL_CODE,RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY; 
 
CURSOR C_SALE_REPORT_USER3 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME, 
        NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        NVL(BASIC_PRICE.BASIC_UNITPRICE,0), 
        NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0), 
        ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0), 
        NVL(V_ALL_SUPPLY.SUPPLY_ID,'NO'),NVL(SUPPLIER.SUPPLY_NAME,'无'), 
        RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,RETAIL_TRAN.PERS_USERNAME,EMPLOYEE.PERS_NAME, 
        TO_CHAR(RETAIL_TRAN.RETAIL_TRAN_TIME,'yyyy-mm-dd HH24:MI:SS') 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE,V_ALL_SUPPLY,SUPPLIER,BASIC_PRICE,EMPLOYEE 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=BASIC_PRICE.MODEL_CODE(+) 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
     and RETAIL_GOODS_DETAIL.MODEL_CODE=V_ALL_SUPPLY.MODEL_CODE 
         and (V_ALL_SUPPLY.MODEL_TYPE='03' or V_ALL_SUPPLY.MODEL_TYPE='04') 
         and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID(+) 
         and RETAIL_TRAN.PERS_USERNAME=EMPLOYEE.PERS_USERNAME 
         and (RETAIL_TRAN.PERS_USERNAME=v_user_id or v_user_id='ALL') 
         
         and (BASIC_PRICE.STOR_ID='0')  
         
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       ORDER BY MODEL.MODEL_CODE,RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY; 
 
BEGIN 
 ls_debug := 'Delete from financial_sale_report_temp False!'; 
 if (v_tran_site = '' or v_tran_site is null) then 
  DELETE from financial_sale_report_temp where opr_user_id = v_user_id; 
 else 
  DELETE from financial_sale_report_temp where opr_tran_site = v_tran_site; 
 end if; 
 COMMIT; 
 
  if (v_tran_site = '' or v_tran_site is null) then  --营业员报表 
  ls_debug := 'Open c_sale_report_user1 False!'; 
  OPEN c_sale_report_user1; 
  LOOP 
   ls_model_code := ''; 
   ls_model_name := ''; 
   ln_qty := 0; 
   ln_sin_price := 0; 
   ln_sale_price := 0; 
   ln_amount := 0; 
   ls_supply_id := ''; 
   ls_supply_name := ''; 
   ls_tran_site := ''; 
   ls_site_name := ''; 
   ls_user_id := ''; 
   ls_user_name := ''; 
 
    ls_debug := 'Fetch c_sale_report_user1 False!'; 
    FETCH c_sale_report_user1 into ls_model_code,ls_model_name,ln_qty,ln_sin_price, 
     ln_sale_price,ln_amount,ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name, 
     ls_user_id,ls_user_name,ls_tran_date; 
    EXIT WHEN c_sale_report_user1%NOTFOUND; 
 
   ls_debug := 'Insert into sale_report_temp False-1!'; 
   INSERT INTO FINANCIAL_SALE_REPORT_TEMP VALUES ( 
    ls_model_code,ls_model_name,ln_qty,ln_sin_price,ln_sale_price,ln_amount, 
    ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ls_user_id,ls_user_name, 
     ls_tran_date,'',v_user_id 
    ); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_user1; 
 
  ls_debug := 'Open c_sale_report_user2 False!'; 
  OPEN c_sale_report_user2; 
  LOOP 
   ls_model_code := ''; 
   ls_model_name := ''; 
   ln_qty := 0; 
   ln_sin_price := 0; 
   ln_sale_price := 0; 
   ln_amount := 0; 
   ls_supply_id := ''; 
   ls_supply_name := ''; 
   ls_tran_site := ''; 
   ls_site_name := ''; 
   ls_user_id := ''; 
   ls_user_name := ''; 
 
    ls_debug := 'Fetch c_sale_report_user2 False!'; 
    FETCH c_sale_report_user2 into ls_model_code,ls_model_name,ln_qty,ln_sin_price, 
     ln_sale_price,ln_amount,ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name, 
     ls_user_id,ls_user_name,ls_tran_date; 
    EXIT WHEN c_sale_report_user2%NOTFOUND; 
 
   ls_debug := 'Insert into sale_report_temp False-1!'; 
   INSERT INTO FINANCIAL_SALE_REPORT_TEMP VALUES ( 
    ls_model_code,ls_model_name,ln_qty,ln_sin_price,ln_sale_price,ln_amount, 
    ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ls_user_id,ls_user_name, 
     ls_tran_date,'',v_user_id 
    ); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_user2; 
 
  ls_debug := 'Open c_sale_report_user3 False!'; 
  OPEN c_sale_report_user3; 
  LOOP 
   ls_model_code := ''; 
   ls_model_name := ''; 
   ln_qty := 0; 
   ln_sin_price := 0; 
   ln_sale_price := 0; 
   ln_amount := 0; 
   ls_supply_id := ''; 
   ls_supply_name := ''; 
   ls_tran_site := ''; 
   ls_site_name := ''; 
   ls_user_id := ''; 
   ls_user_name := ''; 
 
    ls_debug := 'Fetch c_sale_report_user3 False!'; 
    FETCH c_sale_report_user3 into ls_model_code,ls_model_name,ln_qty,ln_sin_price, 
     ln_sale_price,ln_amount,ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name, 
     ls_user_id,ls_user_name,ls_tran_date; 
    EXIT WHEN c_sale_report_user3%NOTFOUND; 
 
   ls_debug := 'Insert into sale_report_temp False-2!'; 
   INSERT INTO FINANCIAL_SALE_REPORT_TEMP VALUES ( 
    ls_model_code,ls_model_name,ln_qty,ln_sin_price,ln_sale_price,ln_amount, 
    ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ls_user_id,ls_user_name, 
     ls_tran_date,'',v_user_id 
    ); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_user3; 
 
 else  --营业点报表 
  ls_debug := 'Open c_sale_report_site1 False!'; 
  OPEN c_sale_report_site1; 
  LOOP 
   ls_model_code := ''; 
   ls_model_name := ''; 
   ln_qty := 0; 
   ln_sin_price := 0; 
   ln_sale_price := 0; 
   ln_amount := 0; 
   ls_supply_id := ''; 
   ls_supply_name := ''; 
   ls_tran_site := ''; 
   ls_site_name := ''; 
   ls_user_id := ''; 
   ls_user_name := ''; 
 
    ls_debug := 'Fetch c_sale_report_site1 False!'; 
    FETCH c_sale_report_site1 into ls_model_code,ls_model_name,ln_qty,ln_sin_price, 
     ln_sale_price,ln_amount,ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name, 
     ls_user_id,ls_user_name,ls_tran_date; 
    EXIT WHEN c_sale_report_site1%NOTFOUND; 
 
   ls_debug := 'Insert into sale_report_temp False-1!'; 
   INSERT INTO FINANCIAL_SALE_REPORT_TEMP VALUES ( 
    ls_model_code,ls_model_name,ln_qty,ln_sin_price,ln_sale_price,ln_amount, 
    ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ls_user_id,ls_user_name, 
    ls_tran_date,v_tran_site,'' 
    ); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_site1; 
 
  ls_debug := 'Open c_sale_report_site2 False!'; 
  OPEN c_sale_report_site2; 
  LOOP 
   ls_model_code := ''; 
   ls_model_name := ''; 
   ln_qty := 0; 
   ln_sin_price := 0; 
   ln_sale_price := 0; 
   ln_amount := 0; 
   ls_supply_id := ''; 
   ls_supply_name := ''; 
   ls_tran_site := ''; 
   ls_site_name := ''; 
   ls_user_id := ''; 
   ls_user_name := ''; 
 
    ls_debug := 'Fetch c_sale_report_site2 False!'; 
    FETCH c_sale_report_site2 into ls_model_code,ls_model_name,ln_qty,ln_sin_price, 
     ln_sale_price,ln_amount,ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name, 
     ls_user_id,ls_user_name,ls_tran_date; 
    EXIT WHEN c_sale_report_site2%NOTFOUND; 
 
   ls_debug := 'Insert into sale_report_temp False-2!'; 
   INSERT INTO FINANCIAL_SALE_REPORT_TEMP VALUES ( 
    ls_model_code,ls_model_name,ln_qty,ln_sin_price,ln_sale_price,ln_amount, 
    ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ls_user_id,ls_user_name, 
    ls_tran_date,v_tran_site,'' 
    ); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_site2; 
 
  ls_debug := 'Open c_sale_report_site3 False!'; 
  OPEN c_sale_report_site3; 
  LOOP 
   ls_model_code := ''; 
   ls_model_name := ''; 
   ln_qty := 0; 
   ln_sin_price := 0; 
   ln_sale_price := 0; 
   ln_amount := 0; 
   ls_supply_id := ''; 
   ls_supply_name := ''; 
   ls_tran_site := ''; 
   ls_site_name := ''; 
   ls_user_id := ''; 
   ls_user_name := ''; 
 
    ls_debug := 'Fetch c_sale_report_site3 False!'; 
    FETCH c_sale_report_site3 into ls_model_code,ls_model_name,ln_qty,ln_sin_price, 
     ln_sale_price,ln_amount,ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name, 
     ls_user_id,ls_user_name,ls_tran_date; 
    EXIT WHEN c_sale_report_site3%NOTFOUND; 
 
   ls_debug := 'Insert into sale_report_temp False-3!'; 
   INSERT INTO FINANCIAL_SALE_REPORT_TEMP VALUES ( 
    ls_model_code,ls_model_name,ln_qty,ln_sin_price,ln_sale_price,ln_amount, 
    ls_supply_id,ls_supply_name,ls_tran_site,ls_site_name,ls_user_id,ls_user_name, 
    ls_tran_date,v_tran_site,'' 
    ); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_site3; 
 end if; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
