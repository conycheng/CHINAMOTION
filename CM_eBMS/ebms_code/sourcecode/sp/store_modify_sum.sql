-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace  PROCEDURE store_modify_sum( 
      in_modelcode   IN  VARCHAR2, 
      in_transite    IN  VARCHAR2, 
      in_totransite  IN  VARCHAR2, 
      in_qty         IN  NUMBER, 
      in_qtytype     IN  VARCHAR2, 
      in_trantype    IN  VARCHAR2, 
      ai_respcode    OUT NUMBER, 
      as_resptext    OUT VARCHAR2 
) IS 
      vi_respcode     NUMBER; 
      vs_resptext     VARCHAR2(3000); 
 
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
      ls_in_count     NUMBER; 
      ls_to_count     NUMBER; 
      ls_skip         VARCHAR2(1); 
 
BEGIN 
      vi_respcode := -1; 
      ls_skip := 'O'; 
      ls_sum  :=0; 
      if substr(in_trantype,3) = '42' then 
         SELECT onroad_sum 
          INTO ls_in_count 
          FROM store_sum 
         WHERE stor_id = in_transite 
           AND model_code = in_modelcode; 
 
         if ls_in_count - in_qty < 0 then 
         ai_respcode := -42; 
       as_resptext := '42:调拨在途商品('||in_modelcode||')库存不足!'; 
       return; 
         end if; 
        ls_store_id  := in_totransite; 
    else 
        ls_store_id  := in_transite; 
      end if; 
      ls_model_code := in_modelcode; 
      vi_respcode := -1; 
      vs_resptext := 'SP2005--数据查找失败:Select count(*) From store_sum ...'; 
 
      SELECT count(*) 
        INTO ls_count 
        FROM store_sum 
       WHERE stor_id = ls_store_id 
         AND model_code = ls_model_code; 
 
      if ls_count = 0 then 
          vi_respcode := 0; 
          vs_resptext := 'SP2026--数据查找成功:Count='||to_char(ls_count); 
          store_valid(in_modelcode,in_transite,in_totransite,in_qty,in_qtytype,in_trantype,vi_respcode,vs_resptext); 
     if vi_respcode != 0 then 
       ai_respcode := vi_respcode; 
       as_resptext := vs_resptext; 
       return; 
     end if; 
     vi_respcode :=0; 
     vs_resptext := 'SP2027--store_valid OK!'; 
     ls_skip := 'S'; 
      end if; 
 
 
      if ls_count <> 0 and ls_skip = 'O' then 
         vs_resptext := 'SP2002--数据查找失败:Select stor_id, model_code ..From store_sum ...'; 
 
         SELECT stor_id, model_code, store_sum, onroad_sum, onrepair_sum, 
                red_sum, bad_sum, bak_sum, bak_out_sum 
           INTO ls_store_id,ls_model_code,ls_sum,ls_onroad_sum,ls_onrepair_sum, 
                ls_red_sum,ls_bad_sum,ls_bak_sum,ls_bak_out_sum 
           FROM store_sum 
          WHERE stor_id = in_transite 
            AND model_code = in_modelcode; 
 
         if in_qtytype = '01' and substr(in_trantype,3) = '41' then 
            if ls_sum <=0 then 
          ai_respcode := -41; 
          as_resptext := '41:调拨商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
            ls_onroad_sum := ls_onroad_sum + in_qty; 
            ls_sum:= ls_sum - in_qty; 
            if ls_sum <0 then 
          ai_respcode := -41; 
          as_resptext := '41:调拨商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
         elsif in_qtytype = '01' and substr(in_trantype,3) = '43' then 
            if ls_onroad_sum<=0 then 
          ai_respcode := -43; 
          as_resptext := '43:调拨在途商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
            ls_onroad_sum := ls_onroad_sum - in_qty; 
            if ls_onroad_sum<0 then 
          ai_respcode := -43; 
          as_resptext := '43:调拨在途商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
         elsif in_qtytype = '07' and substr(in_trantype,3) = '42' then 
            if ls_onroad_sum < in_qty then 
          ai_respcode := -42; 
          as_resptext := '42:调拨在途商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
         elsif in_qtytype = '07' and substr(in_trantype,3) = '98' then 
            ls_sum:= ls_sum - in_qty; 
            if ls_sum <0 then 
          ai_respcode := -98; 
          as_resptext := '98:调整商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
         elsif in_qtytype = '07' and substr(in_trantype,3) = '99' then 
            ls_sum:= ls_sum - in_qty; 
            if ls_sum <0 then 
          ai_respcode := -99; 
          as_resptext := '99:调整商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
         elsif in_qtytype = '02' then 
            ls_onrepair_sum:= ls_onrepair_sum + in_qty; 
         elsif in_qtytype = '03' then 
            ls_red_sum   := ls_red_sum + in_qty; 
            ls_sum := ls_sum + in_qty; 
         elsif in_qtytype = '04' and substr(in_trantype,3) = '61' then 
            if ls_sum<=0 then 
          ai_respcode := -61; 
          as_resptext := '61:损益待售商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
            ls_bad_sum   := ls_bad_sum + in_qty; 
            ls_sum:= ls_sum - in_qty; 
            if ls_sum<0 then 
          ai_respcode := -61; 
          as_resptext := '61:损益待售商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
         elsif in_qtytype = '04' and substr(in_trantype,3) = '62' then 
            if ls_bad_sum<=0 then 
          ai_respcode := -61; 
          as_resptext := '62:损益商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
            ls_bad_sum   := ls_bad_sum - in_qty; 
            ls_sum:= ls_sum + in_qty; 
            if ls_bad_sum<0 then 
          ai_respcode := -61; 
          as_resptext := '62:损益商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
         elsif in_qtytype = '05' then 
            ls_bak_sum   := ls_bak_sum + in_qty; 
         elsif in_qtytype = '06' then 
            ls_bak_out_sum:= ls_bak_out_sum + in_qty; 
         elsif in_qtytype = '07' and substr(in_trantype,3) = '51' then 
            if ls_sum<=0 then 
          ai_respcode := -51; 
          as_resptext := '51:退厂商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
            ls_sum:= ls_sum - in_qty; 
            if ls_sum<0 then 
          ai_respcode := -51; 
          as_resptext := '51:退厂商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
         elsif in_qtytype = '07' and substr(in_trantype,3) = '52' then 
            ls_sum:= ls_sum + in_qty; 
         elsif in_qtytype = '07' and substr(in_trantype,3) = '11' then 
            ls_sum:= ls_sum - in_qty; 
            if ls_sum<0 then 
          ai_respcode := -1; 
          as_resptext := '01:销售商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
         elsif in_qtytype = '07' and substr(in_trantype,3) = '12' then 
            if ls_sum<=0 then 
          ai_respcode := -1; 
          as_resptext := '12:换出商品('||in_modelcode||')库存不足!'; 
        return; 
            end if; 
         elsif in_qtytype = '07' then 
            ls_sum:= ls_sum + in_qty; 
         end if; 
 
        store_update_sum(in_modelcode,in_transite,in_totransite,in_qty,in_qtytype,in_trantype,vi_respcode,vs_resptext); 
        if vi_respcode != 0 then 
      ai_respcode := vi_respcode; 
      as_resptext := vs_resptext; 
      return; 
        end if; 
        vs_resptext := 'End Run SP:Store_modify_sum...(in_qty:'||to_char(in_qty)||')'; 
        vi_respcode := 0; 
      else 
        if ls_skip != 'S' then 
       ai_respcode := -1; 
       as_resptext := 'SP2030:找不到该商品('||ls_store_id||in_modelcode||')库存!'; 
       return; 
    end if; 
      end if; 
  ai_respcode := vi_respcode; 
  as_resptext := vs_resptext; 
 
EXCEPTION 
   WHEN OTHERS THEN 
    ai_respcode := -1; 
    as_resptext := 'SP2004--异常出错:Store_modify_sum EXCEPTION:'||vs_resptext||'(营业点:'||ls_store_id||'-ModelCode:'||ls_model_code||'-数量:'||to_char(ls_sum)||')'; 
 return; 
 
END; 
