-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE store_valid( 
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
      ls_store_id     STORE_SUM.stor_id%TYPE; 
      ls_model_code   STORE_SUM.model_code%TYPE; 
      ls_sum          STORE_SUM.store_sum%TYPE; 
      ls_onroad_sum   STORE_SUM.onroad_sum%TYPE; 
      ls_onrepair_sum STORE_SUM.onrepair_sum%TYPE; 
      ls_red_sum      STORE_SUM.red_sum%TYPE; 
      ls_bad_sum      STORE_SUM.bad_sum%TYPE; 
      ls_bak_sum      STORE_SUM.bak_sum%TYPE; 
      ls_bak_out_sum  STORE_SUM.bak_out_sum%TYPE; 
 
      ls_count        NUMBER; 
 
BEGIN 
  vi_respcode := -1 ; 
  vs_resptext := 'SP5001--商品库存判断'; 
  ls_model_code :=in_modelcode; 
  if substr(in_trantype,3) = '42' then 
      ls_store_id  := in_totransite; 
  else 
      ls_store_id  := in_transite; 
  end if; 
 
 if in_qtytype = '01' then 
   ls_onroad_sum := in_qty; 
 elsif in_qtytype = '02' then 
   ls_onrepair_sum:= in_qty; 
 elsif in_qtytype = '03' then 
   ls_red_sum   := in_qty; 
 elsif in_qtytype = '04' then 
   ls_bad_sum   := in_qty; 
 elsif in_qtytype = '05' then 
   ls_bak_sum   := in_qty; 
 elsif in_qtytype = '06' then 
   ls_bak_out_sum:= in_qty; 
 elsif in_qtytype = '07' then 
   ls_sum:= in_qty; 
 end if; 
 
  if substr(in_trantype,3) = '41' then 
     ai_respcode := -1; 
    as_resptext := '-1:商品库存不足!(count=0,trantype=41)'; 
   return; 
  end if; 
 if substr(in_trantype,3) = '11' then 
    ai_respcode := -11; 
    as_resptext := '11:销售商品库存不足!(count=0,trantype=11)'; 
    return; 
 end if; 
 
 
 if in_qtytype = '07' and substr(in_trantype,3) = '42' then 
   vs_resptext := 'SP5005--'||in_transite||'无此库存:UPDATE store_sum...'; 
   vi_respcode := -42; 
   UPDATE store_sum 
      SET onroad_sum = onroad_sum - in_qty 
    WHERE stor_id = in_transite 
      AND model_code = ls_model_code; 
   /* 
   INSERT INTO store_sum 
     (stor_id, model_code, store_sum, onroad_sum, onrepair_sum, red_sum, bad_sum, bak_sum, bak_out_sum) 
   VALUES 
     (ls_store_id,ls_model_code,nvl(ls_sum,0),nvl(ls_onroad_sum,0),nvl(ls_onrepair_sum,0), 
      nvl(ls_red_sum,0),nvl(ls_bad_sum,0),nvl(ls_bak_sum,0),nvl(ls_bak_out_sum,0)); 
   */ 
   vi_respcode :=0; 
   vs_resptext := 'OK'; 
 end if; 
 
 
  if substr(in_trantype,3) = '01' or substr(in_trantype,3) = '42' then 
     vs_resptext := 'SP5001--数据插入失败:INSERT INTO store_sum...Error(营业点:'||ls_store_id||'-ModelCode:'||ls_model_code||'-数量:'||to_char(ls_sum)||')'; 
     vi_respcode := -42; 
   INSERT INTO store_sum 
     (stor_id, model_code, store_sum, onroad_sum, onrepair_sum, red_sum, bad_sum, bak_sum, bak_out_sum) 
   VALUES 
     (ls_store_id,ls_model_code,nvl(ls_sum,0),nvl(ls_onroad_sum,0),nvl(ls_onrepair_sum,0), 
      nvl(ls_red_sum,0),nvl(ls_bad_sum,0),nvl(ls_bak_sum,0),nvl(ls_bak_out_sum,0)); 
     vs_resptext := 'SP5001--数据插入成功'; 
     vi_respcode :=0; 
  end if; 
 
  as_resptext := ''; 
  as_resptext := vs_resptext; 
  ai_respcode := vi_respcode; 
EXCEPTION 
   WHEN OTHERS THEN 
    ai_respcode := -1; 
    as_resptext := vs_resptext||'异常出错:store_valid Exception err!(MD:'||in_modelcode||'TS:'||in_transite||'ETS:'||in_totransite||'QTY:'||TO_CHAR(in_qty)||'QTYT:'||in_qtytype||'TY:'||in_trantype||')'; 
   return; 
 
END; 
