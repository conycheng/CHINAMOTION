-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 CREATE OR REPLACE PROCEDURE sp_daily_report( 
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
ln_sale_num          NUMBER(7); 
ln_sale_amount       NUMBER(9,2); 
ln_return_num        NUMBER(7); 
ln_return_amount      NUMBER(9,2); 
ln_exchange_num      NUMBER(7); 
ln_exchange_amount    NUMBER(9,2); 
ln_actu_num      NUMBER(7); 
ln_actu_amount     NUMBER(9,2); 
ls_exist_model_name   VARCHAR2(15); 
ls_flag        VARCHAR2(1); 
ln_count       NUMBER(1); 
 
CURSOR C_SALE_REPORT_SITE IS 
       SELECT MODEL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and (RETAIL_TRAN.STOR_ID=v_tran_site or v_tran_site='0') 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY MODEL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY MODEL.MODEL_CODE; 
 
CURSOR C_SALE_REPORT_USER IS 
       SELECT MODEL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and (RETAIL_TRAN.PERS_USERNAME=v_user_id or v_user_id='ALL') 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY MODEL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY MODEL.MODEL_CODE; 
 
CURSOR C_RETURN_REPORT_SITE IS 
       SELECT MODEL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and (RETAIL_TRAN.STOR_ID=v_tran_site or v_tran_site='0') 
         and RETAIL_TRAN.IF_DELETE='3' 
       GROUP BY MODEL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY MODEL.MODEL_CODE; 
 
CURSOR C_RETURN_REPORT_USER IS 
       SELECT MODEL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and (RETAIL_TRAN.PERS_USERNAME=v_user_id or v_user_id='ALL') 
         and RETAIL_TRAN.IF_DELETE='3' 
       GROUP BY MODEL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY MODEL.MODEL_CODE; 
 
CURSOR C_EXCHANGE_REPORT_SITE IS 
       SELECT MODEL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and (RETAIL_TRAN.STOR_ID=v_tran_site or v_tran_site='0') 
         and RETAIL_TRAN.IF_DELETE='4' 
       GROUP BY MODEL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY MODEL.MODEL_CODE; 
 
CURSOR C_EXCHANGE_REPORT_USER IS 
       SELECT MODEL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       --SUM((ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))+NVL(RETAIL_GOODS_DETAIL.EXCHANGE_PRICE,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and (RETAIL_TRAN.PERS_USERNAME=v_user_id or v_user_id='ALL') 
         and RETAIL_TRAN.IF_DELETE='4' 
       GROUP BY MODEL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY MODEL.MODEL_CODE; 
 
CURSOR C_CAL IS 
    SELECT MODEL_CODE,NVL(SALE_NUM,0),NVL(SALE_AMOUNT,0),NVL(RETURN_NUM,0),NVL(RETURN_AMOUNT,0),NVL(EXCHANGE_NUM,0),NVL(EXCHANGE_AMOUNT,0) 
    FROM SALE_REPORT_TEMP 
    WHERE TRAN_SITE=v_tran_site or USER_ID=v_user_id; 
 
BEGIN 
 ls_debug := 'Delete from sale_report_temp False!'; 
 if (v_tran_site = '' or v_tran_site is null) then 
  DELETE from sale_report_temp where user_id = v_user_id; 
 else 
  DELETE from sale_report_temp where tran_site = v_tran_site; 
 end if; 
 COMMIT; 
 
  if (v_tran_site = '' or v_tran_site is null) then  --营业员报表 
   ls_debug := 'Open c_sale_report_user False!'; 
  OPEN c_sale_report_user; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
 
      ls_debug := 'Fetch c_sale_report_user False!'; 
     FETCH c_sale_report_user into ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount; 
     EXIT WHEN c_sale_report_user%NOTFOUND; 
 
    ls_debug := 'Insert into sale_report_temp False!'; 
    INSERT INTO SALE_REPORT_TEMP (MODEL_CODE,MODEL_NAME,SALE_NUM,SALE_AMOUNT,USER_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,v_user_id); 
  END LOOP; 
  CLOSE c_sale_report_user; 
 
   ls_debug := 'Open c_return_report_user False!'; 
  OPEN c_return_report_user; 
  LOOP 
     ls_model_code := ''; 
     ls_model_name := ''; 
      ln_return_num := 0; 
      ln_return_amount := 0; 
 
     ls_debug := 'Fetch c_return_report_user False!'; 
     FETCH c_return_report_user into ls_model_code,ls_model_name,ln_return_num,ln_return_amount; 
     EXIT WHEN c_return_report_user%NOTFOUND; 
 
    ls_debug := 'Select model_code into ls_exist_model_code False!'; 
 
      ls_debug := 'Update sale_report_temp False!'; 
      Update sale_report_temp 
      Set return_num=ln_return_num, 
        return_amount=ln_return_amount 
      where model_code=ls_model_code and 
         user_id=v_user_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into sale_report_temp False!'; 
     INSERT INTO SALE_REPORT_TEMP (MODEL_CODE,MODEL_NAME,RETURN_NUM,RETURN_AMOUNT,USER_ID) 
     VALUES (ls_model_code,ls_model_name,ln_return_num,ln_return_amount,v_user_id); 
    end if; 
 
    commit; 
  END LOOP; 
  CLOSE c_return_report_user; 
 
   ls_debug := 'Open c_exchange_report_user False!'; 
  OPEN c_exchange_report_user; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_exchange_num := 0; 
      ln_exchange_amount := 0; 
 
     ls_debug := 'Fetch c_exchange_report_user False!'; 
     FETCH c_exchange_report_user into ls_model_code,ls_model_name,ln_exchange_num,ln_exchange_amount; 
     EXIT WHEN c_exchange_report_user%NOTFOUND; 
 
     ls_debug := 'Update sale_report_temp False!'; 
     Update sale_report_temp 
     Set exchange_num=ln_exchange_num, 
        exchange_amount=ln_exchange_amount 
     where model_code=ls_model_code and 
        user_id=v_user_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into sale_report_temp False!'; 
     INSERT INTO SALE_REPORT_TEMP (MODEL_CODE,MODEL_NAME,EXCHANGE_NUM,EXCHANGE_AMOUNT,USER_ID) 
     VALUES (ls_model_code,ls_model_name,ln_exchange_num,ln_exchange_amount,v_user_id); 
    end if; 
 
    commit; 
  END LOOP; 
  CLOSE c_exchange_report_user; 
 
 else  --营业点报表 
  ls_debug := 'Open c_sale_report_site False!'; 
  OPEN c_sale_report_site; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
 
     ls_debug := 'Fetch c_sale_report_site False!'; 
     FETCH c_sale_report_site into ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount; 
     EXIT WHEN c_sale_report_site%NOTFOUND; 
 
    ls_debug := 'Insert into sale_report_temp False!'; 
    INSERT INTO SALE_REPORT_TEMP (MODEL_CODE,MODEL_NAME,SALE_NUM,SALE_AMOUNT,TRAN_SITE) 
    VALUES (ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,v_tran_site); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_site; 
 
  ls_debug := 'Open c_return_report_site False!'; 
  OPEN c_return_report_site; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_return_num := 0; 
      ln_return_amount := 0; 
 
     ls_debug := 'Fetch c_return_report_site False!'; 
     FETCH c_return_report_site into ls_model_code,ls_model_name,ln_return_num,ln_return_amount; 
     EXIT WHEN c_return_report_site%NOTFOUND; 
 
     ls_debug := 'Update sale_report_temp False!'; 
     Update sale_report_temp 
     Set return_num=ln_return_num, 
       return_amount=ln_return_amount 
     where model_code=ls_model_code and 
          tran_site=v_tran_site; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into sale_report_temp False!'; 
     INSERT INTO SALE_REPORT_TEMP (MODEL_CODE,MODEL_NAME,RETURN_NUM,RETURN_AMOUNT,TRAN_SITE) 
     VALUES (ls_model_code,ls_model_name,ln_return_num,ln_return_amount,v_tran_site); 
    end if; 
 
    commit; 
  END LOOP; 
  CLOSE c_return_report_site; 
 
   ls_debug := 'Open c_exchange_report_site False!'; 
  OPEN c_exchange_report_site; 
  LOOP 
     ls_model_code := ''; 
     ls_model_name := ''; 
      ln_exchange_num := 0; 
      ln_exchange_amount := 0; 
 
     ls_debug := 'Fetch c_exchange_report_site False!'; 
     FETCH c_exchange_report_site into ls_model_code,ls_model_name,ln_exchange_num,ln_exchange_amount; 
     EXIT WHEN c_exchange_report_site%NOTFOUND; 
 
      ls_debug := 'Update sale_report_temp False!'; 
      Update sale_report_temp 
      Set exchange_num=ln_exchange_num, 
         exchange_amount=ln_exchange_amount 
      where model_code=ls_model_code and 
         tran_site=v_tran_site; 
 
     if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into sale_report_temp False!'; 
     INSERT INTO SALE_REPORT_TEMP (MODEL_CODE,MODEL_NAME,EXCHANGE_NUM,EXCHANGE_AMOUNT,TRAN_SITE) 
     VALUES (ls_model_code,ls_model_name,ln_exchange_num,ln_exchange_amount,v_tran_site); 
    end if; 
 
    commit; 
  END LOOP; 
  CLOSE c_exchange_report_site; 
 
 end if; 
 
 ls_debug := 'Open c_cal False!'; 
 OPEN c_cal; 
 LOOP 
    ls_model_code := ''; 
   ln_sale_num :=0; 
   ln_sale_amount := 0; 
   ln_return_num := 0; 
   ln_return_amount := 0; 
     ln_exchange_num := 0; 
     ln_exchange_amount := 0; 
     ln_actu_num := 0; 
     ln_actu_amount := 0; 
 
    ls_debug := 'Fetch c_cal False!'; 
    FETCH c_cal into ls_model_code,ln_sale_num,ln_sale_amount,ln_return_num,ln_return_amount,ln_exchange_num,ln_exchange_amount; 
    EXIT WHEN c_cal%NOTFOUND; 
 
    ln_actu_num := ln_sale_num + ln_return_num + ln_exchange_num; 
    ln_actu_amount := ln_sale_amount + ln_return_amount + ln_exchange_amount; 
 
    update sale_report_temp 
    set actu_num=ln_actu_num, 
        actu_amount=ln_actu_amount 
    where model_code=ls_model_code and 
        (tran_site=v_tran_site or user_id=v_user_id); 
    commit; 
 
 END LOOP; 
 CLOSE c_cal; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
