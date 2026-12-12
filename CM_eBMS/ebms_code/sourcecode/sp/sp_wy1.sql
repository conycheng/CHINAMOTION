-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace  PROCEDURE sp_wy1( 
      ai_respcode    OUT NUMBER, 
      as_resptext    OUT VARCHAR2 
) IS 
      vi_respcode     NUMBER; 
      vs_resptext     VARCHAR2(100); 
 
      ls_qty          NUMBER; 
      ls_tempqty      NUMBER; 
      ls_count        NUMBER; 
      ls_secsum       NUMBER; 
      ls_find         NUMBER; 
      ls_upstatus     NUMBER; 
      ls_skip         VARCHAR2(1); 
      ls_modelcode    VARCHAR2(30); 
      ls_goods_sn    VARCHAR2(30); 
 
 cursor c_one is 
 select model_code ,goods_sn from goods_first where stor_id='P007'; 
 
 
BEGIN 
   ls_secsum := 1; 
   OPEN c_one; 
   LOOP 
 
   FETCH c_one INTO ls_modelcode,ls_goods_sn; 
   EXIT WHEN c_one%NOTFOUND; 
 
   INSERT INTO retail_goods_detail values ('0',ls_modelcode,'',ls_secsum,1,600,ls_goods_sn,'1',600,0); 
 
   ls_secsum := ls_secsum + 1; 
   END LOOP; 
   CLOSE c_one; 
   commit; 
EXCEPTION 
   WHEN OTHERS THEN 
 return; 
 
END; 
