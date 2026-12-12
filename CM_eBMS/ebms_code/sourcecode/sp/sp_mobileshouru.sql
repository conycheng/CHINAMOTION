-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_mobileshouru( 
        v_b_date        IN      VARCHAR2, 
        v_e_date        IN      VARCHAR2, 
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
 
CURSOR C_SHOURU1 IS 
       SELECT GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID, 
       STORE.STOR_NAME,COUNT(GOODS_FIRST.GOODS_SN) 
       FROM DISTRIBUTE,DISTRIBUTE_GOODS_DET,MODEL,STORE,GOODS_FIRST 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_GOODS_DET.DIST_NO 
         and DISTRIBUTE_GOODS_DET.GOODS_SN=GOODS_FIRST.GOODS_SN 
         and SUBSTR(GOODS_FIRST.MODEL_CODE,1,6) = v_mobile 
         and GOODS_FIRST.MODEL_CODE=MODEL.MODEL_CODE 
     and DISTRIBUTE.STO_STOR_ID=STORE.STOR_ID 
    GROUP BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID,STORE.STOR_NAME 
       ORDER BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID,STORE.STOR_NAME; 
 
CURSOR C_FACHU1 IS 
       SELECT GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID, 
       STORE.STOR_NAME,COUNT(GOODS_FIRST.GOODS_SN) 
       FROM DISTRIBUTE,DISTRIBUTE_GOODS_DET,MODEL,STORE,GOODS_FIRST 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_GOODS_DET.DIST_NO 
         and DISTRIBUTE_GOODS_DET.GOODS_SN=GOODS_FIRST.GOODS_SN 
         and SUBSTR(GOODS_FIRST.MODEL_CODE,1,6) = v_mobile 
         and GOODS_FIRST.MODEL_CODE=MODEL.MODEL_CODE 
     and DISTRIBUTE.STOR_ID=STORE.STOR_ID 
    GROUP BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID,STORE.STOR_NAME 
       ORDER BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID,STORE.STOR_NAME; 
 
CURSOR C_SHOURU2 IS 
       SELECT GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID, 
       STORE.STOR_NAME,COUNT(GOODS_FIRST.GOODS_SN) 
       FROM DISTRIBUTE,DISTRIBUTE_GOODS_DET,MODEL,STORE,GOODS_FIRST 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_GOODS_DET.DIST_NO 
         and DISTRIBUTE_GOODS_DET.GOODS_SN=GOODS_FIRST.GOODS_SN 
         and SUBSTR(GOODS_FIRST.MODEL_CODE,1,3) = v_mobile 
         and GOODS_FIRST.MODEL_CODE=MODEL.MODEL_CODE 
     and DISTRIBUTE.STO_STOR_ID=STORE.STOR_ID 
    GROUP BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID,STORE.STOR_NAME 
       ORDER BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID,STORE.STOR_NAME; 
 
CURSOR C_FACHU2 IS 
       SELECT GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID, 
       STORE.STOR_NAME,COUNT(GOODS_FIRST.GOODS_SN) 
       FROM DISTRIBUTE,DISTRIBUTE_GOODS_DET,MODEL,STORE,GOODS_FIRST 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_GOODS_DET.DIST_NO 
         and DISTRIBUTE_GOODS_DET.GOODS_SN=GOODS_FIRST.GOODS_SN 
         and SUBSTR(GOODS_FIRST.MODEL_CODE,1,3) = v_mobile 
         and GOODS_FIRST.MODEL_CODE=MODEL.MODEL_CODE 
     and DISTRIBUTE.STOR_ID=STORE.STOR_ID 
    GROUP BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID,STORE.STOR_NAME 
       ORDER BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID,STORE.STOR_NAME; 
 
BEGIN 
 ls_debug := 'Delete from mobileshouru_temp False!'; 
 DELETE mobileshouru_temp where mobile = v_mobile; 
  COMMIT; 
 
 if v_mobile != 'MBL' then 
   ls_debug := 'Open c_shouru1 False!'; 
  OPEN c_shouru1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_qty := 0; 
 
      ls_debug := 'Fetch c_shouru1 False!'; 
     FETCH c_shouru1 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty; 
     EXIT WHEN c_shouru1%NOTFOUND; 
 
    ls_debug := 'Insert into mobileshouru_temp False!'; 
    INSERT INTO MOBILESHOURU_TEMP (MODEL_CODE,MODEL_NAME,TRAN_SITE,SITE_NAME,QTY,MOBILE) 
    VALUES (ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty,v_mobile); 
    commit; 
  END LOOP; 
  CLOSE c_shouru1; 
 
   ls_debug := 'Open c_fachu1 False!'; 
  OPEN c_fachu1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_qty := 0; 
 
      ls_debug := 'Fetch c_fachu1 False!'; 
     FETCH c_fachu1 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty; 
     EXIT WHEN c_fachu1%NOTFOUND; 
 
    ls_debug := 'Update mobileshouru_temp False!'; 
    Update mobileshouru_temp 
    Set qty=nvl(qty,0)-ln_qty 
    where model_code=ls_model_code and 
        tran_site=ls_tran_site and 
        mobile=v_mobile; 
    commit; 
 
    if SQL%ROWCOUNT = 0 then 
      ls_debug := 'Insert into mobileshouru_temp False!'; 
      INSERT INTO MOBILESHOURU_TEMP (MODEL_CODE,MODEL_NAME,TRAN_SITE,SITE_NAME,QTY,MOBILE) 
      VALUES (ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty,v_mobile); 
      commit; 
    end if; 
  END LOOP; 
  CLOSE c_fachu1; 
  else 
   ls_debug := 'Open c_shouru2 False!'; 
  OPEN c_shouru2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_qty := 0; 
 
      ls_debug := 'Fetch c_shouru2 False!'; 
     FETCH c_shouru2 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty; 
     EXIT WHEN c_shouru2%NOTFOUND; 
 
    ls_debug := 'Insert into mobileshouru_temp False!'; 
    INSERT INTO MOBILESHOURU_TEMP (MODEL_CODE,MODEL_NAME,TRAN_SITE,SITE_NAME,QTY,MOBILE) 
    VALUES (ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty,v_mobile); 
    commit; 
  END LOOP; 
  CLOSE c_shouru2; 
 
  ls_debug := 'Open c_fachu2 False!'; 
  OPEN c_fachu2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_qty := 0; 
 
      ls_debug := 'Fetch c_fachu2 False!'; 
     FETCH c_fachu2 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty; 
     EXIT WHEN c_fachu2%NOTFOUND; 
 
    ls_debug := 'Update mobileshouru_temp False!'; 
    Update mobileshouru_temp 
    Set qty=nvl(qty,0)-ln_qty 
    where model_code=ls_model_code and 
        tran_site=ls_tran_site and 
        mobile=v_mobile; 
    commit; 
 
    if SQL%ROWCOUNT = 0 then 
      ls_debug := 'Insert into mobileshouru_temp False!'; 
      INSERT INTO MOBILESHOURU_TEMP (MODEL_CODE,MODEL_NAME,TRAN_SITE,SITE_NAME,QTY,MOBILE) 
      VALUES (ls_model_code,ls_model_name,ls_tran_site,ls_site_name,-ln_qty,v_mobile); 
      commit; 
    end if; 
  END LOOP; 
  CLOSE c_fachu2; 
  end if; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
