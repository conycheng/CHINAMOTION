-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE       store_detail ( 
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
      vi_respcode     NUMBER; 
      vs_resptext     VARCHAR2(100); 
 
      ls_goodsstatus  GOODS_FIRST.goods_status%TYPE; 
      ls_batchcode    STOCK_SUM_SECOND.store_batch_code%TYPE; 
      ls_stor_id      STOCK_SUM_SECOND.stor_id%TYPE; 
      ls_batch_sum    STOCK_SUM_SECOND.batch_sum%TYPE; 
 
      ls_model_code   STOCK_SUM_THIRD.model_code%TYPE; 
      ls_stor_rec_no  STOCK_SUM_THIRD.stor_rec_no%TYPE; 
      ls_third_sn     STOCK_SUM_THIRD.stock_third_sn%TYPE; 
      ls_third_in_time   STOCK_SUM_THIRD.stock_third_in_time%TYPE; 
      ls_third_goods_sum STOCK_SUM_THIRD.stock_third_goods_sum%TYPE; 
      ls_third_in_price  STOCK_SUM_THIRD.stock_third_in_price%TYPE; 
      ls_third_price     STOCK_SUM_THIRD.stock_third_price%TYPE; 
      /*原入库总量数*/ 
      ls_third_count     STOCK_SUM_THIRD.stock_third_count%TYPE; 
      ls_qty          NUMBER; 
      ls_tempqty      NUMBER; 
      ls_count        NUMBER; 
      ls_secsum       NUMBER; 
      ls_find         NUMBER; 
      ls_upstatus     NUMBER; 
      ls_skip         VARCHAR2(1); 
      ls_99           VARCHAR2(1); 
      ls_store_id     VARCHAR2(10); 
      ls_tran_site    VARCHAR2(10); 
 /* 数量,入库总量 */ 
 cursor c_third is 
 select stock_third_sn , stock_third_goods_sum , stock_third_count 
  from stock_sum_third 
 where model_code = ls_model_code 
 order by stock_third_sn asc; 
 
 cursor c_third_b is 
    select stock_third_sn , stock_third_goods_sum , stock_third_count 
     from stock_sum_third 
    where model_code = ls_model_code 
    order by stock_third_sn desc ; 
 
BEGIN 
     ls_model_code := in_modelcode; 
     ls_batchcode := in_batchcode; 
     ls_skip := '0'; 
 
     ls_qty := in_qty; 
     ls_tempqty := in_qty; 
     ls_99 := '0'; 
     if substr(in_trantype,3) = '99' and in_qty < 0  then 
       ls_qty := 0 - ls_qty; 
       ls_tempqty :=ls_qty; 
       ls_99 := '1'; 
     end if; 
 
     ls_store_id := in_transite; 
     vi_respcode := -1 ; 
 
     if substr(in_trantype,1,2)='01' and substr(in_trantype,3) != '01' then 
        vs_resptext := 'GOODS_FIRST'; 
    vs_resptext := 'SP3002--统计数据:select count(*) into.....'; 
    select count(*) 
      into ls_find 
      from goods_first 
     where goods_sn = in_goods_no ; 
       --and stor_id = in_transite; 
 
    if ls_find <= 0 then 
      ai_respcode := -1; 
      as_resptext := 'SP3004--出错代码:-1 出错信息:一类商品数据错误,请检查商品状态或非营业点商品(Good First Error:Goods Status or Stor_id Error!)'; 
      return; 
     else 
         select goods_status,stor_id 
           into ls_goodsstatus,ls_tran_site 
           from goods_first 
          where model_code = in_modelcode 
            and goods_sn = in_goods_no; 
        end if; 
        ls_skip := '0'; 
        if substr(in_trantype,3) = '05' then 
           ls_skip := '1'; 
           if ls_goodsstatus=0 then 
             vs_resptext := 'SP3001--删除数据出错(该商品不允许作废):Delete from goods_first.....'; 
             vi_respcode := -1 ; 
             delete from goods_first 
              where model_code = in_modelcode 
                and goods_sn=in_goods_no 
                and stor_rec_no=in_id 
                and goods_status=0; 
         else 
       ai_respcode := -1; 
       as_resptext := 'SP3001--出错代码:-05 出错信息:删除数据出错(该商品不允许作废)'; 
       return; 
         end if; 
        elsif substr(in_trantype,3) = '02' then    
    if ls_goodsstatus!=1 then 
       ai_respcode := -1; 
       as_resptext := 'SP3001--出错代码:-31 出错信息:商品状态不对(该商品不允许退货)'; 
       return;                           
    end if; 
              ls_upstatus := 0; 
        elsif substr(in_trantype,3) = '41' then 
           if ls_tran_site != ls_store_id then 
              ai_respcode := -1; 
              as_resptext := 'SP3019--出错代码:-41 出错信息:商品不在本交易点库存'; 
              return; 
           end if; 
           ls_upstatus := 6; 
           if ls_goodsstatus!=0 then 
       ai_respcode := -1; 
       as_resptext := 'SP3004--出错代码:-41 出错信息:一类商品数据错误,请检查商品状态或非营业点商品(Good First Error:Goods Status or Stor_id Error!)'; 
       return; 
           end if; 
      elsif substr(in_trantype,3) = '42' then 
         ls_skip := '0'; 
         ls_upstatus := 0; 
         if ls_goodsstatus=6 then 
            vs_resptext := 'SP3005--出错代码:42:UPDATE goods_first.....'; 
       update goods_first 
          set goods_status = ls_upstatus , stor_id=in_totransite 
        where goods_sn = in_goods_no 
          and goods_status = ls_goodsstatus ; 
      else 
       ai_respcode := -1; 
       as_resptext := 'SP3004--出错代码:-42 出错信息:一类商品数据错误,请检查商品状态或非营业点商品(Good First Error:Goods Status or Stor_id Error!)'; 
       return; 
      end if; 
      elsif substr(in_trantype,3) = '43' then 
         ls_upstatus := 0; 
         if ls_goodsstatus!=6 then 
       ai_respcode := -1; 
       as_resptext := 'SP3004--出错代码:-43 出错信息:一类商品数据错误,请检查商品状态或非营业点商品(Good First Error:Goods Status or Stor_id Error!)'; 
       return; 
      end if; 
      elsif substr(in_trantype,3) = '06' then 
         ls_skip := '0'; 
         ls_upstatus := 0; 
         if ls_goodsstatus!=1 then 
       ai_respcode := -1; 
       as_resptext := 'SP3004--出错代码:-06 出错信息:一类商品数据错误,请检查商品状态或非营业点商品(Good First Error:Goods Status or Stor_id Error!)'; 
       return; 
      end if; 
    elsif substr(in_trantype,3) = '51' then 
      ls_upstatus := 5; 
      if ls_goodsstatus = ls_upstatus then 
        ai_respcode := -51 ; 
        as_resptext := 'SP3017--'||in_goods_no||'商品已退厂'; 
        return ; 
      end if; 
         if ls_goodsstatus != 0 then 
             ai_respcode := -51 ; 
           as_resptext := 'SP3004--出错代码:-51 出错信息:一类商品数据错误,请检查商品状态或非营业点商品(Good First Error:Goods Status or Stor_id Error!)'; 
       return ; 
         end if; 
    elsif substr(in_trantype,3) = '52' then 
      ls_upstatus := 0; 
      if ls_goodsstatus = ls_upstatus then 
         ai_respcode := -52 ; 
         as_resptext := 'SP3018--'||in_goods_no||'商品没退厂'; 
         return ; 
      end if; 
         if ls_goodsstatus != 5 then 
           ai_respcode := -52 ; 
           as_resptext := 'SP3004--出错代码:-52 出错信息:一类商品数据错误,请检查商品状态或非营业点商品(Good First Error:Goods Status or Stor_id Error!)'; 
       return ; 
         end if; 
 
    elsif substr(in_trantype,3) = '11'  then 
             if ls_tran_site != ls_store_id then 
                ai_respcode := -1; 
                as_resptext := 'SP3019--出错代码:-11 出错信息:商品不在本交易点库存'; 
                return; 
             end if; 
 
          ls_upstatus := 1; 
            if ls_goodsstatus = ls_upstatus then 
              ai_respcode := -11 ; 
              as_resptext := 'SP3018--'||in_goods_no||'商品已经销售'; 
              return ; 
            end if; 
            if ls_goodsstatus != 0 then 
              ai_respcode := -11 ; 
              as_resptext := 'SP3004--出错代码:-11 出错信息:一类商品数据错误,请检查商品状态或非营业点商品(Good First Error:Goods Status or Stor_id Error!)'; 
          return ; 
            end if; 
 
        elsif substr(in_trantype,3) = '12' then 
             if ls_tran_site != ls_store_id then 
                ai_respcode := -1; 
                as_resptext := 'SP3019--出错代码:-41 出错信息:商品不在本交易点库存'; 
                /* add by huaquan.chen at 2002-07-12 for return */
                return;
             end if; 
 
            ls_upstatus := 1; 
            if ls_goodsstatus != 0 then 
              ai_respcode := -11 ; 
              as_resptext := 'SP3004--出错代码:-12 出错信息:一类商品数据错误,请检查商品状态或非营业点商品(Good First Error:Goods Status or Stor_id Error!)'; 
          return ; 
            end if; 
        elsif substr(in_trantype,3) = '04' then 
            if ls_tran_site != ls_store_id then 
               ai_respcode := -1; 
               as_resptext := 'SP3019--出错代码:-41 出错信息:商品不在本交易点库存'; 
               return; 
            end if; 
 
            ls_upstatus := 0; 
            if ls_goodsstatus != 1 then 
              ai_respcode := -4 ; 
              as_resptext := 'SP3004--出错代码:-04 出错信息:一类商品数据错误,请检查商品状态或非营业点商品(Good First Error:Goods Status or Stor_id Error!)'; 
          return ; 
            end if; 
        end if; 
        if ls_skip = '0' then 
           vs_resptext := 'SP3016--更新一类库存:UPDATE goods_first.....'; 
      UPDATE goods_first 
        SET goods_status=ls_upstatus,stor_id=in_transite 
       WHERE goods_sn=in_goods_no and goods_status=ls_goodsstatus; 
        end if; 
 
     elsif substr(in_trantype,1,2)='02' then 
        vs_resptext := 'SP3004--二类商品(GOODS_SECOND)'; 
        if ltrim(rtrim(ls_batchcode))='' or ls_batchcode is null then 
           ai_respcode := -2 ; 
           as_resptext := 'SP3005--二类商品批次码为空(batchcode is null)!'; 
           return ; 
        end if; 
 
    if substr(in_trantype,3) = '42' then 
      ls_store_id  := in_totransite; 
    else 
      ls_store_id  := in_transite; 
    end if; 
 
        vs_resptext := 'SP3006--二类商品统计:select sum(BATCH_SUM) from stock_sum_second...'; 
 
        select count(*) into ls_count 
          from stock_sum_second 
         where store_batch_code = ltrim(rtrim(ls_batchcode)) 
           and stor_id = ls_store_id; 
        if ls_count = 0 then 
          ls_secsum :=0; 
      else 
          select sum(batch_sum) into ls_secsum 
            from stock_sum_second 
           where store_batch_code = ltrim(rtrim(ls_batchcode)) 
             and stor_id = ls_store_id; 
        end if; 
 
        if substr(in_trantype,3) = '51' or substr(in_trantype,3) = '05' or substr(in_trantype,3) = '61'  or substr(in_trantype,3) = '41'  or substr(in_trantype,3) = '11'  or substr(in_trantype,3) = '12' then 
         if ls_secsum - ls_qty <0 then 
       ai_respcode := -1; 
       as_resptext := 'SP3009--出错代码:-1 出错信息:该商品大于库存数(count='||to_char(ls_count)||')'; 
       return; 
         end if; 
 
           ls_qty := 0 - ls_qty; 
        end if; 
 
        if ls_count>0 then 
           vs_resptext := 'SP3007--二类商品库存更新:UPDATE stock_sum_second...'; 
           UPDATE stock_sum_second 
              SET batch_sum = batch_sum + ls_qty 
            WHERE store_batch_code = ls_batchcode 
              and stor_id = ls_store_id; 
        else 
           if substr(in_trantype,3) = '01' or substr(in_trantype,3) = '42' then 
              vs_resptext := 'SP3008--二类商品库存插入错误:INSERT INTO stock_sum_second...'; 
              INSERT INTO stock_sum_second ( store_batch_code, stor_id, batch_sum) 
                VALUES(ls_batchcode,ls_store_id,ls_qty); 
      else 
       ai_respcode := -1; 
       as_resptext := 'SP3009--出错代码:-42 出错信息:该商品不在二类商品库存中'; 
       return; 
           end if; 
 
        end if; 
 
        /* 
        if substr(in_trantype,3) = '42' then 
           UPDATE stock_sum_second 
              SET batch_sum = batch_sum - ls_qty 
            WHERE store_batch_code = ls_batchcode 
              and stor_id = in_transite; 
        end if; 
        */ 
 
        vi_respcode := 0; 
        vs_resptext := 'ok'; 
 
     elsif substr(in_trantype,1,2)='03' and substr(in_trantype,3) = '05' then 
        vs_resptext := 'SP3013--删除3类商品失败'; 
    DELETE FROM stock_sum_third 
           WHERE model_code = in_modelcode 
            AND stor_rec_no = in_id; 
 
     elsif substr(in_trantype,1,2)='03' and substr(in_trantype,3) != '05' and substr(in_trantype,3) != '01' and substr(in_trantype,3,1) != '4'  and in_qtytype != '01'  then 
        if ltrim(rtrim(ls_model_code))='' or ls_model_code is null then 
           ai_respcode := -2 ; 
           as_resptext := 'SP3010--出错代码:-2 出错信息:model_code is null!'; 
           return ; 
        end if; 
        vs_resptext := 'GOODS_THIRD'; 
 
        if substr(in_trantype,3) = '52' or substr(in_trantype,3) = '62' or substr(in_trantype,3) = '04' then 
           OPEN c_third_b; 
        else 
           OPEN c_third; 
        end if; 
 
        LOOP 
 
        if substr(in_trantype,3) = '52' or substr(in_trantype,3) = '62'  or substr(in_trantype,3) = '04' then 
           FETCH c_third_b INTO ls_third_sn,ls_third_goods_sum,ls_third_count; 
           EXIT WHEN c_third_b%NOTFOUND; 
        else 
           FETCH c_third INTO ls_third_sn,ls_third_goods_sum,ls_third_count; 
           EXIT WHEN c_third%NOTFOUND; 
        end if; 
 -- ls_third_goods_sum 现有库存出，ls_third_count 该批的入库总额
           if substr(in_trantype,3) = '52' or substr(in_trantype,3) = '62'  or substr(in_trantype,3) = '04' or ls_99 = '1' then 
           
               if ls_third_count = ls_third_goods_sum then 
                  ls_skip := '1'; 
               elsif ls_third_count > ls_third_goods_sum then 
                  ls_skip := '0'; 
                  ls_qty := ls_third_count - ls_third_goods_sum; 
                  if ls_tempqty > ls_qty then 
                     ls_tempqty := ls_tempqty - ls_qty; 
                     ls_qty := 0 - ls_qty; 
                  else 
                     ls_qty := 0 - ls_tempqty; 
                     ls_tempqty := 0; 
                  end if; 
               else 
         ai_respcode := -2 ; 
         as_resptext := 'SP3011--出错代码:-2 出错信息:3类库存错误!'; 
         return ; 
               end if; 
           else 
               if ls_third_goods_sum > 0 and ls_tempqty >0 then 
                   ls_skip := '0'; 
               if ls_tempqty > ls_third_goods_sum then 
                  ls_qty := ls_third_goods_sum; 
                  ls_tempqty := ls_tempqty - ls_third_goods_sum; 
               else 
                  ls_qty := ls_tempqty; 
                  ls_tempqty := 0; 
               end if; 
               if ls_third_goods_sum - ls_qty < 0 then 
           ai_respcode := -2 ; 
           as_resptext := 'SP3011--出错代码:-2 出错信息:3类库存错误!'; 
           return ; 
               end if; 
           else 
               ls_skip := '1'; 
           end if; 
 
           end if; 
           vs_resptext := 'SP3011--更新三类商品库存错误:UPDATE stock_sum_third...'; 
           if ls_skip = '0' then 
             UPDATE stock_sum_third 
                SET stock_third_goods_sum = stock_third_goods_sum - ls_qty 
              WHERE model_code = ls_model_code 
                AND stock_third_sn = ls_third_sn; 
         end if; 
        --end if; 
        END LOOP; 
        if substr(in_trantype,3) = '52' or substr(in_trantype,3) = '62'  or substr(in_trantype,3) = '04' then 
           CLOSE c_third_b; 
        else 
           CLOSE c_third; 
        end if; 
 
        if ls_tempqty != 0 then 
           as_resptext := 'SP3014--三类商品库存不足'; 
           ai_respcode := -1; 
           return; 
        end if; 
        vs_resptext := 'End Run SP:Store_detail'; 
     end if; 
     vi_respcode := 0; 
     ai_respcode := vi_respcode; 
     as_resptext := vs_resptext; 
 
 
 
EXCEPTION 
   WHEN OTHERS THEN 
    ai_respcode := -1; 
    as_resptext := 'SP3012--异常出错:Store_detail Exception other error!'||vs_resptext; 
 return; 
 
END; 
 
