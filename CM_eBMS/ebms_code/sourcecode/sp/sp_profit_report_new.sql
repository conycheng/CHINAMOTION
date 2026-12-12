-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_profit_report_new( 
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
ln_sale_price         NUMBER(9,2); 
ln_in_price           NUMBER(9,2); 
ln_sale_num          NUMBER(7); 
ln_sale_amount       NUMBER(9,2); 
ln_in_amount         NUMBER(9,2); 
ln_profit_amount     NUMBER(9,2); 
ls_flag        VARCHAR2(1); 
 
CURSOR C_SALE_REPORT_SITE1 IS 
       SELECT MODEL.MODEL_CODE,MODEL.MODEL_NAME, 
       ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)), 
       NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0), 
       SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       (SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))-SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and (MODEL.MODEL_TYPE='03' OR MODEL.MODEL_TYPE='04') 
         and (RETAIL_TRAN.STOR_ID=v_tran_site or v_tran_site='0') 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY MODEL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0) 
       ORDER BY MODEL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0); 
 
CURSOR C_SALE_REPORT_SITE2 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME, 
       ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)), 
       NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0), 
       SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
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
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0) 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0); 
 
CURSOR C_SALE_REPORT_SITE3 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME, 
       ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)), 
       NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0), 
       SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       (SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))-SUM(NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE_IN_DETAIL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='02' 
         and (RETAIL_TRAN.STOR_ID=v_tran_site or v_tran_site='0') 
         and RETAIL_GOODS_DETAIL.STORE_BATCH_CODE=STORE_IN_DETAIL.STORE_BATCH_CODE 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0) 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0); 
 
CURSOR C_SALE_REPORT_USER1 IS 
       SELECT MODEL.MODEL_CODE,MODEL.MODEL_NAME, 
       ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)), 
       NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0), 
       SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       (SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))-SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and (MODEL.MODEL_TYPE='03' OR MODEL.MODEL_TYPE='04') 
         and (RETAIL_TRAN.PERS_USERNAME=v_user_id or v_user_id='ALL') 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY MODEL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0) 
       ORDER BY MODEL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_COST_PRICE,0); 
 
CURSOR C_SALE_REPORT_USER2 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME, 
       ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)), 
       NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0), 
       SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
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
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0) 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0); 
 
CURSOR C_SALE_REPORT_USER3 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME, 
       ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)), 
       NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0), 
       SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       SUM(NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
       (SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))-SUM(NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0)*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0))) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE_IN_DETAIL 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
         and MODEL.MODEL_TYPE='02' 
         and (RETAIL_TRAN.PERS_USERNAME=v_user_id or v_user_id='ALL') 
         and RETAIL_GOODS_DETAIL.STORE_BATCH_CODE=STORE_IN_DETAIL.STORE_BATCH_CODE 
         and (RETAIL_TRAN.IF_DELETE='0' or RETAIL_TRAN.IF_DELETE='3' or RETAIL_TRAN.IF_DELETE='4' or RETAIL_TRAN.IF_DELETE='5' or RETAIL_TRAN.IF_DELETE='6') 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0) 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0)),NVL(STORE_IN_DETAIL.STORE_IN_DET_PRICE,0); 
 
