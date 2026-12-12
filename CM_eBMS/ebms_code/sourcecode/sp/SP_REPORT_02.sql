-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace  PROCEDURE SP_REPORT_02 
(     SUPPLYID       VARCHAR2, 
      B_DATE          IN  varchar2, 
      E_DATE          IN  varchar2 
) IS 
  bdate date; 
  edate date; 
 
BEGIN 
 bdate := to_date(b_date,'yyyy-mm-dd'); 
 edate := to_date(e_date,'yyyy-mm-dd'); 
 DELETE FROM REPORT_02 
 where report_type = '02'; 
 INSERT INTO REPORT_02 
 (stor_id,model_code,goods_unitprice,supply_id,begin_date, 
  end_date,report_type,quantity) 
 select b.stor_id,a.model_code,(a.RETAIL_GOODS_DET_MONEY+a.EXCHANGE_PRICE), 
        supplyid,bdate,edate,'02',sum(a.RETAIL_GOODS_DET_SUM) 
 from retail_goods_detail a,retail_tran b 
 where 
       trunc(b.RETAIL_TRAN_TIME,'dd') >= bdate and 
       trunc(b.RETAIL_TRAN_TIME,'dd')  <= edate and 
       (b.if_delete = 0 or b.if_delete = 3  or b.IF_DELETE='4' or b.IF_DELETE='5' or b.IF_DELETE='6') and 
       a.RETAIL_TRAN_SN = b.RETAIL_TRAN_SN and 
       ( a.model_code in 
         (select code from v_all_supply where supply_id = supplyid) 
        or a.STORE_BATCH_CODE in 
         (select code from v_all_supply where supply_id = supplyid) 
        or a.goods_sn in 
         (select code from v_all_supply where supply_id = supplyid) 
       ) 
  group by b.stor_id,a.model_code,(a.RETAIL_GOODS_DET_MONEY+a.EXCHANGE_PRICE); 
  COMMIT; 
  EXCEPTION 
   WHEN OTHERS THEN 
        rollback; 
 return; 
END; 
