-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE       "SP_INS_STORE_H"   
is 
begin 
  insert into store_sum_history 
  select  MODEL_CODE,STOR_ID,sysdate, 
          STORE_SUM,ONROAD_SUM,ONREPAIR_SUM, 
          RED_SUM,BAD_SUM,BAK_SUM,BAK_OUT_SUM 
  from store_sum; 
  commit; 
   
/*  insert into goods_first_history 
  select GOODS_INNER_CODE,MODEL_CODE,STOR_ID, 
         STORE_BATCH_CODE,GOODS_SN,GOODS_STATUS, 
         GOODS_DESC,GOODS_IF_BAK,BAK_MAC_SN, 
         STOR_REC_NO,sysdate 
  from goods_first; 
  commit; 
          
  insert into  stock_second_history 
  select  STORE_BATCH_CODE,STOR_ID, 
          BATCH_SUM,sysdate 
  from stock_sum_second; 
  commit;*/ 
  exception 
   when others then 
     rollback; 
end; 
 
