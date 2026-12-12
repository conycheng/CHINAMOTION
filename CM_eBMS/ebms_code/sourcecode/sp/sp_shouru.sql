-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_shouru( 
        v_b_date        IN      VARCHAR2, 
        v_e_date        IN      VARCHAR2, 
        v_supply      IN      VARCHAR2, 
    ai_respcode   OUT   NUMBER, 
    as_resptext   OUT   VARCHAR2 
) IS 
ls_debug         VARCHAR2(100); 
ls_model_code     VARCHAR2(15); 
ls_model_name        VARCHAR2(40); 
ls_tran_site     VARCHAR2(10); 
ls_site_name     VARCHAR2(50); 
ln_shou_qty         NUMBER(7); 
ln_sin_price      NUMBER(9,2); 
ln_amount        NUMBER(12,2); 
 
/*调入数--从其它点调入的数量*/ 
CURSOR C_MOVEIN1 IS 
       SELECT GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID, 
       STORE.STOR_NAME,NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0),COUNT(GOODS_FIRST.GOODS_SN), 
       NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*COUNT(GOODS_FIRST.GOODS_SN) 
       FROM DISTRIBUTE,DISTRIBUTE_GOODS_DET,MODEL,STORE,V_ALL_SUPPLY,GOODS_FIRST,STORE_IN_DETAIL 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_GOODS_DET.DIST_NO 
         and DISTRIBUTE_GOODS_DET.GOODS_SN=GOODS_FIRST.GOODS_SN 
         and GOODS_FIRST.MODEL_CODE=MODEL.MODEL_CODE 
         and (GOODS_FIRST.STOR_REC_NO=STORE_IN_DETAIL.STOR_REC_NO and GOODS_FIRST.MODEL_CODE=STORE_IN_DETAIL.MODEL_CODE) 
     and GOODS_FIRST.GOODS_SN=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.MODEL_TYPE='01' 
         and V_ALL_SUPPLY.SUPPLY_ID=v_supply 
     and DISTRIBUTE.STO_STOR_ID=STORE.STOR_ID 
    GROUP BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID,STORE.STOR_NAME,STORE_IN_DETAIL.STORE_IN_DET_PRICE 
       ORDER BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID,STORE.STOR_NAME,STORE_IN_DETAIL.STORE_IN_DET_PRICE; 
 
CURSOR C_MOVEIN2 IS 
       SELECT DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID, 
       STORE.STOR_NAME,NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0),SUM(DISTRIBUTE_DETAIL.DIST_DET_SUM), 
       NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*SUM(DISTRIBUTE_DETAIL.DIST_DET_SUM) 
       FROM DISTRIBUTE,DISTRIBUTE_DETAIL,MODEL,STORE,V_ALL_SUPPLY,STORE_IN_DETAIL 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_DETAIL.DIST_NO 
         and DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and DISTRIBUTE_DETAIL.STORE_BATCH_CODE=STORE_IN_DETAIL.STORE_BATCH_CODE 
     and DISTRIBUTE_DETAIL.STORE_BATCH_CODE=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.MODEL_TYPE='02' 
         and V_ALL_SUPPLY.SUPPLY_ID=v_supply 
     and DISTRIBUTE.STO_STOR_ID=STORE.STOR_ID 
    GROUP BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID,STORE.STOR_NAME,STORE_IN_DETAIL.STORE_IN_DET_PRICE 
       ORDER BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID,STORE.STOR_NAME,STORE_IN_DETAIL.STORE_IN_DET_PRICE; 
 
CURSOR C_MOVEIN3 IS 
       SELECT DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID, 
       STORE.STOR_NAME,SUM(DISTRIBUTE_DETAIL.DIST_DET_SUM) 
       FROM DISTRIBUTE,DISTRIBUTE_DETAIL,MODEL,STORE 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_DETAIL.DIST_NO 
         and DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='03' 
         and MODEL.SUPPLY_ID=v_supply 
     and DISTRIBUTE.STO_STOR_ID=STORE.STOR_ID 
    GROUP BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID,STORE.STOR_NAME 
       ORDER BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STO_STOR_ID,STORE.STOR_NAME; 
 
