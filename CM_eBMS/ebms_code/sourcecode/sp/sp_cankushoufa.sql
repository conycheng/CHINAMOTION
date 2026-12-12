-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
CREATE OR REPLACE PROCEDURE sp_cankushoufa( 
        v_b_date        IN      VARCHAR2, 
        v_e_date        IN      VARCHAR2, 
    ai_respcode   OUT   NUMBER, 
    as_resptext   OUT   VARCHAR2 
) IS 
ls_debug         VARCHAR2(100); 
ls_model_code     VARCHAR2(15); 
ls_model_name        VARCHAR2(40); 
ln_instore_qty       NUMBER(7); 
ln_returnfactory_qty   NUMBER(7); 
ln_moveout_qty       NUMBER(7); 
ln_movein_qty        NUMBER(7); 
ls_supply_id     VARCHAR2(10); 
ls_supply_name     VARCHAR2(50); 
 
/*入库数--采购入库的数量*/ 
CURSOR C_INSTORE1 IS 
   SELECT STORE_IN_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID, 
   SUPPLIER.SUPPLY_NAME,COUNT(GOODS_FIRST.GOODS_SN) 
   FROM STORE_IN_REC,STORE_IN_DETAIL,GOODS_FIRST,MODEL,V_ALL_SUPPLY,SUPPLIER 
   WHERE STORE_IN_REC.STOR_REC_TIME>to_date(v_b_date,'yyyy-mm-dd') 
     and STORE_IN_REC.STOR_REC_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
     and STORE_IN_REC.STOR_ID='C001' 
     and STORE_IN_REC.IF_DELETE='0' 
     and STORE_IN_REC.STOR_REC_NO=STORE_IN_DETAIL.STOR_REC_NO 
    and STORE_IN_DETAIL.STORE_BATCH_CODE=GOODS_FIRST.STORE_BATCH_CODE 
    and GOODS_FIRST.GOODS_SN=V_ALL_SUPPLY.CODE 
    and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
      and STORE_IN_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
    GROUP BY STORE_IN_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
    ORDER BY STORE_IN_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
CURSOR C_INSTORE2 IS 
   SELECT STORE_IN_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID, 
   SUPPLIER.SUPPLY_NAME,SUM(STORE_IN_DETAIL.STORE_IN_DET_COUNT) 
   FROM STORE_IN_REC,STORE_IN_DETAIL,MODEL,V_ALL_SUPPLY,SUPPLIER 
   WHERE STORE_IN_REC.STOR_REC_TIME>to_date(v_b_date,'yyyy-mm-dd') 
     and STORE_IN_REC.STOR_REC_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
     and STORE_IN_REC.STOR_ID='C001' 
     and STORE_IN_REC.IF_DELETE='0' 
     and STORE_IN_REC.STOR_REC_NO=STORE_IN_DETAIL.STOR_REC_NO 
    and STORE_IN_DETAIL.STORE_BATCH_CODE=V_ALL_SUPPLY.CODE 
    and V_ALL_SUPPLY.MODEL_TYPE='02' 
    and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
    and STORE_IN_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
    GROUP BY STORE_IN_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
    ORDER BY STORE_IN_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
CURSOR C_INSTORE3 IS 
   SELECT STORE_IN_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,MODEL.SUPPLY_ID, 
   SUPPLIER.SUPPLY_NAME,SUM(STORE_IN_DETAIL.STORE_IN_DET_COUNT) 
   FROM STORE_IN_REC,STORE_IN_DETAIL,MODEL,SUPPLIER 
   WHERE STORE_IN_REC.STOR_REC_TIME>to_date(v_b_date,'yyyy-mm-dd') 
     and STORE_IN_REC.STOR_REC_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
     and STORE_IN_REC.STOR_ID='C001' 
     and STORE_IN_REC.IF_DELETE='0' 
     and STORE_IN_REC.STOR_REC_NO=STORE_IN_DETAIL.STOR_REC_NO 
    and STORE_IN_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
    and MODEL.MODEL_TYPE='03' 
    and MODEL.SUPPLY_ID=SUPPLIER.SUPPLY_ID(+) 
    GROUP BY STORE_IN_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,MODEL.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
    ORDER BY STORE_IN_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,MODEL.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
