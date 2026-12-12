-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_profit_report( 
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
ln_profit_amount     NUMBER(9,2); 
ln_return_num        NUMBER(7); 
ln_return_amount      NUMBER(9,2); 
ln_exchange_num      NUMBER(7); 
ln_exchange_amount    NUMBER(9,2); 
ln_actu_num      NUMBER(7); 
ln_actu_amount     NUMBER(9,2); 
ls_exist_model_name   VARCHAR2(15); 
ls_flag        VARCHAR2(1); 
ln_count       NUMBER(1); 
 
CURSOR C_SALE_REPORT_SITE1 IS 
       SELECT MODEL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       (SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))-SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and (MODEL.MODEL_TYPE='03' OR MODEL.MODEL_TYPE='04') 
         and (RETAIL_TRAN.STOR_ID=v_tran_site or v_tran_site='0') 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY MODEL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY MODEL.MODEL_CODE; 
 
CURSOR C_SALE_REPORT_SITE2 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       (SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))-SUM(NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,GOODS_FIRST,STORE_IN_DETAIL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='01' 
         and (RETAIL_TRAN.STOR_ID=v_tran_site or v_tran_site='0') 
         and RETAIL_GOODS_DETAIL.GOODS_SN=GOODS_FIRST.GOODS_SN 
         and GOODS_FIRST.STORE_BATCH_CODE=STORE_IN_DETAIL.STORE_BATCH_CODE 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE; 
 
CURSOR C_SALE_REPORT_SITE3 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       (SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))-SUM(NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE_IN_DETAIL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='02' 
         and (RETAIL_TRAN.STOR_ID=v_tran_site or v_tran_site='0') 
         and RETAIL_GOODS_DETAIL.STORE_BATCH_CODE=STORE_IN_DETAIL.STORE_BATCH_CODE 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE; 
 
CURSOR C_SALE_REPORT_USER1 IS 
       SELECT MODEL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       (SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))-SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and (MODEL.MODEL_TYPE='03' OR MODEL.MODEL_TYPE='04') 
         and (RETAIL_TRAN.PERS_USERNAME=v_user_id or v_user_id='ALL') 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY MODEL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY MODEL.MODEL_CODE; 
 
