-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
CREATE OR REPLACE PROCEDURE sp_caigoudindan( 
        v_b_date        IN      VARCHAR2, 
        v_e_date        IN      VARCHAR2, 
    ai_respcode   OUT   NUMBER, 
    as_resptext   OUT   VARCHAR2 
) IS 
ls_debug         VARCHAR2(100); 
ls_model_code     VARCHAR2(15); 
ls_model_name        VARCHAR2(40); 
ln_sin_price         NUMBER(9,2); 
ls_supply_id     VARCHAR2(10); 
ls_supply_name     VARCHAR2(50); 
ln_qty         NUMBER(7); 
ln_amount       NUMBER(12,2); 
 
CURSOR C_DINDAN IS 
   SELECT STOCK_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,STOCK_DETAIL.STOCK_DETAIL_PRICE, 
   STOCK_REC.SUPPLY_ID,SUPPLIER.SUPPLY_NAME,SUM(STOCK_DETAIL.STOCK_DETAIL_COUNT), 
   SUM(STOCK_DETAIL.STOCK_DETAIL_PRICE*STOCK_DETAIL.STOCK_DETAIL_COUNT) 
   FROM STOCK_REC,STOCK_DETAIL,MODEL,SUPPLIER 
   WHERE STOCK_REC.STOC_ARRIVE_DATE>to_date(v_b_date,'yyyy-mm-dd') 
     and STOCK_REC.STOC_ARRIVE_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
     and (STOCK_REC.IF_DELETE='0' or STOCK_REC.IF_DELETE='3') 
     and STOCK_REC.STOC_NO=STOCK_DETAIL.STOC_NO 
    and STOCK_REC.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
      and STOCK_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
    GROUP BY STOCK_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,STOCK_DETAIL.STOCK_DETAIL_PRICE,STOCK_REC.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
    ORDER BY STOCK_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,STOCK_DETAIL.STOCK_DETAIL_PRICE,STOCK_REC.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
BEGIN 
 ls_debug := 'Delete from caigoudindan_temp False!'; 
 DELETE caigoudindan_temp; 
  COMMIT; 
 
   ls_debug := 'Open C_DINDAN False!'; 
  OPEN C_DINDAN; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
    ln_sin_price := 0; 
       ls_supply_id := ''; 
       ls_supply_name := ''; 
       ln_qty := 0; 
       ln_amount := 0; 
 
      ls_debug := 'Fetch C_DINDAN False!'; 
     FETCH C_DINDAN into ls_model_code,ls_model_name,ln_sin_price,ls_supply_id,ls_supply_name,ln_qty,ln_amount; 
     EXIT WHEN C_DINDAN%NOTFOUND; 
 
    ls_debug := 'Insert into caigoudindan_temp False!'; 
    INSERT INTO CAIGOUDINDAN_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,SUPPLY_ID,SUPPLY_NAME,QTY,AMOUNT) 
    VALUES (ls_model_code,ls_model_name,ln_sin_price,ls_supply_id,ls_supply_name,ln_qty,ln_amount); 
    commit; 
  END LOOP; 
  CLOSE C_DINDAN; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