/*退厂数--退回原厂数量*/ 
CURSOR C_RETURNFACTORY1 IS 
   SELECT STORE_RETURN_DET.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID, 
   SUPPLIER.SUPPLY_NAME,SUM(STORE_RETURN_DET.RETURN_GOODS_COUNT) 
   FROM STORE_RETURN,STORE_RETURN_DET,MODEL,V_ALL_SUPPLY,SUPPLIER 
   WHERE STORE_RETURN.RETURN_DATE>to_date(v_b_date,'yyyy-mm-dd') 
     and STORE_RETURN.RETURN_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
     and STORE_RETURN.STOR_ID='C001' 
     and STORE_RETURN.IF_DELETE='0' 
     and STORE_RETURN.RETURN_SN=STORE_RETURN_DET.RETURN_SN 
     and STORE_RETURN_DET.GOODS_SN=V_ALL_SUPPLY.CODE 
     and V_ALL_SUPPLY.MODEL_TYPE='01' 
     and STORE_RETURN_DET.MODEL_CODE=MODEL.MODEL_CODE 
     and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
    GROUP BY STORE_RETURN_DET.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
    ORDER BY STORE_RETURN_DET.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
CURSOR C_RETURNFACTORY2 IS 
   SELECT STORE_RETURN_DET.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID, 
   SUPPLIER.SUPPLY_NAME,SUM(STORE_RETURN_DET.RETURN_GOODS_COUNT) 
   FROM STORE_RETURN,STORE_RETURN_DET,MODEL,V_ALL_SUPPLY,SUPPLIER 
   WHERE STORE_RETURN.RETURN_DATE>to_date(v_b_date,'yyyy-mm-dd') 
     and STORE_RETURN.RETURN_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
     and STORE_RETURN.STOR_ID='C001' 
     and STORE_RETURN.IF_DELETE='0' 
     and STORE_RETURN.RETURN_SN=STORE_RETURN_DET.RETURN_SN 
     and STORE_RETURN_DET.STORE_BATCH_CODE=V_ALL_SUPPLY.CODE 
     and V_ALL_SUPPLY.MODEL_TYPE='02' 
     and STORE_RETURN_DET.MODEL_CODE=MODEL.MODEL_CODE 
     and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
    GROUP BY STORE_RETURN_DET.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
    ORDER BY STORE_RETURN_DET.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
CURSOR C_RETURNFACTORY3 IS 
   SELECT STORE_RETURN_DET.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID, 
   SUPPLIER.SUPPLY_NAME,SUM(STORE_RETURN_DET.RETURN_GOODS_COUNT) 
   FROM STORE_RETURN,STORE_RETURN_DET,MODEL,V_ALL_SUPPLY,SUPPLIER 
   WHERE STORE_RETURN.RETURN_DATE>to_date(v_b_date,'yyyy-mm-dd') 
     and STORE_RETURN.RETURN_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
     and STORE_RETURN.STOR_ID='C001' 
     and STORE_RETURN.IF_DELETE='0' 
     and STORE_RETURN.RETURN_SN=STORE_RETURN_DET.RETURN_SN 
     and STORE_RETURN_DET.MODEL_CODE=V_ALL_SUPPLY.MODEL_CODE 
     and V_ALL_SUPPLY.MODEL_TYPE='03' 
     and STORE_RETURN_DET.MODEL_CODE=MODEL.MODEL_CODE 
     and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID(+) 
    GROUP BY STORE_RETURN_DET.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
    ORDER BY STORE_RETURN_DET.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
