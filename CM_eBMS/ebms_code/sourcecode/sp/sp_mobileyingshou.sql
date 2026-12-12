-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace  PROCEDURE sp_mobileyingshou( 
        v_b_date        IN      VARCHAR2, 
        v_e_date        IN      VARCHAR2, 
        v_mobile    IN      VARCHAR2, 
    ai_respcode   OUT   NUMBER, 
    as_resptext   OUT   VARCHAR2 
) IS 
ls_debug         VARCHAR2(100); 
ls_model_code     VARCHAR2(15); 
ls_model_name        VARCHAR2(40); 
ln_sin_price         NUMBER(9,2); 
ln_in_price           NUMBER(9,2); 
ln_qty           NUMBER(7); 
ln_amount          NUMBER(12,2); 
ls_tran_site     VARCHAR2(10); 
ls_site_name     VARCHAR2(50); 
 
CURSOR C_YINGSHOU1 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME, 
        ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)), 
        NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0), 
        SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
        SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE,GOODS_FIRST,STORE_IN_DETAIL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
     and SUBSTR(RETAIL_GOODS_DETAIL.MODEL_CODE,1,6) = v_mobile 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and RETAIL_GOODS_DETAIL.GOODS_SN=GOODS_FIRST.GOODS_SN 
         --and (GOODS_FIRST.STOR_REC_NO=STORE_IN_DETAIL.STOR_REC_NO and GOODS_FIRST.MODEL_CODE=STORE_IN_DETAIL.MODEL_CODE) 
         and GOODS_FIRST.STORE_BATCH_CODE=STORE_IN_DETAIL.STORE_BATCH_CODE 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0) 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0); 
 
CURSOR C_YINGSHOU2 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME, 
        ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0), 
        SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
        SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE,GOODS_FIRST,STORE_IN_DETAIL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
     and SUBSTR(RETAIL_GOODS_DETAIL.MODEL_CODE,1,3) = v_mobile 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and RETAIL_GOODS_DETAIL.GOODS_SN=GOODS_FIRST.GOODS_SN 
         --and (GOODS_FIRST.STOR_REC_NO=STORE_IN_DETAIL.STOR_REC_NO and GOODS_FIRST.MODEL_CODE=STORE_IN_DETAIL.MODEL_CODE) 
         and GOODS_FIRST.STORE_BATCH_CODE=STORE_IN_DETAIL.STORE_BATCH_CODE 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0) 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0); 
 
 
BEGIN 
 ls_debug := 'Delete from mobileyingshou_temp False!'; 
 DELETE mobileyingshou_temp where mobile = v_mobile; 
  COMMIT; 
 
 if v_mobile != 'MBL' then 
   ls_debug := 'Open c_yingshou1 False!'; 
  OPEN c_yingshou1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_sin_price := 0; 
     ln_in_price := 0; 
      ln_qty := 0; 
      ln_amount := 0; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
 
      ls_debug := 'Fetch c_yingshou1 False!'; 
     FETCH c_yingshou1 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_sin_price,ln_in_price,ln_qty,ln_amount; 
     EXIT WHEN c_yingshou1%NOTFOUND; 
 
    ls_debug := 'Insert into shoujiyingshou_temp False!'; 
    INSERT INTO MOBILEYINGSHOU_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,IN_PRICE,QTY,AMOUNT,TRAN_SITE,SITE_NAME,MOBILE) 
    VALUES (ls_model_code,ls_model_name,ln_sin_price,ln_in_price,ln_qty,ln_amount,ls_tran_site,ls_site_name,v_mobile); 
    commit; 
  END LOOP; 
  CLOSE c_yingshou1; 
  else 
   ls_debug := 'Open c_yingshou2 False!'; 
  OPEN c_yingshou2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_sin_price := 0; 
     ln_in_price := 0; 
      ln_qty := 0; 
      ln_amount := 0; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
 
      ls_debug := 'Fetch c_yingshou2 False!'; 
     FETCH c_yingshou2 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_sin_price,ln_in_price,ln_qty,ln_amount; 
     EXIT WHEN c_yingshou2%NOTFOUND; 
 
    ls_debug := 'Insert into shoujiyingshou_temp False!'; 
    INSERT INTO MOBILEYINGSHOU_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,IN_PRICE,QTY,AMOUNT,TRAN_SITE,SITE_NAME,MOBILE) 
    VALUES (ls_model_code,ls_model_name,ln_sin_price,ln_in_price,ln_qty,ln_amount,ls_tran_site,ls_site_name,v_mobile); 
    commit; 
  END LOOP; 
  CLOSE c_yingshou2; 
  end if; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
