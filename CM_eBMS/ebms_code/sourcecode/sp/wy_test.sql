-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE wy_test 
( 
   ai_respcode OUT VARCHAR2) 
IS 
ls_dist_no    varchar2(20); 
ls_stor_id    varchar2(20); 
ls_sto_stor_id    varchar2(20); 
ls_model_code varchar2(20); 
ls_model_type varchar2(20); 
ls_goods_sn   varchar2(20); 
ls_goods_status   varchar2(20); 
ls_sum          number; 
ls_count        number; 
ls_dist_det_sn  number; 
 
 
cursor c_01 is 
select dist_no from distribute where sto_stor_id in (select stor_id from wy_transite) 
   and if_delete=0 
   and dist_road_flag=6; 
 
cursor c_02 is 
SELECT dist_det_sn,a.model_code,model_type,dist_det_sum from distribute_detail a,model b 
 where a.model_code = b.model_code 
   and dist_no = ls_dist_no; 
 
cursor c_03 is 
select goods_sn from distribute_goods_det where dist_no = ls_dist_no and dist_det_sn=ls_dist_det_sn; 
 
BEGIN 
  ai_respcode:='Begin'; 
  OPEN c_01 ; 
  LOOP 
  FETCH c_01 INTO ls_dist_no; 
  EXIT WHEN c_01%NOTFOUND; 
    select stor_id,sto_stor_id into ls_stor_id,ls_sto_stor_id from distribute 
     where dist_no = ls_dist_no ; 
 
    update distribute 
       set dist_desc=dist_desc||'--2001.08.16在途数割接',dist_road_flag=0 
     where dist_no = ls_dist_no ; 
 
    OPEN c_02 ; 
    LOOP 
    FETCH c_02 INTO ls_dist_det_sn,ls_model_code,ls_model_type,ls_sum; 
    EXIT WHEN c_02%NOTFOUND; 
   update store_sum 
      set onroad_sum = onroad_sum - ls_sum 
    where stor_id = ls_stor_id 
      and model_code = ls_model_code; 
 
   select count(*) into ls_count from store_sum 
    where stor_id = ls_sto_stor_id 
      and model_code = ls_model_code; 
 
   if ls_count = 0 then 
      insert into store_sum (stor_id,model_code,store_sum) 
      values(ls_sto_stor_id,ls_model_code,nvl(ls_sum,0) ); 
   else 
     update store_sum 
       set store_sum = store_sum + ls_sum 
     where stor_id = ls_sto_stor_id 
       and model_code = ls_model_code; 
      end if; 
 
     if ls_model_type = '01' then 
        OPEN c_03 ; 
        LOOP 
        FETCH c_03 INTO ls_goods_sn; 
        EXIT WHEN c_03%NOTFOUND; 
        select count(*) into ls_count 
          from goods_first 
         where goods_sn = ls_goods_sn 
           and stor_id = ls_stor_id 
           and goods_desc is null 
           and goods_status=6; 
 
        if ls_count > 0 then 
         update goods_first 
            set goods_status=0 , 
                goods_desc=goods_desc||'-'||stor_id||'-2001.08.16在途数割接', 
                stor_id = ls_sto_stor_id 
          where goods_status=6 
            and goods_sn = ls_goods_sn; 
        end if; 
        END LOOP; 
        CLOSE c_03; 
     end if; 
    END LOOP; 
    CLOSE c_02; 
  END LOOP; 
  CLOSE c_01; 
  ai_respcode:='End'; 
  return ; 
EXCEPTION 
  WHEN others THEN 
  rollback; 
END; 