/*调出数--调到其它点的数量*/ 
CURSOR C_MOVEOUT1 IS 
       SELECT DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID, 
       SUPPLIER.SUPPLY_NAME,COUNT(DISTRIBUTE_GOODS_DET.GOODS_SN) 
       FROM DISTRIBUTE,DISTRIBUTE_GOODS_DET,DISTRIBUTE_DETAIL,MODEL,V_ALL_SUPPLY,SUPPLIER 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.STOR_ID='C001' 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_DETAIL.DIST_NO 
         and (DISTRIBUTE_DETAIL.DIST_NO=DISTRIBUTE_GOODS_DET.DIST_NO and DISTRIBUTE_DETAIL.DIST_DET_SN=DISTRIBUTE_GOODS_DET.DIST_DET_SN) 
         and DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='01' 
     and DISTRIBUTE_GOODS_DET.GOODS_SN=V_ALL_SUPPLY.CODE 
     and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
    GROUP BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
       ORDER BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
CURSOR C_MOVEOUT2 IS 
       SELECT DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID, 
       SUPPLIER.SUPPLY_NAME,SUM(DISTRIBUTE_DETAIL.DIST_DET_SUM) 
       FROM DISTRIBUTE,DISTRIBUTE_DETAIL,MODEL,V_ALL_SUPPLY,SUPPLIER 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.STOR_ID='C001' 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_DETAIL.DIST_NO 
         and DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='02' 
     and DISTRIBUTE_DETAIL.STORE_BATCH_CODE=V_ALL_SUPPLY.CODE 
     and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
    GROUP BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
       ORDER BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
CURSOR C_MOVEOUT3 IS 
       SELECT DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID, 
       SUPPLIER.SUPPLY_NAME,SUM(DISTRIBUTE_DETAIL.DIST_DET_SUM) 
       FROM DISTRIBUTE,DISTRIBUTE_DETAIL,MODEL,V_ALL_SUPPLY,SUPPLIER 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.STOR_ID='C001' 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_DETAIL.DIST_NO 
         and DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='03' 
     and DISTRIBUTE_DETAIL.MODEL_CODE=V_ALL_SUPPLY.MODEL_CODE 
     and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID(+) 
    GROUP BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
       ORDER BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
/*调入数--从其它点调入的数量*/ 
CURSOR C_MOVEIN1 IS 
       SELECT DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID, 
       SUPPLIER.SUPPLY_NAME,COUNT(DISTRIBUTE_GOODS_DET.GOODS_SN) 
       FROM DISTRIBUTE,DISTRIBUTE_GOODS_DET,DISTRIBUTE_DETAIL,MODEL,V_ALL_SUPPLY,SUPPLIER 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.STO_STOR_ID='C001' 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_DETAIL.DIST_NO 
         and (DISTRIBUTE_DETAIL.DIST_NO=DISTRIBUTE_GOODS_DET.DIST_NO and DISTRIBUTE_DETAIL.DIST_DET_SN=DISTRIBUTE_GOODS_DET.DIST_DET_SN) 
         and DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='01' 
     and DISTRIBUTE_GOODS_DET.GOODS_SN=V_ALL_SUPPLY.CODE 
     and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
    GROUP BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
       ORDER BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
CURSOR C_MOVEIN2 IS 
       SELECT DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID, 
       SUPPLIER.SUPPLY_NAME,SUM(DISTRIBUTE_DETAIL.DIST_DET_SUM) 
       FROM DISTRIBUTE,DISTRIBUTE_DETAIL,MODEL,V_ALL_SUPPLY,SUPPLIER 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.STO_STOR_ID='C001' 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_DETAIL.DIST_NO 
         and DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='02' 
     and DISTRIBUTE_DETAIL.STORE_BATCH_CODE=V_ALL_SUPPLY.CODE 
     and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID 
    GROUP BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
       ORDER BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
