-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
CREATE OR REPLACE PROCEDURE pay_tran_detail( 
      in_id          IN  VARCHAR2, 
      in_modelcode   IN  VARCHAR2, 
      in_batchcode   IN  VARCHAR2, 
      in_goods_sn    IN  VARCHAR2, 
      in_goodsdetsn  IN  NUMBER, 
      in_saleplan    IN  VARCHAR2, 
      in_pack        IN  NUMBER, 
      in_packqty     IN  NUMBER, 
      in_packamount  IN  NUMBER, 
      in_qty         IN  NUMBER, 
      in_qtyamount   IN  NUMBER, 
      in_trantype    IN  VARCHAR2, 
 
      ai_respcode    OUT NUMBER, 
      as_resptext    OUT VARCHAR2 
) IS 
 
      vi_respcode     NUMBER; 
      vs_resptext     VARCHAR2(100); 
 
      ls_sale_plan_sn     RETAIL_GOODS_DETAIL.sale_plan_sn%TYPE; 
      ls_retail_tran_sn   RETAIL_GOODS_DETAIL.retail_tran_sn%TYPE; 
      ls_model_code       RETAIL_GOODS_DETAIL.model_code%TYPE; 
      ls_store_batch_code RETAIL_GOODS_DETAIL.store_batch_code%TYPE; 
      ls_goods_sn         RETAIL_GOODS_DETAIL.goods_sn%TYPE; 
      ls_goods_det_sn     RETAIL_GOODS_DETAIL.retail_goods_det_sn%TYPE; 
      ls_goods_det_sum    RETAIL_GOODS_DETAIL.retail_goods_det_sum%TYPE; 
      ls_goods_det_money  RETAIL_GOODS_DETAIL.retail_goods_det_money%TYPE; 
 
      ls_count        NUMBER; 
 
 
BEGIN 
  ls_model_code       := in_modelcode; 
  ls_store_batch_code := in_batchcode; 
  ls_goods_sn         := in_goods_sn ; 
  ls_goods_det_sn     := in_goodsdetsn; 
  ls_sale_plan_sn     := in_saleplan; 
  ls_retail_tran_sn   := in_id; 
  ls_goods_det_sum    := in_qty; 
  ls_goods_det_money  := in_qtyamount; 
 
 
  vi_respcode := 0; 
  vs_resptext := 'OK'; 
 
 
  if in_trantype = 'DEL' then 
     vs_resptext := 'DELETE FROM retail_goods_detail'; 
     DELETE FROM retail_goods_detail 
           WHERE retail_tran_sn = ls_retail_tran_sn; 
 
     vs_resptext := 'DELETE FROM retail_tran_detail'; 
     DELETE FROM retail_tran_detail 
           WHERE retail_tran_sn = ls_retail_tran_sn; 
 
     vs_resptext := 'DELETE FROM retail_tran'; 
     DELETE FROM retail_tran 
           WHERE retail_tran_sn = ls_retail_tran_sn; 
 
     vs_resptext := 'DELETE OK'; 
  elsif in_trantype = 'UPDATE' then 
     vs_resptext := 'DELETE FROM retail_goods_detail'; 
     DELETE FROM retail_goods_detail 
           WHERE retail_tran_sn = ls_retail_tran_sn; 
 
     vs_resptext := 'DELETE FROM retail_tran_detail'; 
     DELETE FROM retail_tran_detail 
           WHERE retail_tran_sn = ls_retail_tran_sn; 
     vs_resptext := 'UPDATE(del) OK'; 
  elsif in_trantype = 'ADD' and in_pack=1 then 
     vs_resptext := 'AddPack1:SELECT count(*) FROM retail_tran_detail'; 
     SELECT count(*) 
       INTO ls_count 
       FROM retail_tran_detail 
      WHERE retail_tran_sn = in_id 
        AND sale_plan_sn = in_saleplan  ; 
 
     if ls_count = 0 then 
       vs_resptext := 'AddPack1:INSERT INTO retail_tran_detail'; 
       INSERT INTO retail_tran_detail 
         (retail_TRAN_SN,RETAIL_DET_GOODS_NUMS,RETAIL_DET_AMOUNT,SALE_PLAN_SN,RETAIL_DET_IF_PACK) 
        VALUES (in_id,in_packqty,in_packamount,in_saleplan,1); 
       vi_respcode := 0; 
     else 
       vi_respcode := 10; 
       vs_resptext := 'Pack1:Skip insert'; 
     end if; 
  elsif in_trantype = 'ADD' and in_pack=0 then 
     vs_resptext := 'AddPack0:SELECT count(*) FROM retail_tran_detail'; 
     SELECT count(*) 
       INTO ls_count 
       FROM retail_tran_detail 
      WHERE retail_tran_sn = in_id 
        AND sale_plan_sn = in_saleplan  ; 
 
     if ls_count = 0 then 
        vs_resptext := 'AddPack0:INSERT retail_tran_detail in_id='||in_id; 
        INSERT INTO retail_tran_detail 
          (retail_TRAN_SN,RETAIL_DET_GOODS_NUMS,RETAIL_DET_AMOUNT,SALE_PLAN_SN,RETAIL_DET_IF_PACK) 
        VALUES (ls_retail_tran_sn,nvl(in_packqty,0),nvl(in_packamount,0),ls_sale_plan_sn,0); 
        vi_respcode := 0; 
     else 
       vi_respcode := 10; 
       vs_resptext := 'Pack0:Skip insert'; 
     end if; 
  end if; 
 
  if in_trantype = 'ADD' and vi_respcode = 0 then 
        vs_resptext := 'AddPack0:INSERT retail_goods_detail '; 
        INSERT INTO retail_goods_detail 
               (sale_plan_sn, retail_tran_sn, model_code, store_batch_code, 
                goods_sn, retail_goods_det_sn, retail_goods_det_sum, 
                retail_goods_det_money) 
        VALUES (ls_sale_plan_sn, ls_retail_tran_sn, ls_model_code, ls_store_batch_code, 
                ls_goods_sn, ls_goods_det_sn,nvl(ls_goods_det_sum,0),nvl(ls_goods_det_money,0)); 
        vs_resptext := 'ADD OK'; 
  end if; 
 
  ai_respcode := vi_respcode; 
  as_resptext := vs_resptext; 
 
 
  return ; 
EXCEPTION 
   WHEN OTHERS THEN 
    ai_respcode := -1; 
    as_resptext := vs_resptext; 
 return; 
 
END; 
