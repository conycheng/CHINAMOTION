-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_gsm_agent( 
        v_b_date        IN      VARCHAR2, 
        v_e_date        IN      VARCHAR2, 
        v_opr      IN      VARCHAR2, 
    ai_respcode   OUT   NUMBER, 
    as_resptext   OUT   VARCHAR2 
) IS 
ls_debug       VARCHAR2(100); 
ls_model_code     VARCHAR2(15); 
ls_model_name        VARCHAR2(40); 
ls_old_site           VARCHAR2(3); 
ls_tran_site     VARCHAR2(10); 
ls_site_name     VARCHAR2(40); 
ln_qty        NUMBER(7); 
ln_amount       NUMBER(9,2); 
 
CURSOR C_GSM_AGENT1 IS 
       SELECT OPEN_SITE,COUNT(*),SUM(NVL(ALL_AMOUNT,0)) 
       FROM GSM_AGENT_CUST@GZBMS 
       WHERE OPEN_DATE>to_date(v_b_date,'yyyy-mm-dd') 
         and OPEN_DATE<to_date(v_e_date,'yyyy-mm-dd')+1 
       GROUP BY OPEN_SITE 
       ORDER BY OPEN_SITE; 
 
CURSOR C_GSM_AGENT2 IS 
       SELECT RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME, 
        SUM(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)), 
        SUM(ABS(NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_MONEY,0))*NVL(RETAIL_GOODS_DETAIL.RETAIL_GOODS_DET_SUM,0)) 
       FROM RETAIL_TRAN,RETAIL_GOODS_DETAIL,MODEL,STORE 
       WHERE RETAIL_TRAN.RETAIL_TRAN_TIME>to_date(v_b_date,'yyyy-mm-dd') 
         and RETAIL_TRAN.RETAIL_TRAN_TIME<to_date(v_e_date,'yyyy-mm-dd')+1 
         and RETAIL_TRAN.RETAIL_TRAN_SN=RETAIL_GOODS_DETAIL.RETAIL_TRAN_SN 
         and ((RETAIL_GOODS_DETAIL.MODEL_CODE IN ('DMVRS0001YT0','DMVRST150YT0','DMVRR0001LT0')) OR (RETAIL_GOODS_DETAIL.MODEL_CODE LIKE 'DMVRWD%')) 
         and RETAIL_TRAN.STOR_ID=STORE.STOR_ID 
         and RETAIL_GOODS_DETAIL.MODEL_CODE=MODEL.MODEL_CODE 
       GROUP BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME 
       ORDER BY RETAIL_GOODS_DETAIL.MODEL_CODE,MODEL.MODEL_NAME,RETAIL_TRAN.STOR_ID,STORE.STOR_NAME; 
 
CURSOR C_GSM_AGENT3 IS 
     SELECT GT.TRAN_SITE,COUNT(GT.GSM_TRAN_ID),SUM(AMOUNT) 
     FROM GSM_TRAN@GZBMS GT,DEBIT_NOTE@GZBMS D 
     WHERE GT.TRAN_DATE >= to_date(v_b_date,'yyyy.mm.dd') and 
           GT.TRAN_DATE < to_date(v_e_date,'yyyy.mm.dd')+1 and 
           TRAN_TYPE = '12' and 
           GT.DEBIT_ID = D.DEBIT_ID and 
           GT.TRAN_SITE NOT IN ('999','YDD') 
     GROUP BY GT.TRAN_SITE 
     ORDER BY GT.TRAN_SITE; 
 
