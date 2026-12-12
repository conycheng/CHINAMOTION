-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_report_06 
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
 where report_type = '06'; 
 INSERT INTO REPORT_02 
 (stor_id,model_code,supply_id,begin_date,end_date,report_type,quantity) 
 select stor_id,mcode,supplyid,bdate,edate,'06',sum(qty) 
 from (-- 一类调出 
  select a.stor_id stor_id,b.model_code mcode, 
         -count(c.goods_sn) qty,'01' stype 
  from distribute a,distribute_detail b,distribute_goods_det c, 
       model e 
  where a.if_delete = 0 and 
        trunc(a.DIST_DATE,'dd') >= bdate and 
        trunc(a.dist_date,'dd') <= edate and 
        a.dist_no = b.dist_no and 
        b.dist_no = c.dist_no and 
        b.dist_det_sn = c.dist_det_sn and 
        b.model_code = e.model_code and 
        e.model_type = '01' and 
        c.goods_sn in 
        (select code from v_all_supply 
         where model_type = '01' 
         and supply_id = supplyid) 
         -- and a.sto_stor_id <> 'P001' 
         -- and a.sto_stor_id <>'C001' -- 限制总仓和批发概念 
 
  group by a.stor_id,b.model_code 
  union  --一类调入 
  select a.sto_stor_id stor_id,b.model_code mcode, 
         count(c.goods_sn) qty,'02' stype 
  from distribute a,distribute_detail b,distribute_goods_det c, 
       model e 
  where a.if_delete = 0 and 
        trunc(a.DIST_DATE,'dd') >= bdate and 
        trunc(a.dist_date,'dd') <= edate and 
        a.dist_no = b.dist_no and 
        b.dist_no = c.dist_no and 
        b.dist_det_sn = c.dist_det_sn and 
        b.model_code = e.model_code and 
        e.model_type = '01' and 
        c.goods_sn in 
        (select code from v_all_supply 
         where model_type = '01' 
         and supply_id = supplyid) 
  group by a.sto_stor_id,b.model_code 
  union --二类调出 
  select a.stor_id stor_id,b.model_code mcode, 
         -sum(b.DIST_DET_SUM) qty,'03' stype 
  from distribute a,distribute_detail b, 
       model e 
  where a.if_delete = 0 and 
        trunc(a.DIST_DATE,'dd') >= bdate and 
        trunc(a.dist_date,'dd') <= edate and 
        a.dist_no = b.dist_no and 
        b.model_code = e.model_code and 
        e.model_type = '02' and 
        b.STORE_BATCH_CODE in 
        (select code from v_all_supply 
         where model_type = '02' 
         and supply_id = supplyid) 
         --and a.sto_stor_id <> 'P001' 
         --and a.sto_stor_id <>'C001' -- 限制总仓和批发概念 
 
  group by a.stor_id,b.model_code 
  union --二类调入 
  select a.sto_stor_id stor_id,b.model_code mcode, 
         sum(b.DIST_DET_SUM) qty,'04' stype 
  from distribute a,distribute_detail b, 
       model e 
  where a.if_delete = 0 and 
        trunc(a.DIST_DATE,'dd') >= bdate and 
        trunc(a.dist_date,'dd') <= edate and 
        a.dist_no = b.dist_no and 
        b.model_code = e.model_code and 
        e.model_type = '02' and 
        b.STORE_BATCH_CODE in 
        (select code from v_all_supply 
         where model_type = '02' 
         and supply_id = supplyid) 
  group by a.sto_stor_id,b.model_code 
  union --三类调出 
  select a.stor_id stor_id,b.model_code mcode, 
         -sum(b.DIST_DET_SUM) qty,'05' stype 
  from distribute a,distribute_detail b, 
       model e 
  where a.if_delete = 0 and 
        trunc(a.DIST_DATE,'dd') >= bdate and 
        trunc(a.dist_date,'dd') <= edate and 
        a.dist_no = b.dist_no and 
        b.model_code = e.model_code and 
        e.model_type = '03' and 
        b.model_code in 
        (select code from v_all_supply 
         where model_type = '03' 
         and supply_id = supplyid) 
         --and a.sto_stor_id <> 'P001' 
         --and a.sto_stor_id <>'C001' -- 限制总仓和批发概念 
 
  group by a.stor_id ,b.model_code 
  union  --三类调入 
  select a.sto_stor_id stor_id,b.model_code mcode, 
         sum(b.DIST_DET_SUM) qty,'06' stype 
  from distribute a,distribute_detail b, 
       model e 
  where a.if_delete = 0 and 
        trunc(a.DIST_DATE,'dd') >= bdate and 
        trunc(a.dist_date,'dd') <= edate and 
        a.dist_no = b.dist_no and 
        b.model_code = e.model_code and 
        e.model_type = '03' and 
        b.model_code in 
        (select code from v_all_supply 
         where model_type = '03' 
         and supply_id = supplyid) 
  group by a.sto_stor_id,b.model_code 
  union   --损益统计 
  select a.stor_id stor_id,b.model_code mcode, 
         -sum(b.LOST_GOODS_SUM) qty,'07' stype 
  from  lost_rec a,lost_det b 
  where a.if_delete = 0 and 
        trunc(a.ACCOUNT_DATE,'dd') >= bdate and 
        trunc(a.ACCOUNT_DATE,'dd') <= edate and 
        a.sn = b.sn and 
        (b.goods_sn in 
         (select code from v_all_supply 
          where model_type = '01' and supply_id = supplyid) 
           or 
         b.STORE_BATCH_CODE in 
         (select code from v_all_supply 
          where model_type = '02' and supply_id = supplyid) 
           or 
         b.model_code in 
         (select code from v_all_supply 
          where model_type = '03' and supply_id = supplyid) 
        ) 
  group by a.stor_id,b.model_code 
  union    --退厂统计 
  select a.stor_id stor_id,b.model_code mcode, 
         -sum(b.RETURN_GOODS_COUNT) qty,'08' stype 
  from  STORE_RETURN a,STORE_RETURN_DET b 
  where a.if_delete = 0 and 
        trunc(a.RETURN_DATE,'dd') >= bdate and 
        trunc(a.RETURN_DATE,'dd') <= edate and 
        a.RETURN_SN = b.RETURN_SN and 
        (b.goods_sn in 
         (select code from v_all_supply 
          where model_type = '01' and supply_id = supplyid) 
           or 
         b.STORE_BATCH_CODE in 
         (select code from v_all_supply 
          where model_type = '02' and supply_id = supplyid) 
           or 
         b.model_code in 
         (select code from v_all_supply 
          where model_type = '03' and supply_id = supplyid) 
        ) 
  group by a.stor_id ,b.model_code 
  ) 
  where stor_id <>'C001' and  stor_id <>'P001' 
  group by stor_id,mcode; 
  COMMIT; 
  EXCEPTION 
   WHEN OTHERS THEN 
        dbms_output.put_line(sqlcode); 
        rollback; 
 return; 
 
END; 
