-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
CREATE OR REPLACE  PROCEDURE "CMC"."SP_KUNCUNZHANGLIN"  as
ls_debug VARCHAR2(200);
ls_model_code VARCHAR2(15);
ls_stor_in_time Date;
ln_stock_detail_price NUMBER(9,2);
ln_quantity NUMBER(7); 
ls_supply_id VARCHAR2(20);
ln_sale_type VARCHAR2(1);
ln_avaible_date NUMBER(7); 
ai_respcode  NUMBER;
as_resptext  VARCHAR2(100) ;
-- :1:2:3:4
cursor c_kuncun_1 is
select 
 a.MODEL_CODE,b.STOR_IN_TIME,d.STOCK_DETAIL_PRICE,
 count(a.GOODS_SN) as QUANTITY,c.SUPPLY_ID,c.SALE_TYPE,
 (trunc(sysdate,'dd')-trunc(nvl(b.stor_in_time,to_date('2001-06-01','yyyy-mm-dd')),'dd')) as days
from goods_first a,store_in_rec b,stock_rec c,stock_detail d
where a.goods_status = '0'
 and a.STOR_REC_NO = b.STOR_REC_NO
 and b.STOC_NO = c.STOC_NO
 and c.STOC_NO = d.STOC_NO
 and a.MODEL_CODE = d.MODEL_CODE
GROUP BY 
 a.MODEL_CODE,b.STOR_IN_TIME,d.STOCK_DETAIL_PRICE,
 c.SUPPLY_ID,c.SALE_TYPE
ORDER BY a.MODEL_CODE
;
-- :5:6:7:8
cursor c_kuncun_2 is 
select c.MODEL_CODE ,b.STOR_IN_TIME,e.STOCK_DETAIL_PRICE,
   sum(a.BATCH_SUM) as QUANTITY,d.SUPPLY_ID,d.SALE_TYPE,
   (trunc(sysdate,'dd')-trunc(nvl(b.stor_in_time,to_date('2001-06-01','yyyy-mm-dd')),'dd')) as days
from stock_sum_second a,store_in_rec b,store_in_detail c,stock_rec d,stock_detail e
where a.batch_sum > 0
 and a.STORE_BATCH_CODE = c.STORE_BATCH_CODE
 and c.STOR_REC_NO = b.STOR_REC_NO
 and b.STOC_NO = d.STOC_NO
 and d.STOC_NO = e.STOC_NO
 and c.MODEL_CODE = e.MODEL_CODE
group by 
 c.MODEL_CODE ,b.STOR_IN_TIME,e.STOCK_DETAIL_PRICE,
   d.SUPPLY_ID,d.SALE_TYPE
order by 
 c.MODEL_CODE;
-- :9:10:11:12
cursor c_kuncun_3 is 
select a.MODEL_CODE,b.STOR_IN_TIME,d.STOCK_DETAIL_PRICE,
   -- sum((a.STOCK_THIRD_COUNT-a.STOCK_THIRD_GOODS_SUM)) as QUANTITY,
   sum((a.STOCK_THIRD_GOODS_SUM)) as QUANTITY,
   c.SUPPLY_ID,c.SALE_TYPE,
   (trunc(sysdate,'dd')-trunc(nvl(b.stor_in_time,to_date('2001-06-01','yyyy-mm-dd')),'dd')) as days
from stock_sum_third a,store_in_rec b,stock_rec c,stock_detail d
-- where (a.STOCK_THIRD_COUNT-a.STOCK_THIRD_GOODS_SUM)>0
    where (a.STOCK_THIRD_GOODS_SUM)>0
  and a.STOR_REC_NO = b.STOR_REC_NO
  and b.STOC_NO = c.STOC_NO
  and c.STOC_NO = d.STOC_NO
  and a.MODEL_CODE = d.MODEL_CODE
group by 
 a.MODEL_CODE,b.STOR_IN_TIME,d.STOCK_DETAIL_PRICE,
 c.SUPPLY_ID,c.SALE_TYPE
order by
 a.MODEL_CODE ;
BEGIN 
  ls_debug := 'Delete report_spzl false'; 
  delete from report_spzl;
  ls_debug := 'Open c_kuncun_1 False!'; 
  OPEN c_kuncun_1; 
  LOOP 
    ls_debug := 'Fetch c_kuncun_1 False!'; 
    FETCH c_kuncun_1 into ls_model_code,ls_stor_in_time,ln_stock_detail_price,ln_quantity, 
     ls_supply_id,ln_sale_type,ln_avaible_date
     ; 
    EXIT WHEN c_kuncun_1%NOTFOUND; 
   ls_debug := 'Insert into report_spzl False-1!'; 
   INSERT INTO report_spzl VALUES (ls_model_code,ls_stor_in_time,ln_stock_detail_price,
   ln_quantity,ls_supply_id,ln_sale_type,ln_avaible_date
    ); 
    commit; 
  END LOOP; 
  CLOSE c_kuncun_1; 
  -- :13:14:15:16
  ls_debug := 'Open c_kuncun_2 False!'; 
  OPEN c_kuncun_2; 
  LOOP 
    ls_debug := 'Fetch c_kuncun_2 False!'; 
    FETCH c_kuncun_2 into ls_model_code,ls_stor_in_time,ln_stock_detail_price,ln_quantity, 
     ls_supply_id,ln_sale_type,ln_avaible_date
     ; 
    EXIT WHEN c_kuncun_2%NOTFOUND; 
   ls_debug := 'Insert into report_spzl False-1!'; 
   INSERT INTO report_spzl VALUES (ls_model_code,ls_stor_in_time,ln_stock_detail_price,
   ln_quantity,ls_supply_id,ln_sale_type,ln_avaible_date
    ); 
    commit; 
  END LOOP; 
  CLOSE c_kuncun_2; 
  -- :17:18:19:20
  ls_debug := 'Open c_kuncun_3 False!'; 
  OPEN c_kuncun_3; 
  LOOP 
    ls_debug := 'Fetch c_kuncun_3 False!'; 
    FETCH c_kuncun_3 into ls_model_code,ls_stor_in_time,ln_stock_detail_price,ln_quantity, 
     ls_supply_id,ln_sale_type,ln_avaible_date
     ; 
    EXIT WHEN c_kuncun_3%NOTFOUND; 
   ls_debug := 'Insert into report_spzl False-1!'; 
   INSERT INTO report_spzl VALUES (ls_model_code,ls_stor_in_time,ln_stock_detail_price,
   ln_quantity,ls_supply_id,ln_sale_type,ln_avaible_date
    ); 
    commit; 
  END LOOP; 
  CLOSE c_kuncun_3; 
EXCEPTION 
   WHEN OTHERS THEN 
 ROLLBACK; 
 ai_respcode := SQLCODE; 
 as_resptext := ls_debug; 
END;