CURSOR C_SALE_REPORT_USER2 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       (SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))-SUM(NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,GOODS_FIRST,STORE_IN_DETAIL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='01' 
         and (RETAIL_TRAN.PERS_USERNAME=v_user_id or v_user_id='ALL') 
         and RETAIL_GOODS_DETAIL.GOODS_SN=GOODS_FIRST.GOODS_SN 
         and GOODS_FIRST.STORE_BATCH_CODE=STORE_IN_DETAIL.STORE_BATCH_CODE 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE; 
 
CURSOR C_SALE_REPORT_USER3 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       (SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))-SUM(NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE_IN_DETAIL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='02' 
         and (RETAIL_TRAN.PERS_USERNAME=v_user_id or v_user_id='ALL') 
         and RETAIL_GOODS_DETAIL.STORE_BATCH_CODE=STORE_IN_DETAIL.STORE_BATCH_CODE 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE; 
 
/*========Above program finish the transaction of retail===========*/ 
 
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
    FROM PROFIT_REPORT_TEMP 
    WHERE TRAN_SITE=v_tran_site or USER_ID=v_user_id; 
 
BEGIN 
 ls_debug := 'Delete from profit_report_temp False!'; 
 if (v_tran_site = '' or v_tran_site is null) then 
  DELETE from profit_report_temp where user_id = v_user_id; 
 else 
  DELETE from profit_report_temp where tran_site = v_tran_site; 
 end if; 
 COMMIT; 
 
  if (v_tran_site = '' or v_tran_site is null) then  --营业员报表 
   ls_debug := 'Open c_sale_report_user1 False!'; 
  OPEN c_sale_report_user1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
      ln_profit_amount := 0; 
 
      ls_debug := 'Fetch c_sale_report_user1 False!'; 
     FETCH c_sale_report_user1 into ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_user1%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP False!'; 
    INSERT INTO PROFIT_REPORT_TEMP (MODEL_CODE,MODEL_NAME,SALE_NUM,SALE_AMOUNT,PROFIT_AMOUNT,USER_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount,v_user_id); 
  END LOOP; 
  CLOSE c_sale_report_user1; 
 
   ls_debug := 'Open c_sale_report_user2 False!'; 
  OPEN c_sale_report_user2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
      ln_profit_amount := 0; 
 
      ls_debug := 'Fetch c_sale_report_user2 False!'; 
     FETCH c_sale_report_user2 into ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_user2%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP False!'; 
    INSERT INTO PROFIT_REPORT_TEMP (MODEL_CODE,MODEL_NAME,SALE_NUM,SALE_AMOUNT,PROFIT_AMOUNT,USER_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount,v_user_id); 
  END LOOP; 
  CLOSE c_sale_report_user2; 
 
   ls_debug := 'Open c_sale_report_user3 False!'; 
  OPEN c_sale_report_user3; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
      ln_profit_amount := 0; 
 
      ls_debug := 'Fetch c_sale_report_user3 False!'; 
     FETCH c_sale_report_user3 into ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_user3%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP False!'; 
    INSERT INTO PROFIT_REPORT_TEMP (MODEL_CODE,MODEL_NAME,SALE_NUM,SALE_AMOUNT,PROFIT_AMOUNT,USER_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount,v_user_id); 
  END LOOP; 
  CLOSE c_sale_report_user3; 
 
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
 
      ls_debug := 'Update PROFIT_REPORT_TEMP False!'; 
      Update PROFIT_REPORT_TEMP 
      Set return_num=ln_return_num, 
        return_amount=ln_return_amount 
      where model_code=ls_model_code and 
         user_id=v_user_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into PROFIT_REPORT_TEMP False!'; 
     INSERT INTO PROFIT_REPORT_TEMP (MODEL_CODE,MODEL_NAME,RETURN_NUM,RETURN_AMOUNT,USER_ID) 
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
 
     ls_debug := 'Update PROFIT_REPORT_TEMP False!'; 
     Update PROFIT_REPORT_TEMP 
     Set exchange_num=ln_exchange_num, 
        exchange_amount=ln_exchange_amount 
     where model_code=ls_model_code and 
        user_id=v_user_id; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into PROFIT_REPORT_TEMP False!'; 
     INSERT INTO SALE_REPORT_TEMP (MODEL_CODE,MODEL_NAME,EXCHANGE_NUM,EXCHANGE_AMOUNT,USER_ID) 
     VALUES (ls_model_code,ls_model_name,ln_exchange_num,ln_exchange_amount,v_user_id); 
    end if; 
 
    commit; 
  END LOOP; 
  CLOSE c_exchange_report_user; 
 
 else  --营业点报表 
  ls_debug := 'Open c_sale_report_site1 False!'; 
  OPEN c_sale_report_site1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_profit_amount := 0; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
 
     ls_debug := 'Fetch c_sale_report_site1 False!'; 
     FETCH c_sale_report_site1 into ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_site1%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP False!'; 
    INSERT INTO PROFIT_REPORT_TEMP (MODEL_CODE,MODEL_NAME,SALE_NUM,SALE_AMOUNT,PROFIT_AMOUNT,TRAN_SITE) 
    VALUES (ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount,v_tran_site); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_site1; 
 
  ls_debug := 'Open c_sale_report_site2 False!'; 
  OPEN c_sale_report_site2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_profit_amount := 0; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
 
     ls_debug := 'Fetch c_sale_report_site2 False!'; 
     FETCH c_sale_report_site2 into ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_site2%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP False!'; 
    INSERT INTO PROFIT_REPORT_TEMP (MODEL_CODE,MODEL_NAME,SALE_NUM,SALE_AMOUNT,PROFIT_AMOUNT,TRAN_SITE) 
    VALUES (ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount,v_tran_site); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_site2; 
 
  ls_debug := 'Open c_sale_report_site3 False!'; 
  OPEN c_sale_report_site3; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_profit_amount := 0; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
 
     ls_debug := 'Fetch c_sale_report_site3 False!'; 
     FETCH c_sale_report_site3 into ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_site3%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP False!'; 
    INSERT INTO PROFIT_REPORT_TEMP (MODEL_CODE,MODEL_NAME,SALE_NUM,SALE_AMOUNT,PROFIT_AMOUNT,TRAN_SITE) 
    VALUES (ls_model_code,ls_model_name,ln_sale_num,ln_sale_amount,ln_profit_amount,v_tran_site); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_site3; 
 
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
 
     ls_debug := 'Update PROFIT_REPORT_TEMP False!'; 
     Update PROFIT_REPORT_TEMP 
     Set return_num=ln_return_num, 
       return_amount=ln_return_amount 
     where model_code=ls_model_code and 
          tran_site=v_tran_site; 
 
    if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into PROFIT_REPORT_TEMP False!'; 
     INSERT INTO PROFIT_REPORT_TEMP (MODEL_CODE,MODEL_NAME,RETURN_NUM,RETURN_AMOUNT,TRAN_SITE) 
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
 
      ls_debug := 'Update PROFIT_REPORT_TEMP False!'; 
      Update PROFIT_REPORT_TEMP 
      Set exchange_num=ln_exchange_num, 
         exchange_amount=ln_exchange_amount 
      where model_code=ls_model_code and 
         tran_site=v_tran_site; 
 
     if SQL%ROWCOUNT = 0 then 
     ls_debug := 'Insert into PROFIT_REPORT_TEMP False!'; 
     INSERT INTO PROFIT_REPORT_TEMP (MODEL_CODE,MODEL_NAME,EXCHANGE_NUM,EXCHANGE_AMOUNT,TRAN_SITE) 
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
 
    update PROFIT_REPORT_TEMP 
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