BEGIN 
 ls_debug := 'Delete from gsm_agent_temp False!'; 
 DELETE gsm_agent_temp where opr=v_opr; 
 COMMIT; 
 
 ls_debug := 'Open c_gsm_agent1 False!'; 
 OPEN c_gsm_agent1; 
 LOOP 
   ls_model_code := '139000'; 
   ls_model_name := '代理省移动放号'; 
  ls_tran_site := ''; 
  ls_site_name := ''; 
  ln_qty := 0; 
  ln_amount := 0; 
 
   ls_debug := 'Fetch c_gsm_agent1 False!'; 
   FETCH c_gsm_agent1 into ls_old_site,ln_qty,ln_amount; 
   EXIT WHEN c_gsm_agent1%NOTFOUND; 
 
  begin 
    select new_site into ls_tran_site 
    from site_contrast 
    where old_site = ls_old_site; 
  exception when others then 
    ls_tran_site := 'OTHER'; 
  end; 
 
  if ls_tran_site = 'OTHER' then 
     ls_site_name := '代销点'; 
  else 
   begin 
     select stor_name into ls_site_name 
     from store 
     where stor_id = ls_tran_site; 
   exception when others then 
     ls_site_name := ''; 
   end; 
  end if ; 
 
   ls_debug := 'Update gsm_agent_temp False!'; 
   Update gsm_agent_temp 
   Set qty=nvl(qty,0)+ln_qty, 
     amount=nvl(amount,0)+ln_amount 
   where model_code=ls_model_code and 
       tran_site=ls_tran_site and 
       opr=v_opr; 
 
   if SQL%ROWCOUNT = 0 then 
   ls_debug := 'Insert into gsm_agent_temp False-1!'; 
   INSERT INTO GSM_AGENT_TEMP VALUES ( 
    ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty,ln_amount,v_opr 
    ); 
   commit; 
  end if; 
 END LOOP; 
 CLOSE c_gsm_agent1; 
 
 ls_debug := 'Open c_gsm_agent2 False!'; 
 OPEN c_gsm_agent2; 
 LOOP 
  ls_model_code := ''; 
  ls_model_name := ''; 
  ls_tran_site := ''; 
  ls_site_name := ''; 
  ln_qty := 0; 
  ln_amount := 0; 
 
   ls_debug := 'Fetch c_gsm_agent2 False!'; 
   FETCH c_gsm_agent2 into ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty,ln_amount; 
   EXIT WHEN c_gsm_agent2%NOTFOUND; 
 
  ls_debug := 'Insert into gsm_agent_temp False-2!'; 
  INSERT INTO GSM_AGENT_TEMP VALUES ( 
   ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty,ln_amount,v_opr 
   ); 
  commit; 
 END LOOP; 
 CLOSE c_gsm_agent2; 
 
 ls_debug := 'Open c_gsm_agent3 False!'; 
 OPEN c_gsm_agent3; 
 LOOP 
   ls_model_code := '138000'; 
   ls_model_name := '润迅自营手机放号'; 
  ls_tran_site := ''; 
  ls_site_name := ''; 
  ln_qty := 0; 
  ln_amount := 0; 
 
   ls_debug := 'Fetch c_gsm_agent3 False!'; 
   FETCH c_gsm_agent3 into ls_old_site,ln_qty,ln_amount; 
   EXIT WHEN c_gsm_agent3%NOTFOUND; 
 
  begin 
    select new_site into ls_tran_site 
    from site_contrast 
    where old_site = ls_old_site; 
  exception when others then 
    ls_tran_site := 'OTHER'; 
  end; 
 
  if ls_tran_site = 'OTHER' then 
     ls_site_name := '代销点'; 
  else 
   begin 
     select stor_name into ls_site_name 
     from store 
     where stor_id = ls_tran_site; 
   exception when others then 
     ls_site_name := ''; 
   end; 
  end if ; 
 
   ls_debug := 'Update gsm_agent_temp False!'; 
   Update gsm_agent_temp 
   Set qty=nvl(qty,0)+ln_qty, 
     amount=nvl(amount,0)+ln_amount 
   where model_code=ls_model_code and 
       tran_site=ls_tran_site and 
       opr=v_opr; 
 
   if SQL%ROWCOUNT = 0 then 
   ls_debug := 'Insert into gsm_agent_temp False-3!'; 
   INSERT INTO GSM_AGENT_TEMP VALUES ( 
    ls_model_code,ls_model_name,ls_tran_site,ls_site_name,ln_qty,ln_amount,v_opr 
    ); 
   commit; 
  end if; 
 END LOOP; 
 CLOSE c_gsm_agent3; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
