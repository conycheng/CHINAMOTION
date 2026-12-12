-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_yingshou( 
        v_b_date        IN      VARCHAR2, 
        v_e_date        IN      VARCHAR2, 
        v_supply    IN      VARCHAR2, 
    ai_respcode   OUT   NUMBER, 
    as_resptext   OUT   VARCHAR2 
) IS 
ls_debug         VARCHAR2(100); 
ls_model_code     VARCHAR2(15); 
ls_model_name        VARCHAR2(40); 
ln_sin_price         NUMBER(9,2); 
ln_qty           NUMBER(7); 
ln_amount          NUMBER(12,2); 
ls_tran_site     VARCHAR2(10); 
ls_site_name     VARCHAR2(50); 
 
CURSOR C_YINGSHOU1 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME, 
        --ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0), 
        ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)), 
        SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
        --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
        SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE,V_ALL_SUPPLY 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
     and RETAIL_GOODS_DETAIL.GOODS_SN=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.MODEL_TYPE='01' 
         and V_ALL_SUPPLY.SUPPLY_ID=v_supply 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)) 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)); 
 
CURSOR C_YINGSHOU2 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME, 
        --ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0), 
        ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)), 
        SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
        --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
        SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE,V_ALL_SUPPLY 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
     and RETAIL_GOODS_DETAIL.STORE_BATCH_CODE=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.MODEL_TYPE='02' 
         and V_ALL_SUPPLY.SUPPLY_ID=v_supply 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)) 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)); 
 
CURSOR C_YINGSHOU3 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME, 
        --ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0), 
        ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)), 
        SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
        --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
        SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE,V_ALL_SUPPLY 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
     and RETAIL_GOODS_DETAIL.MODEL_CODE=V_ALL_SUPPLY.MODEL_CODE 
         and (V_ALL_SUPPLY.MODEL_TYPE='03' or V_ALL_SUPPLY.MODEL_TYPE='04') 
         and V_ALL_SUPPLY.SUPPLY_ID=v_supply 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)) 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)); 
 
BEGIN 
 ls_debug := 'Delete from yingshou_temp False!'; 
 DELETE yingshou_temp where supply_id = v_supply; 
  COMMIT; 
 
   ls_debug := 'Open c_yingshou1 False!'; 
  OPEN c_yingshou1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_sin_price := 0; 
      ln_qty := 0; 
      ln_amount := 0; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
 
      ls_debug := 'Fetch c_yingshou1 False!'; 
     FETCH c_yingshou1 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_sin_price,ln_qty,ln_amount; 
     EXIT WHEN c_yingshou1%NOTFOUND; 
 
    ls_debug := 'Insert into yingshou_temp False!'; 
    INSERT INTO YINGSHOU_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,QTY,AMOUNT,TRAN_SITE,SITE_NAME,SUPPLY_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sin_price,ln_qty,ln_amount,ls_tran_site,ls_site_name,v_supply); 
    commit; 
  END LOOP; 
  CLOSE c_yingshou1; 
 
   ls_debug := 'Open c_yingshou2 False!'; 
  OPEN c_yingshou2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_sin_price := 0; 
      ln_qty := 0; 
      ln_amount := 0; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
 
      ls_debug := 'Fetch c_yingshou2 False!'; 
     FETCH c_yingshou2 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_sin_price,ln_qty,ln_amount; 
     EXIT WHEN c_yingshou2%NOTFOUND; 
 
    ls_debug := 'Insert into yingshou_temp False!'; 
    INSERT INTO YINGSHOU_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,QTY,AMOUNT,TRAN_SITE,SITE_NAME,SUPPLY_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sin_price,ln_qty,ln_amount,ls_tran_site,ls_site_name,v_supply); 
    commit; 
  END LOOP; 
  CLOSE c_yingshou2; 
 
   ls_debug := 'Open c_yingshou3 False!'; 
  OPEN c_yingshou3; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_sin_price := 0; 
      ln_qty := 0; 
      ln_amount := 0; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
 
      ls_debug := 'Fetch c_yingshou3 False!'; 
     FETCH c_yingshou3 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_sin_price,ln_qty,ln_amount; 
     EXIT WHEN c_yingshou3%NOTFOUND; 
 
    ls_debug := 'Insert into yingshou_temp False!'; 
    INSERT INTO YINGSHOU_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,QTY,AMOUNT,TRAN_SITE,SITE_NAME,SUPPLY_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sin_price,ln_qty,ln_amount,ls_tran_site,ls_site_name,v_supply); 
    commit; 
  END LOOP; 
  CLOSE c_yingshou3; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