/*调出数--调到其它点的数量*/ 
CURSOR C_MOVEOUT1 IS 
       SELECT GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID, 
       STORE.STOR_NAME,NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0),COUNT(GOODS_FIRST.GOODS_SN), 
       NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*COUNT(GOODS_FIRST.GOODS_SN) 
       FROM DISTRIBUTE,DISTRIBUTE_GOODS_DET,MODEL,STORE,V_ALL_SUPPLY,GOODS_FIRST,STORE_IN_DETAIL 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_GOODS_DET.DIST_NO 
         and DISTRIBUTE_GOODS_DET.GOODS_SN=GOODS_FIRST.GOODS_SN 
         and GOODS_FIRST.MODEL_CODE=MODEL.MODEL_CODE 
         and (GOODS_FIRST.STOR_REC_NO=STORE_IN_DETAIL.STOR_REC_NO and GOODS_FIRST.MODEL_CODE=STORE_IN_DETAIL.MODEL_CODE) 
     and GOODS_FIRST.GOODS_SN=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.MODEL_TYPE='01' 
         and V_ALL_SUPPLY.SUPPLY_ID=v_supply 
     and DISTRIBUTE.STOR_ID=STORE.STOR_ID 
    GROUP BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID,STORE.STOR_NAME,STORE_IN_DETAIL.STORE_IN_DET_PRICE 
       ORDER BY GOODS_FIRST.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID,STORE.STOR_NAME,STORE_IN_DETAIL.STORE_IN_DET_PRICE; 
 
CURSOR C_MOVEOUT2 IS 
       SELECT DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID, 
       STORE.STOR_NAME,NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0),SUM(DISTRIBUTE_DETAIL.DIST_DET_SUM), 
       NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*SUM(DISTRIBUTE_DETAIL.DIST_DET_SUM) 
       FROM DISTRIBUTE,DISTRIBUTE_DETAIL,MODEL,STORE,V_ALL_SUPPLY,STORE_IN_DETAIL 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_DETAIL.DIST_NO 
         and DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and DISTRIBUTE_DETAIL.STORE_BATCH_CODE=STORE_IN_DETAIL.STORE_BATCH_CODE 
     and DISTRIBUTE_DETAIL.STORE_BATCH_CODE=V_ALL_SUPPLY.CODE 
         and V_ALL_SUPPLY.MODEL_TYPE='02' 
         and V_ALL_SUPPLY.SUPPLY_ID=v_supply 
     and DISTRIBUTE.STOR_ID=STORE.STOR_ID 
    GROUP BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID,STORE.STOR_NAME,STORE_IN_DETAIL.STORE_IN_DET_PRICE 
       ORDER BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID,STORE.STOR_NAME,STORE_IN_DETAIL.STORE_IN_DET_PRICE; 
 
CURSOR C_MOVEOUT3 IS 
       SELECT DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID, 
       STORE.STOR_NAME,SUM(DISTRIBUTE_DETAIL.DIST_DET_SUM) 
       FROM DISTRIBUTE,DISTRIBUTE_DETAIL,MODEL,STORE 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_DETAIL.DIST_NO 
         and DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='03' 
         and MODEL.SUPPLY_ID=v_supply 
     and DISTRIBUTE.STOR_ID=STORE.STOR_ID 
    GROUP BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID,STORE.STOR_NAME 
       ORDER BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,DISTRIBUTE.STOR_ID,STORE.STOR_NAME; 
 
BEGIN 
 ls_debug := 'Delete from shouru_temp False!'; 
 DELETE shouru_temp where supply_id=v_supply; 
  COMMIT; 
/*调入*/ 
   ls_debug := 'Open C_MOVEIN1 False!'; 
  OPEN C_MOVEIN1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_sin_price := 0; 
      ln_shou_qty := 0; 
      ln_amount := 0; 
 
      ls_debug := 'Fetch C_MOVEIN1 False!'; 
     FETCH C_MOVEIN1 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_sin_price,ln_shou_qty,ln_amount; 
     EXIT WHEN C_MOVEIN1%NOTFOUND; 
 
    ls_debug := 'Insert into shouru_temp False!'; 
    INSERT INTO SHOURU_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,QTY,AMOUNT,TRAN_SITE,SITE_NAME,SUPPLY_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sin_price,ln_shou_qty,ln_amount,ls_tran_site,ls_site_name,v_supply); 
    commit; 
  END LOOP; 
  CLOSE C_MOVEIN1; 
 
   ls_debug := 'Open C_MOVEIN2 False!'; 
  OPEN C_MOVEIN2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_sin_price := 0; 
      ln_shou_qty := 0; 
      ln_amount := 0; 
 
      ls_debug := 'Fetch C_MOVEIN2 False!'; 
     FETCH C_MOVEIN2 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_sin_price,ln_shou_qty,ln_amount; 
     EXIT WHEN C_MOVEIN2%NOTFOUND; 
 
    ls_debug := 'Insert into shouru_temp False!'; 
    INSERT INTO SHOURU_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,QTY,AMOUNT,TRAN_SITE,SITE_NAME,SUPPLY_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sin_price,ln_shou_qty,ln_amount,ls_tran_site,ls_site_name,v_supply); 
    commit; 
  END LOOP; 
  CLOSE C_MOVEIN2; 
 
   ls_debug := 'Open C_MOVEIN3 False!'; 
  OPEN C_MOVEIN3; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_sin_price := 0; 
      ln_shou_qty := 0; 
      ln_amount := 0; 
 
      ls_debug := 'Fetch C_MOVEIN3 False!'; 
     FETCH C_MOVEIN3 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_shou_qty; 
     EXIT WHEN C_MOVEIN3%NOTFOUND; 
 
    ls_debug := 'Insert into shouru_temp False!'; 
    INSERT INTO SHOURU_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,QTY,AMOUNT,TRAN_SITE,SITE_NAME,SUPPLY_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sin_price,ln_shou_qty,ln_amount,ls_tran_site,ls_site_name,v_supply); 
    commit; 
  END LOOP; 
  CLOSE C_MOVEIN3; 
 
