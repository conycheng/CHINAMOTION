-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace  PROCEDURE sp_mobilekucun( 
        v_mobile    IN      VARCHAR2, 
    ai_respcode   OUT   NUMBER, 
    as_resptext   OUT   VARCHAR2 
) IS 
ls_debug         VARCHAR2(100); 
ls_model_code     VARCHAR2(15); 
ls_model_name        VARCHAR2(40); 
ls_tran_site     VARCHAR2(10); 
ls_site_name     VARCHAR2(50); 
ln_qty           NUMBER(7); 
 
CURSOR C_KUCUN1 IS 
       SELECT STORE_SUM.MODEL_CODE,MODEL.MODEL_NAME,STORE_SUM.STOR_ID,STORE.STOR_NAME, 
        NVL(STORE_SUM.STORE_SUM,0)+NVL(STORE_SUM.ONROAD_SUM,0) 
       FROM STORE_SUM,MODEL,STORE 
       WHERE SUBSTR(STORE_SUM.MODEL_CODE,1,6) = v_mobile 
         and STORE_SUM.STOR_ID=STORE.STOR_ID 
         and STORE_SUM.MODEL_CODE=MODEL.MODEL_CODE 
         and NVL(STORE_SUM.STORE_SUM,0)+NVL(STORE_SUM.ONROAD_SUM,0)>0 
       ORDER BY STORE_SUM.MODEL_CODE,MODEL.MODEL_NAME,STORE_SUM.STOR_ID,STORE.STOR_NAME; 
 
CURSOR C_KUCUN2 IS 
       SELECT STORE_SUM.MODEL_CODE,MODEL.MODEL_NAME,STORE_SUM.STOR_ID,STORE.STOR_NAME, 
        NVL(STORE_SUM.STORE_SUM,0)+NVL(STORE_SUM.ONROAD_SUM,0) 
       FROM STORE_SUM,MODEL,STORE 
       WHERE SUBSTR(STORE_SUM.MODEL_CODE,1,3) = v_mobile 
         and STORE_SUM.STOR_ID=STORE.STOR_ID 
         and STORE_SUM.MODEL_CODE=MODEL.MODEL_CODE 
         and NVL(STORE_SUM.STORE_SUM,0)+NVL(STORE_SUM.ONROAD_SUM,0)>0 
       ORDER BY STORE_SUM.MODEL_CODE,MODEL.MODEL_NAME,STORE_SUM.STOR_ID,STORE.STOR_NAME; 
 
 
BEGIN 
 ls_debug := 'Delete from mobilekucun_temp False!'; 
 DELETE mobilekucun_temp where mobile = v_mobile; 
  COMMIT; 
 
 if v_mobile != 'MBL' then 
   ls_debug := 'Open c_kucun1 False!'; 
  OPEN c_kucun1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_qty := 0; 
 
      ls_debug := 'Fetch c_kucun1 False!'; 
     FETCH c_kucun1 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty; 
     EXIT WHEN c_kucun1%NOTFOUND; 
 
    ls_debug := 'Insert into mobilekucun_temp False!'; 
    INSERT INTO MOBILEKUCUN_TEMP (MODEL_CODE,MODEL_NAME,TRAN_SITE,SITE_NAME,QTY,MOBILE) 
    VALUES (ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty,v_mobile); 
    commit; 
  END LOOP; 
  CLOSE c_kucun1; 
  else 
   ls_debug := 'Open c_kucun2 False!'; 
  OPEN c_kucun2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_qty := 0; 
 
      ls_debug := 'Fetch c_kucun2 False!'; 
     FETCH c_kucun2 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty; 
     EXIT WHEN c_kucun2%NOTFOUND; 
 
    ls_debug := 'Insert into mobilekucun_temp False!'; 
    INSERT INTO MOBILEKUCUN_TEMP (MODEL_CODE,MODEL_NAME,TRAN_SITE,SITE_NAME,QTY,MOBILE) 
    VALUES (ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty,v_mobile); 
    commit; 
  END LOOP; 
  CLOSE c_kucun2; 
  end if; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