BEGIN 
 ls_debug := 'Delete from profit_report_temp_new False!'; 
 if (v_tran_site = '' or v_tran_site is null) then 
  DELETE from profit_report_temp_new where user_id = v_user_id; 
 else 
  DELETE from profit_report_temp_new where tran_site = v_tran_site; 
 end if; 
 COMMIT; 
 
  if (v_tran_site = '' or v_tran_site is null) then  --营业员报表 
   ls_debug := 'Open c_sale_report_user1 False!'; 
  OPEN c_sale_report_user1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_sale_price := 0; 
     ln_in_price := 0; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
      ln_in_amount := 0; 
      ln_profit_amount := 0; 
 
      ls_debug := 'Fetch c_sale_report_user1 False!'; 
     FETCH c_sale_report_user1 into ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_user1%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP_NEW False!'; 
    INSERT INTO PROFIT_REPORT_TEMP_NEW (MODEL_CODE,MODEL_NAME,SALE_PRICE,IN_PRICE,SALE_NUM,SALE_AMOUNT,IN_AMOUNT,PROFIT_AMOUNT,USER_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount,v_user_id); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_user1; 
 
   ls_debug := 'Open c_sale_report_user2 False!'; 
  OPEN c_sale_report_user2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_sale_price := 0; 
     ln_in_price := 0; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
      ln_in_amount := 0; 
      ln_profit_amount := 0; 
 
      ls_debug := 'Fetch c_sale_report_user2 False!'; 
     FETCH c_sale_report_user2 into ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_user2%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP_NEW False!'; 
    INSERT INTO PROFIT_REPORT_TEMP_NEW (MODEL_CODE,MODEL_NAME,SALE_PRICE,IN_PRICE,SALE_NUM,SALE_AMOUNT,IN_AMOUNT,PROFIT_AMOUNT,USER_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount,v_user_id); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_user2; 
 
   ls_debug := 'Open c_sale_report_user3 False!'; 
  OPEN c_sale_report_user3; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_sale_price := 0; 
     ln_in_price := 0; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
      ln_in_amount := 0; 
      ln_profit_amount := 0; 
 
      ls_debug := 'Fetch c_sale_report_user3 False!'; 
     FETCH c_sale_report_user3 into ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_user3%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP_NEW False!'; 
    INSERT INTO PROFIT_REPORT_TEMP_NEW (MODEL_CODE,MODEL_NAME,SALE_PRICE,IN_PRICE,SALE_NUM,SALE_AMOUNT,IN_AMOUNT,PROFIT_AMOUNT,USER_ID) 
    VALUES (ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount,v_user_id); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_user3; 
 
 else  --营业点报表 
  ls_debug := 'Open c_sale_report_site1 False!'; 
  OPEN c_sale_report_site1; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_sale_price := 0; 
     ln_in_price := 0; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
      ln_in_amount := 0; 
      ln_profit_amount := 0; 
 
      ls_debug := 'Fetch c_sale_report_site1 False!'; 
     FETCH c_sale_report_site1 into ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_site1%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP_NEW False!'; 
    INSERT INTO PROFIT_REPORT_TEMP_NEW (MODEL_CODE,MODEL_NAME,SALE_PRICE,IN_PRICE,SALE_NUM,SALE_AMOUNT,IN_AMOUNT,PROFIT_AMOUNT,TRAN_SITE) 
    VALUES (ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount,v_tran_site); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_site1; 
 
  ls_debug := 'Open c_sale_report_site2 False!'; 
  OPEN c_sale_report_site2; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_sale_price := 0; 
     ln_in_price := 0; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
      ln_in_amount := 0; 
      ln_profit_amount := 0; 
 
      ls_debug := 'Fetch c_sale_report_site2 False!'; 
     FETCH c_sale_report_site2 into ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_site2%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP_NEW False!'; 
    INSERT INTO PROFIT_REPORT_TEMP_NEW (MODEL_CODE,MODEL_NAME,SALE_PRICE,IN_PRICE,SALE_NUM,SALE_AMOUNT,IN_AMOUNT,PROFIT_AMOUNT,TRAN_SITE) 
    VALUES (ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount,v_tran_site); 
    commit; 
  END LOOP; 
  CLOSE c_sale_report_site2; 
 
  ls_debug := 'Open c_sale_report_site3 False!'; 
  OPEN c_sale_report_site3; 
  LOOP 
    ls_model_code := ''; 
     ls_model_name := ''; 
     ln_sale_price := 0; 
     ln_in_price := 0; 
      ln_sale_num := 0; 
      ln_sale_amount := 0; 
      ln_in_amount := 0; 
      ln_profit_amount := 0; 
 
      ls_debug := 'Fetch c_sale_report_site3 False!'; 
     FETCH c_sale_report_site3 into ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount; 
     EXIT WHEN c_sale_report_site3%NOTFOUND; 
 
    ls_debug := 'Insert into PROFIT_REPORT_TEMP_NEW False!'; 
    INSERT INTO PROFIT_REPORT_TEMP_NEW (MODEL_CODE,MODEL_NAME,SALE_PRICE,IN_PRICE,SALE_NUM,SALE_AMOUNT,IN_AMOUNT,PROFIT_AMOUNT,TRAN_SITE) 
    VALUES (ls_model_code,ls_model_name,ln_sale_price,ln_in_price,ln_sale_num,ln_sale_amount,ln_in_amount,ln_profit_amount,v_tran_site); 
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