/*调出*/ 
   ls_debug := 'Open C_MOVEOUT1 False!'; 
  OPEN C_MOVEOUT1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_sin_price := 0; 
      ln_shou_qty := 0; 
      ln_amount := 0; 
 
      ls_debug := 'Fetch C_MOVEOUT1 False!'; 
     FETCH C_MOVEOUT1 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_sin_price,ln_shou_qty,ln_amount; 
     EXIT WHEN C_MOVEOUT1%NOTFOUND; 
 
    ls_debug := 'Update shouru_temp False!'; 
    Update shouru_temp 
    Set qty=nvl(qty,0)-ln_shou_qty 
    where model_code=ls_model_code and 
        tran_site=ls_tran_site and 
        sin_price=ln_sin_price; 
 
    if SQL%ROWCOUNT = 0 then 
      ls_debug := 'Insert into shouru_temp False!'; 
      INSERT INTO SHOURU_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,QTY,AMOUNT,TRAN_SITE,SITE_NAME,SUPPLY_ID) 
      VALUES (ls_model_code,ls_model_name,ln_sin_price,-ln_shou_qty,ln_amount,ls_tran_site,ls_site_name,v_supply); 
      commit; 
    end if; 
    commit; 
  END LOOP; 
  CLOSE C_MOVEOUT1; 
 
   ls_debug := 'Open C_MOVEOUT2 False!'; 
  OPEN C_MOVEOUT2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_sin_price := 0; 
      ln_shou_qty := 0; 
      ln_amount := 0; 
 
      ls_debug := 'Fetch C_MOVEOUT2 False!'; 
     FETCH C_MOVEOUT2 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_sin_price,ln_shou_qty,ln_amount; 
     EXIT WHEN C_MOVEOUT2%NOTFOUND; 
 
    ls_debug := 'Update shouru_temp False!'; 
    Update shouru_temp 
    Set qty=nvl(qty,0)-ln_shou_qty 
    where model_code=ls_model_code and 
        tran_site=ls_tran_site and 
        sin_price=ln_sin_price; 
 
    if SQL%ROWCOUNT = 0 then 
      ls_debug := 'Insert into shouru_temp False!'; 
      INSERT INTO SHOURU_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,QTY,AMOUNT,TRAN_SITE,SITE_NAME,SUPPLY_ID) 
      VALUES (ls_model_code,ls_model_name,ln_sin_price,-ln_shou_qty,ln_amount,ls_tran_site,ls_site_name,v_supply); 
      commit; 
    end if; 
    commit; 
  END LOOP; 
  CLOSE C_MOVEOUT2; 
 
   ls_debug := 'Open C_MOVEOUT3 False!'; 
  OPEN C_MOVEOUT3; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ls_tran_site := ''; 
      ls_site_name := ''; 
      ln_sin_price := 0; 
      ln_shou_qty := 0; 
      ln_amount := 0; 
 
      ls_debug := 'Fetch C_MOVEOUT3 False!'; 
     FETCH C_MOVEOUT3 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_shou_qty; 
     EXIT WHEN C_MOVEOUT3%NOTFOUND; 
 
    ls_debug := 'Update shouru_temp False!'; 
    Update shouru_temp 
    Set qty=nvl(qty,0)-ln_shou_qty 
    where model_code=ls_model_code and 
        tran_site=ls_tran_site; 
 
    if SQL%ROWCOUNT = 0 then 
      ls_debug := 'Insert into shouru_temp False!'; 
      INSERT INTO SHOURU_TEMP (MODEL_CODE,MODEL_NAME,SIN_PRICE,QTY,AMOUNT,TRAN_SITE,SITE_NAME,SUPPLY_ID) 
      VALUES (ls_model_code,ls_model_name,ln_sin_price,-ln_shou_qty,ln_amount,ls_tran_site,ls_site_name,v_supply); 
      commit; 
    end if; 
    commit; 
  END LOOP; 
  CLOSE C_MOVEOUT3; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
