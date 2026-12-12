-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE store_commset( 
      in_barcode     IN  VARCHAR2, 
      in_qty         IN  NUMBER, 
      in_transite    IN  VARCHAR2, 
      in_input       IN  VARCHAR2, 
      in_trantype    IN  VARCHAR2, 
      ou_modelcode   OUT VARCHAR2, 
      ou_qty         OUT NUMBER, 
      ou_modeltype   OUT VARCHAR2, 
      ai_respcode    OUT NUMBER, 
      as_resptext    OUT VARCHAR2 
) IS 
      vi_respcode    NUMBER; 
      vs_resptext    VARCHAR2(3000); 
 
      ls_model_type  VARCHAR2(10); 
      ls_tran_site   VARCHAR2(10); 
      ls_model_code  VARCHAR2(30); 
      ls_status      NUMBER; 
      ls_barcode     VARCHAR2(30); 
      ls_count       NUMBER; 
      ls_sum         NUMBER; 
 
BEGIN 
  vi_respcode := 0 ; 
  vs_resptext := 'SP6001--商品分类'; 
  ls_barcode := in_barcode; 
 
  ls_model_type := ''; 
  ls_status  := ''; 
  --01 
  begin 
   vs_resptext := 'SP6001--(01)一类商品查找错误'; 
   select goods_status,model_code,stor_id into ls_status,ls_model_code,ls_tran_site from goods_first where goods_sn = in_barcode ; 
 exception 
    when no_data_found then 
      ls_model_code := ''; 
  end; 
 
  if ls_model_code = '' or ls_model_code is null then 
     begin 
      --02 
      vs_resptext := 'SP6001--(02)二类商品查找错误'; 
      select model_code into ls_model_code from store_in_detail where store_batch_code = in_barcode ; 
   exception 
      when no_data_found then 
        ls_model_code := ''; 
   end; 
 
     if ls_model_code = '' or ls_model_code is null then 
        begin 
         --03 
         vs_resptext := 'SP6001--(03)三类商品查找错误'; 
         select model_code into ls_model_code from model where model_out_code = in_barcode ; 
    exception 
      when no_data_found then 
         ls_model_code := ''; 
         if ls_model_code = '' or ls_model_code is null then 
            ai_respcode := -1; 
            as_resptext := '找不到('||in_barcode||')商品类型'; 
            return; 
         end if; 
       end; 
     end if; 
  end if; 
 
  vs_resptext := 'SP6002--('||in_barcode||')商品类型查找出错!'; 
  select model_code,model_type into ls_model_code,ls_model_type from model where model_code=ls_model_code; 
  if ls_model_type = '04' then 
   ai_respcode := 0; 
   as_resptext := '('||in_barcode||')商品是4类商品'; 
   return; 
  end if; 
  ou_modeltype := ls_model_type; 
  ou_modelcode := ls_model_code; 
 
  if ls_model_type = '01' then 
     if ls_tran_site <> in_transite then 
     ai_respcode := -1; 
     as_resptext := '('||in_barcode||')商品不在交易点库存中,transite='||ls_tran_site; 
     return; 
     end if; 
     if ls_status <> 0 then 
     ai_respcode := -1; 
     as_resptext := '('||in_barcode||')商品不是待售商品,status='||to_char(ls_status); 
     return; 
   end if; 
  end if; 
 
  if ls_model_type = '02' then 
     as_resptext := '查找('||in_barcode||')商品库存'; 
     select batch_sum into ls_sum from stock_sum_second where store_batch_code = in_barcode and stor_id=in_transite; 
     if ls_sum <= 0 then 
     ai_respcode := -1; 
     as_resptext := '('||in_barcode||')商品库存为0'; 
     return; 
     end if; 
     if ls_sum < in_qty then 
     ai_respcode := -1; 
     as_resptext := '('||in_barcode||')商品库存小于'||to_char(in_qty); 
     return; 
     end if; 
  end if; 
 
  if ls_model_type = '03' then 
     --select sum(stock_third_goods_sum) into ls_sum from stock_sum_third where model_code=ou_modelcode; 
     select sum(store_sum) into ls_sum from store_sum  where model_code=ou_modelcode and stor_id=in_transite; 
     if ls_sum <= 0 then 
     ai_respcode := -1; 
     as_resptext := '('||in_barcode||')商品库存为0'; 
     return; 
     end if; 
     if ls_sum < in_qty then 
     ai_respcode := -1; 
     as_resptext := '('||in_barcode||')商品库存小于'||to_char(in_qty); 
     return; 
     end if; 
  end if; 
 
  vi_respcode :=0; 
  vs_resptext := 'OK'; 
  as_resptext := vs_resptext; 
  ai_respcode := vi_respcode; 
EXCEPTION 
   WHEN OTHERS THEN 
    ai_respcode := -1; 
    as_resptext := vs_resptext||'异常出错:store_commset Exception err!Barcode='||in_barcode; 
   return; 
END; 