CURSOR C_MOVEIN3 IS 
       SELECT DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID, 
       SUPPLIER.SUPPLY_NAME,SUM(DISTRIBUTE_DETAIL.DIST_DET_SUM) 
       FROM DISTRIBUTE,DISTRIBUTE_DETAIL,MODEL,V_ALL_SUPPLY,SUPPLIER 
       WHERE DISTRIBUTE.DIST_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and DISTRIBUTE.DIST_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
         and DISTRIBUTE.STO_STOR_ID='C001' 
         and DISTRIBUTE.IF_DELETE='0' 
         and DISTRIBUTE.DIST_ROAD_FLAG='0' 
         and DISTRIBUTE.DIST_NO=DISTRIBUTE_DETAIL.DIST_NO 
         and DISTRIBUTE_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='03' 
     and DISTRIBUTE_DETAIL.MODEL_CODE=V_ALL_SUPPLY.MODEL_CODE 
     and V_ALL_SUPPLY.SUPPLY_ID=SUPPLIER.SUPPLY_ID(+) 
    GROUP BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME 
       ORDER BY DISTRIBUTE_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,V_ALL_SUPPLY.SUPPLY_ID,SUPPLIER.SUPPLY_NAME; 
 
BEGIN 
 ls_debug := 'Delete from cankushoufa_temp False!'; 
  DELETE CANKUSHOUFA_TEMP; 
  COMMIT; 
/*入库*/ 
   ls_debug := 'Open C_INSTORE1 False!'; 
  OPEN C_INSTORE1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_instore_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_INSTORE1 False!'; 
     FETCH C_INSTORE1 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_instore_qty; 
     EXIT WHEN C_INSTORE1%NOTFOUND; 
 
    ls_debug := 'Insert into cankushoufa_temp False!'; 
    INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,INSTORE_QTY,SUPPLY_ID,SUPPLY_NAME) 
    VALUES (ls_model_code,ls_model_name,ln_instore_qty,ls_supply_id,ls_supply_name); 
    commit; 
  END LOOP; 
  CLOSE C_INSTORE1; 
 
   ls_debug := 'Open C_INSTORE2 False!'; 
  OPEN C_INSTORE2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_instore_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_INSTORE2 False!'; 
     FETCH C_INSTORE2 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_instore_qty; 
     EXIT WHEN C_INSTORE2%NOTFOUND; 
 
    ls_debug := 'Insert into cankushoufa_temp False!'; 
    INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,INSTORE_QTY,SUPPLY_ID,SUPPLY_NAME) 
    VALUES (ls_model_code,ls_model_name,ln_instore_qty,ls_supply_id,ls_supply_name); 
    commit; 
  END LOOP; 
  CLOSE C_INSTORE2; 
 
   ls_debug := 'Open C_INSTORE3 False!'; 
  OPEN C_INSTORE3; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_instore_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_INSTORE3 False!'; 
     FETCH C_INSTORE3 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_instore_qty; 
     EXIT WHEN C_INSTORE3%NOTFOUND; 
 
    ls_debug := 'Insert into cankushoufa_temp False!'; 
    INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,INSTORE_QTY,SUPPLY_ID,SUPPLY_NAME) 
    VALUES (ls_model_code,ls_model_name,ln_instore_qty,ls_supply_id,ls_supply_name); 
    commit; 
  END LOOP; 
  CLOSE C_INSTORE3; 
