-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace  PROCEDURE sp_store_sum 
IS 
v_model_code   VARCHAR2(15); 
v_location VARCHAR2(10); 
v_status NUMBER; 
v_count  NUMBER; 
v_type  VARCHAR2(1); 
ln_temp  NUMBER; 
ln_qty  NUMBER; 
li_count NUMBER; 
 
cursor c_store_01 is 
select stor_id,model_code,goods_status,count(*) 
  from goods_first 
 where goods_status not in ('1') 
 group by stor_id,model_code,goods_status ; 
 
cursor c_store_02 is 
select stor_id, model_code, sum(batch_sum) 
  from stock_sum_second a, store_in_detail b 
 where a.store_batch_code = b.store_batch_code 
 group by stor_id,model_code; 
/* 
3类无法比较 
CURSOR c_store_03 IS 
   SELECT stor_id,model_code,sum(STOCK_THIRD_GOODS_SUM ) 
     FROM stock_sum_third 
    where GOODS_STATUS not in ('1') 
 group by stor_id,model_code; 
*/ 
 
BEGIN 
   OPEN c_store_01 ; 
  li_count := 0; 
   LOOP 
   FETCH c_store_01 INTO v_location,v_model_code,v_status,v_count; 
   EXIT WHEN c_store_01%NOTFOUND; 
 
   BEGIN 
     if v_status = 0 then 
      select store_sum into ln_qty from store_sum 
       where model_code = v_model_code 
         and stor_id = v_location ; 
   end if; 
     if v_status = 6 then 
      select onroad_sum into ln_qty from store_sum 
       where model_code = v_model_code 
         and stor_id = v_location ; 
   end if; 
 
    if ln_qty = v_count then 
       ln_temp := 1; 
    else 
       ln_temp := 0; 
    end if; 
 
    if ln_temp = 0 then 
       update store_sum 
          set store_sum = v_count 
        where model_code = v_model_code 
          and stor_id = v_location ; 
    end if; 
  EXCEPTION 
      WHEN no_data_found THEN 
     rollback; 
  END; 
  END LOOP; 
  CLOSE c_store_01; 
 
 
   OPEN c_store_02 ; 
  li_count := 0; 
   LOOP 
   FETCH c_store_02 INTO v_location,v_model_code,v_count; 
   EXIT WHEN c_store_02%NOTFOUND; 
 
   BEGIN 
    select store_sum into ln_qty from store_sum 
     where model_code = v_model_code 
       and stor_id = v_location ; 
 
    if ln_qty = v_count then 
       ln_temp := 1; 
    else 
       ln_temp := 0; 
    end if; 
 
    if ln_temp = 0 then 
       update store_sum 
          set store_sum = v_count 
        where model_code = v_model_code 
          and stor_id = v_location ; 
    end if; 
  EXCEPTION 
      WHEN no_data_found THEN 
     rollback; 
  END; 
  END LOOP; 
  CLOSE c_store_02; 
  commit; 
EXCEPTION 
  WHEN others THEN 
  rollback; 
END; 
