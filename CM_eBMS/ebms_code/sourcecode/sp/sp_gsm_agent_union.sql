-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_gsm_agent_union( 
        v_gsm_no        IN      VARCHAR2, 
        v_user_name     IN      VARCHAR2, 
        v_tele          IN      VARCHAR2, 
        v_cert_no       IN      VARCHAR2, 
        v_open_site     IN      VARCHAR2, 
        v_opr           IN      VARCHAR2, 
        v_type          IN      VARCHAR2, 
    ai_respcode   OUT   NUMBER, 
    as_resptext   OUT   VARCHAR2 
) IS 
ls_debug         VARCHAR2(100); 
 
BEGIN 
  if v_type = '1' then      /*Â¼Èë*/ 
   ls_debug := 'Update gsm_num_union False!'; 
    Update gsm_num_union 
    set STATUS='E' 
   where GSM_NO=v_gsm_no; 
 
   ls_debug := 'Insert into gsm_cust_union False!'; 
   INSERT INTO GSM_CUST_UNION (GSM_NO,USER_NAME,TELE,CERT_NO,OPEN_DATE,OPEN_SITE,OPR) 
   VALUES (v_gsm_no,v_user_name,v_tele,v_cert_no,sysdate,v_open_site,v_opr); 
 end if; 
 
 if v_type = '2' then    /*ÐÞ¸Ä*/ 
    ls_debug := 'Update gsm_cust_union False!'; 
    Update gsm_cust_union 
    set USER_NAME=v_user_name, 
        TELE=v_tele, 
        CERT_NO=v_cert_no 
    where GSM_NO=v_gsm_no; 
 end if; 
 
 if v_type = '3' then    /*×÷·Ï*/ 
   ls_debug := 'Update gsm_num_union False!'; 
    Update gsm_num_union 
    set STATUS='A' 
   where GSM_NO=v_gsm_no; 
 
     ls_debug := 'Delete from gsm_cust_union False!'; 
     Delete from gsm_cust_union 
     where GSM_NO=v_gsm_no; 
 end if; 
 
 COMMIT; 
 
  ai_respcode := 0; 
 as_resptext := 'OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END; 