/*退厂*/ 
   ls_debug := 'Open C_RETURNFACTORY1 False!'; 
  OPEN C_RETURNFACTORY1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_returnfactory_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_RETURNFACTORY1 False!'; 
     FETCH C_RETURNFACTORY1 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_returnfactory_qty; 
     EXIT WHEN C_RETURNFACTORY1%NOTFOUND; 
 
    ls_debug := 'Update cankushoufa_temp False!'; 
    Update cankushoufa_temp 
    Set returnfactory_qty=nvl(returnfactory_qty,0)+ln_returnfactory_qty 
    where model_code=ls_model_code 
          and supply_id=ls_supply_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into cankushoufa_temp False!'; 
     INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,RETURNFACTORY_QTY,SUPPLY_ID,SUPPLY_NAME) 
     VALUES (ls_model_code,ls_model_name,ln_returnfactory_qty,ls_supply_id,ls_supply_name); 
     commit; 
    end if; 
    commit; 
  END LOOP; 
  CLOSE C_RETURNFACTORY1; 
 
   ls_debug := 'Open C_RETURNFACTORY2 False!'; 
  OPEN C_RETURNFACTORY2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_returnfactory_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_RETURNFACTORY2 False!'; 
     FETCH C_RETURNFACTORY2 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_returnfactory_qty; 
     EXIT WHEN C_RETURNFACTORY2%NOTFOUND; 
 
    ls_debug := 'Update cankushoufa_temp False!'; 
    Update cankushoufa_temp 
    Set returnfactory_qty=nvl(returnfactory_qty,0)+ln_returnfactory_qty 
    where model_code=ls_model_code 
          and supply_id=ls_supply_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into cankushoufa_temp False!'; 
     INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,RETURNFACTORY_QTY,SUPPLY_ID,SUPPLY_NAME) 
     VALUES (ls_model_code,ls_model_name,ln_returnfactory_qty,ls_supply_id,ls_supply_name); 
     commit; 
    end if; 
    commit; 
  END LOOP; 
  CLOSE C_RETURNFACTORY2; 
 
   ls_debug := 'Open C_RETURNFACTORY3 False!'; 
  OPEN C_RETURNFACTORY3; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_returnfactory_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_RETURNFACTORY3 False!'; 
     FETCH C_RETURNFACTORY3 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_returnfactory_qty; 
     EXIT WHEN C_RETURNFACTORY3%NOTFOUND; 
 
    ls_debug := 'Update cankushoufa_temp False!'; 
    Update cankushoufa_temp 
    Set returnfactory_qty=nvl(returnfactory_qty,0)+ln_returnfactory_qty 
    where model_code=ls_model_code 
          and supply_id=ls_supply_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into cankushoufa_temp False!'; 
     INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,RETURNFACTORY_QTY,SUPPLY_ID,SUPPLY_NAME) 
     VALUES (ls_model_code,ls_model_name,ln_returnfactory_qty,ls_supply_id,ls_supply_name); 
     commit; 
    end if; 
    commit; 
  END LOOP; 
  CLOSE C_RETURNFACTORY3; 
 
/*调出*/ 
   ls_debug := 'Open C_MOVEOUT1 False!'; 
  OPEN C_MOVEOUT1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_moveout_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_MOVEOUT1 False!'; 
     FETCH C_MOVEOUT1 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_moveout_qty; 
     EXIT WHEN C_MOVEOUT1%NOTFOUND; 
 
    ls_debug := 'Update cankushoufa_temp False!'; 
    Update cankushoufa_temp 
    Set moveout_qty=nvl(moveout_qty,0)+ln_moveout_qty 
    where model_code=ls_model_code 
          and supply_id=ls_supply_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into cankushoufa_temp False!'; 
     INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,MOVEOUT_QTY,SUPPLY_ID,SUPPLY_NAME) 
     VALUES (ls_model_code,ls_model_name,ln_moveout_qty,ls_supply_id,ls_supply_name); 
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
      ln_moveout_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_MOVEOUT2 False!'; 
     FETCH C_MOVEOUT2 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_moveout_qty; 
     EXIT WHEN C_MOVEOUT2%NOTFOUND; 
 
    ls_debug := 'Update cankushoufa_temp False!'; 
    Update cankushoufa_temp 
    Set moveout_qty=nvl(moveout_qty,0)+ln_moveout_qty 
    where model_code=ls_model_code 
          and supply_id=ls_supply_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into cankushoufa_temp False!'; 
     INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,MOVEOUT_QTY,SUPPLY_ID,SUPPLY_NAME) 
     VALUES (ls_model_code,ls_model_name,ln_moveout_qty,ls_supply_id,ls_supply_name); 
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
      ln_moveout_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_MOVEOUT3 False!'; 
     FETCH C_MOVEOUT3 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_moveout_qty; 
     EXIT WHEN C_MOVEOUT3%NOTFOUND; 
 
    ls_debug := 'Update cankushoufa_temp False!'; 
    Update cankushoufa_temp 
    Set moveout_qty=nvl(moveout_qty,0)+ln_moveout_qty 
    where model_code=ls_model_code 
          and supply_id=ls_supply_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into cankushoufa_temp False!'; 
     INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,MOVEOUT_QTY,SUPPLY_ID,SUPPLY_NAME) 
     VALUES (ls_model_code,ls_model_name,ln_moveout_qty,ls_supply_id,ls_supply_name); 
     commit; 
    end if; 
    commit; 
  END LOOP; 
  CLOSE C_MOVEOUT3; 
 
