-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace  PROCEDURE       STORE_MODIFY ( 
      in_id          IN  VARCHAR2, 
      in_modelcode   IN  VARCHAR2, 
      in_batchcode   IN  VARCHAR2, 
      in_goods_no    IN  VARCHAR2, 
      in_transite    IN  VARCHAR2, 
      in_totransite  IN  VARCHAR2, 
      in_qty         IN  NUMBER, 
      in_qtytype     IN  VARCHAR2, 
      in_trantype    IN  VARCHAR2, 
      in_memo        IN  VARCHAR2, 
      ai_respcode    OUT NUMBER, 
      as_resptext    OUT VARCHAR2 
) IS 
      vi_respcode    NUMBER; 
      vs_resptext    VARCHAR2(3000); 
 
      ls_sequence    NUMBER; 
      ls_qty         NUMBER; 
      ls_model_type  model.model_type%TYPE; 
      ls_qtytype     VARCHAR2(10); 
      ls_trantype    VARCHAR2(10); 
      ls_batchcode   VARCHAR2(30); 
      ls_dist_road_flag NUMBER; 
BEGIN 
  vi_respcode := 0 ; 
  /*商品分类*/ 
  /* 
  select model_type into ls_model_type 
    from v_all_goods 
   where model_code=in_modelcode 
     and rownum<2; 
  */ 
  if in_trantype='' or in_trantype is null then 
   ai_respcode := -1; 
   as_resptext := '交易类型为空!'; 
   return; 
  end if; 
  ls_model_type := ''; 
  vs_resptext := 'SP1001--商品类型查找出错! intrantype='||in_trantype; 
  select model_type into ls_model_type from model where model_code=in_modelcode; 
  vs_resptext := 'SP1006--:model_type='||ls_model_type; 
  if ls_model_type = '04' then 
   ai_respcode := 0; 
   vs_resptext := 'OK'; 
   as_resptext := vs_resptext||'modeltype=04'; 
  end if; 
 
  /*取trantype*/ 
  if length(in_trantype)=2 then 
     ls_trantype := ls_model_type||in_trantype; 
  else 
     ls_trantype := in_trantype; 
  end if; 
 
  /*distribute*/ 
  if substr(ls_trantype,3) = '42' then 
     select count(*) into ls_dist_road_flag from distribute where dist_no = in_id and dist_desc like '%确认%确认%'; 
     if ls_dist_road_flag = 1 then 
       ai_respcode := -1; 
       as_resptext := '调拨单已经确认，请检查!'; 
       return; 
     end if; 
  end if; 
 
  if substr(ls_trantype,3) = '51' or substr(ls_trantype,3) = '52' or substr(ls_trantype,3) = '01' or substr(ls_trantype,3) = '11' or substr(ls_trantype,3) = '06' or substr(ls_trantype,3) = '12'  or substr(ls_trantype,3) = '99' then 
     ls_qtytype := '07'; 
  elsif substr(ls_trantype,3) = '61' or substr(ls_trantype,3) = '62' then 
     ls_qtytype := '04'; 
  elsif substr(ls_trantype,3) = '03' then 
     ls_qtytype := '02'; 
  elsif substr(ls_trantype,3) = '04' then 
     ls_qtytype := '03'; 
  elsif substr(ls_trantype,3) = '41' or substr(ls_trantype,3) = '43' then 
     ls_qtytype := '01'; 
  elsif ltrim(rtrim(in_qtytype)) = '' or in_qtytype is null or substr(ls_trantype,3) = '42' then 
     ls_qtytype := '07'; 
  else 
     ls_qtytype := in_qtytype; 
  end if; 
 
  if ls_model_type = '01' and (rtrim(ltrim(in_goods_no))='' or in_goods_no is null) then 
   ai_respcode := -2; 
   as_resptext := 'SP1002--一类商品为空：GoodsFirst is Null!'; 
   return; 
  end if; 
 
  ls_qty := in_qty; 
  if ls_model_type = '01' then 
     ls_qty := 1; 
  end if; 
 
  vi_respcode := 0 ; 
 
  if substr(ls_trantype,3) = '06' then 
     /*chang in out*/ 
    vs_resptext := 'sp:store_changinout '; 
    store_changinout(in_modelcode,in_batchcode,in_goods_no,in_transite,in_totransite,ls_qty,ls_qtytype,ls_trantype,vi_respcode,vs_resptext); 
   if vi_respcode != 0 and vi_respcode != 9 then 
     ai_respcode := vi_respcode; 
     as_resptext := vs_resptext; 
     return; 
   end if; 
  end if; 
 
  if vi_respcode = 0 then 
    /* 对库存总表的处理 */ 
    vs_resptext := 'sp:store_modify_sum '; 
    store_modify_sum(in_modelcode,in_transite,in_totransite,ls_qty,ls_qtytype,ls_trantype,vi_respcode,vs_resptext); 
   if vi_respcode != 0 and vi_respcode != 10 then 
     ai_respcode := vi_respcode; 
     as_resptext := vs_resptext; 
     return; 
   end if; 
 
    /* 调库存1,2,3类商品 
    */ 
    vs_resptext := 'sp:store_detail'; 
    if vi_respcode = 0 then 
       store_detail(in_id,in_modelcode,in_batchcode,in_goods_no,in_transite,in_totransite,ls_qty,in_qtytype,ls_trantype,in_memo,vi_respcode,vs_resptext); 
       if vi_respcode != 0 then 
         ai_respcode := vi_respcode; 
         as_resptext := vs_resptext||'(id:'||in_id||'MD:'||in_modelcode||'BD:'||in_batchcode||'GN:'||in_goods_no||'TS:'||in_transite||'ETS:'||in_totransite||'QTY:'||TO_CHAR(in_qty)||'QTYT:'||ls_qtytype||'TY:'||ls_trantype||')'; 
          return; 
       end if; 
 
    elsif vi_respcode = 10 then 
       /* vi_respcode=10 is skip */ 
       vi_respcode := 0; 
    end if; 
  end if; 
 
  /*库存变化明细表*/ 
  /* sequence */ 
  SELECT seq_warehouse.NEXTVAL 
    INTO ls_sequence 
    FROM dual; 
 
  vs_resptext := 'SP1003--插入数据出错:INSERT INTO warehouse...(sequence:'||ls_sequence||')'; 
 
  ls_batchcode := in_batchcode; 
  if substr(ls_trantype,3) = '05' then 
     /*store_in_rec*/ 
    vs_resptext := 'SP:Update Table--store_in_rec'; 
    update store_in_rec set if_delete=1 where stor_rec_no=in_id; 
  end if; 
 
  insert into warehouse (change_sn,store_batch_code,model_code,chang_time,goods_number,goods_change_type) 
        values(to_number(ls_sequence),ls_batchcode,in_modelcode,sysdate,ls_qty,in_qtytype||ls_trantype||'-transite:'||in_transite||'-'||ltrim(rtrim(in_goods_no))); 
 
  vs_resptext := 'End Run SP:Store_modify('||'id:'||in_id||'MD:'||in_modelcode||'BD:'||in_batchcode||'GN:'||in_goods_no||'TS:'||in_transite||'ETS:'||in_totransite||'QTY:'||TO_CHAR(in_qty)||'QTYT:'||ls_qtytype||'TY:'||ls_trantype||')'; 
 
 insert into store_inout(report_date, tran_type, model_code, tran_site, totran_site, qty, billno) 
 values(sysdate,in_qtytype||ls_trantype,in_modelcode,in_transite,in_totransite,in_qty,in_id); 
 
  ai_respcode := 0; 
  vs_resptext := 'OK'; 
  as_resptext := vs_resptext; 
 
EXCEPTION 
   WHEN OTHERS THEN 
    ai_respcode := -1; 
    as_resptext := vs_resptext||'异常出错:Store_modify Exception other err!(Billid:'||in_id||'MD:'||in_modelcode||'BD:'||in_batchcode||'GN:'||in_goods_no||'TS:'||in_transite||'ETS:'||in_totransite||'QTY:'||TO_CHAR(in_qty)||'QTYT:'||ls_qtytype||'TY:'||ls_trantype||')'; 
 return; 
 
END; 
