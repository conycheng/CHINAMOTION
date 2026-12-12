-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE store_changinout( 
      in_modelcode   IN  VARCHAR2, 
      in_batchcode   IN  VARCHAR2, 
      in_goods_no    IN  VARCHAR2, 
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
 
      ls_count        NUMBER; 
      ls_seq          NUMBER; 
 
BEGIN 
  vi_respcode := 0 ; 
  vs_resptext := 'SP6001--换机入库处理Begin'; 
  vi_respcode :=-1; 
 
  select count(*) into ls_count 
    from store_sum 
   where stor_id = in_transite 
     and model_code = in_modelcode; 
 
  if ls_count > 0 then 
     vi_respcode := 0 ; 
     vs_resptext := 'SP6002--换机入库处理OK'; 
     ai_respcode := vi_respcode; 
   as_resptext := vs_resptext; 
   return; 
  else 
     if substr(in_trantype,1,2) = '01' then 
        select count(*) into ls_count 
          from goods_first 
      where stor_id = in_transite 
        and model_code = in_modelcode; 
     if ls_count > 0 then 
        vs_resptext := 'SP6003--一类商品换机入库处理-Update,请检查('||in_modelcode||')品类码是否正确'; 
        update goods_first 
           set goods_status = 1,goods_desc = rtrim(goods_desc)||'换入时间:'||to_char(sysdate,'yyyy.mm.dd hh:mi:ss') 
         where stor_id = in_transite 
           and model_code = in_modelcode; 
     else 
        vs_resptext := 'SP6003--一类商品换机入库处理-Insert,请检查('||in_modelcode||')品类码是否正确'; 
        insert into goods_first(goods_inner_code , model_code , stor_id , store_batch_code , 
               goods_sn , goods_status , goods_desc , goods_if_bak , bak_mac_sn , stor_rec_no) 
        values ('' , in_modelcode , in_transite , '100060273' , in_goods_no , 0 , 
               '换入时间:'||to_char(sysdate,'yyyy.mm.dd hh:mi:ss') , '' , '' , 'OBP001-060'); 
     end if; 
     end if; 
 
     if substr(in_trantype,1,2) = '02' then 
        select count(*) into ls_count 
          from stock_sum_second 
      where stor_id = in_transite 
        and store_batch_code = in_batchcode; 
     if ls_count > 0 then 
        vs_resptext := 'SP6004--二类商品换机入库处理-Update,请检查('||in_batchcode||')批次码是否正确'; 
        update stock_sum_second 
           set batch_sum = batch_sum + in_qty 
         where stor_id = in_transite 
           and store_batch_code = in_batchcode; 
     else 
        vs_resptext := 'SP6004--二类商品换机入库处理-Insert,请检查('||in_batchcode||')批次码是否正确'; 
        insert into stock_sum_second (store_batch_code , stor_id , batch_sum) 
        values (in_batchcode , in_transite , in_qty); 
     end if; 
     end if; 
 
     if substr(in_trantype,1,2) = '03' then 
      select seq_commthr.nextval into ls_seq from dual; 
      vs_resptext := 'SP6005--三类商品换机入库处理-Insert,请检查('||in_modelcode||')品类码是否正确'; 
      insert into stock_sum_third(model_code , stock_third_sn , stock_third_in_time , stock_third_goods_sum , 
                                  stock_third_in_price , stock_third_price , stock_third_count , stor_rec_no) 
      values (in_modelcode , ls_seq , sysdate , in_qty , null , null , in_qty , 'OB999-OTH' ); 
     end if; 
 
     vs_resptext := 'SP6006--换机入库处理-Insert,请检查('||in_modelcode||')品类码是否正确'; 
     insert into store_sum (stor_id, model_code, store_sum, onroad_sum, onrepair_sum, 
                            red_sum, bad_sum, bak_sum, bak_out_sum, memo) 
     values (in_transite, in_modelcode, in_qty, 0 ,0 ,0 ,0 ,0 ,0 ,'换入时间:'||to_char(sysdate,'yyyy.mm.dd hh:mi:ss')); 
  end if; 
  as_resptext := ''; 
  vi_respcode := 9 ; 
  as_resptext := vs_resptext; 
  ai_respcode := vi_respcode; 
EXCEPTION 
   WHEN OTHERS THEN 
    ai_respcode := -1; 
    as_resptext := vs_resptext||'异常出错:store_valid Exception err!(MD:'||in_modelcode||'TS:'||in_transite||'ETS:'||in_totransite||'QTY:'||TO_CHAR(in_qty)||'QTYT:'||in_qtytype||'TY:'||in_trantype||')'; 
   return; 
 
END; 