/*自营业点退入*/ 
   ls_debug := 'Open C_MOVEIN1 False!'; 
  OPEN C_MOVEIN1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_movein_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_MOVEIN1 False!'; 
     FETCH C_MOVEIN1 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_movein_qty; 
     EXIT WHEN C_MOVEIN1%NOTFOUND; 
 
    ls_debug := 'Update cankushoufa_temp False!'; 
    Update cankushoufa_temp 
    Set movein_qty=nvl(movein_qty,0)+ln_movein_qty 
    where model_code=ls_model_code 
          and supply_id=ls_supply_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into cankushoufa_temp False!'; 
     INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,MOVEIN_QTY,SUPPLY_ID,SUPPLY_NAME) 
     VALUES (ls_model_code,ls_model_name,ln_movein_qty,ls_supply_id,ls_supply_name); 
     commit; 
    end if; 
    commit; 
  END LOOP; 
  CLOSE C_MOVEIN1; 
 
   ls_debug := 'Open C_MOVEIN2 False!'; 
  OPEN C_MOVEIN2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_movein_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_MOVEIN2 False!'; 
     FETCH C_MOVEIN2 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_movein_qty; 
     EXIT WHEN C_MOVEIN2%NOTFOUND; 
 
    ls_debug := 'Update cankushoufa_temp False!'; 
    Update cankushoufa_temp 
    Set movein_qty=nvl(movein_qty,0)+ln_movein_qty 
    where model_code=ls_model_code 
          and supply_id=ls_supply_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into cankushoufa_temp False!'; 
     INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,MOVEIN_QTY,SUPPLY_ID,SUPPLY_NAME) 
     VALUES (ls_model_code,ls_model_name,ln_movein_qty,ls_supply_id,ls_supply_name); 
     commit; 
    end if; 
    commit; 
  END LOOP; 
  CLOSE C_MOVEIN2; 
 
   ls_debug := 'Open C_MOVEIN3 False!'; 
  OPEN C_MOVEIN3; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_movein_qty := 0; 
      ls_supply_id := ''; 
      ls_supply_name := ''; 
 
      ls_debug := 'Fetch C_MOVEIN3 False!'; 
     FETCH C_MOVEIN3 into ls_model_code,ls_model_name,ls_supply_id,ls_supply_name,ln_movein_qty; 
     EXIT WHEN C_MOVEIN3%NOTFOUND; 
 
    ls_debug := 'Update cankushoufa_temp False!'; 
    Update cankushoufa_temp 
    Set movein_qty=nvl(movein_qty,0)+ln_movein_qty 
    where model_code=ls_model_code 
          and supply_id=ls_supply_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into cankushoufa_temp False!'; 
     INSERT INTO CANKUSHOUFA_TEMP (MODEL_CODE,MODEL_NAME,MOVEIN_QTY,SUPPLY_ID,SUPPLY_NAME) 
     VALUES (ls_model_code,ls_model_name,ln_movein_qty,ls_supply_id,ls_supply_name); 
     commit; 
    end if; 
    commit; 
  END LOOP; 
  CLOSE C_MOVEIN3; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
