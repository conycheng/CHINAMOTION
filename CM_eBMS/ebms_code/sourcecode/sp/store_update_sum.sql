-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE store_update_sum( 
      in_modelcode   IN  VARCHAR2, 
      in_transite    IN  VARCHAR2, 
      in_totransite  IN  VARCHAR2, 
      in_qty         IN  NUMBER, 
      in_qtytype     IN  VARCHAR2, 
      in_trantype    IN  VARCHAR2, 
      ai_respcode    OUT NUMBER, 
      as_resptext    OUT VARCHAR2 
) IS 
      vi_respcode    NUMBER; 
      vs_resptext    VARCHAR2(3000); 
      ls_count       NUMBER; 
 
BEGIN 
  vi_respcode := -1 ; 
  vs_resptext := 'SP4001--商品库存调节'; 
 
 if in_qtytype = '01' and substr(in_trantype,3) = '41' then 
   UPDATE store_sum SET store_sum = nvl(store_sum,0) - in_qty,onroad_sum = nvl(onroad_sum,0) + in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '01' and substr(in_trantype,3) = '43' then 
   UPDATE store_sum SET store_sum = nvl(store_sum,0) + in_qty,onroad_sum = nvl(onroad_sum,0) - in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '07' and substr(in_trantype,3) = '42' then 
   UPDATE store_sum SET store_sum = nvl(store_sum,0) + in_qty 
    WHERE stor_id = in_totransite AND model_code = in_modelcode; 
   UPDATE store_sum SET onroad_sum = nvl(onroad_sum,0) - in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '02' then 
   UPDATE store_sum SET onrepair_sum = nvl(onrepair_sum,0) + in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '03' then 
   UPDATE store_sum SET red_sum = nvl(red_sum,0) + in_qty,store_sum = nvl(store_sum,0) + in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '04' and substr(in_trantype,3) = '61' then 
   UPDATE store_sum SET bad_sum = nvl(bad_sum,0) + in_qty,store_sum = nvl(store_sum,0) - in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '04' and substr(in_trantype,3) = '62' then 
   UPDATE store_sum SET bad_sum = nvl(bad_sum,0) - in_qty,store_sum = nvl(store_sum,0) + in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '05' then 
   UPDATE store_sum SET bak_sum = nvl(bak_sum,0) + in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '06' then 
   UPDATE store_sum SET bak_out_sum = nvl(bak_out_sum,0) + in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '07' and substr(in_trantype,3) = '51' then 
   select count(*) into ls_count from store_sum 
    where stor_id = in_transite AND model_code = in_modelcode; 
   if ls_count = 0 then 
      ai_respcode := -1; 
       as_resptext := 'SP4003--'||in_transite||'营业点没发现'||in_modelcode||'库存'; 
       return; 
   end if; 
   UPDATE store_sum SET store_sum = nvl(store_sum,0) - in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '07' and substr(in_trantype,3) = '52' then 
   UPDATE store_sum SET store_sum = nvl(store_sum,0) + in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '07' and substr(in_trantype,3) = '01' then 
   UPDATE store_sum SET store_sum = nvl(store_sum,0) + in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '07' and (substr(in_trantype,3) = '05' or substr(in_trantype,3) = '12' or substr(in_trantype,3) = '11') then 
   UPDATE store_sum SET store_sum = nvl(store_sum,0) - in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '07' and substr(in_trantype,3) = '99' then 
   UPDATE store_sum SET store_sum = nvl(store_sum,0) - in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '01' and substr(in_trantype,3) = '99' then 
   UPDATE store_sum SET onroad_sum = nvl(onroad_sum,0) - in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 elsif in_qtytype = '07' then 
   UPDATE store_sum SET store_sum = nvl(store_sum,0) + in_qty 
    WHERE stor_id = in_transite AND model_code = in_modelcode; 
 end if; 
  vs_resptext := 'OK'; 
  as_resptext := vs_resptext; 
  ai_respcode := 0; 
EXCEPTION 
   WHEN OTHERS THEN 
    ai_respcode := -1; 
    as_resptext := 'SP4002--异常出错:Store_update_sum Exception other err!(vs:'||vs_resptext||'MD:'||in_modelcode||'TS:'||in_transite||'ETS:'||in_totransite||'QTY:'||TO_CHAR(in_qty)||'QTYT:'||in_qtytype||'TY:'||in_trantype||')'; 
 return; 
 
END; 
