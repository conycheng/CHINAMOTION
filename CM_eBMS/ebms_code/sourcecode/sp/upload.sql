-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE upload( 
      ai_respcode    OUT NUMBER, 
      as_resptext    OUT VARCHAR2 
) IS 
 ls_transite varchar2(20); 
 ls_billno varchar2(20); 
 ls_orderbill varchar2(20); 
 ls_batchcode varchar2(20); 
 ls_modecode varchar2(20); 
 ls_sucode varchar2(20); 
 ls_outcode varchar2(20); 
 ls_outcodeend varchar2(20); 
 ls_count number; 
 ls_sum number; 
 ls_pid number; 
 i number; 
 j number; 
 ii number; 
 ls_store_sum number; 
 ls_detail number; 
 
/* 
 CURSOR C_TRANSITE IS 
    select scode,sucode 
      from st_temp 
  group by scode,sucode; 
*/ 
 CURSOR C_TRANSITE IS 
    select scode,sucode 
      from st_temp 
--     where scode   in ('Z023') 
  group by scode,sucode; 
 
 
 --01 
 CURSOR C_detail_01 IS 
    select MODE_CODE,OUT_CODE,MSUM,PID,SUCODE,BATCH_CODE,OUT_CODE_END 
      from st_temp a,model b 
     where a.SCODE=ls_transite 
       and a.sucode = ls_sucode 
       and a.MODE_CODE = b.model_code 
       and b.model_type='01'; 
 --02 
 CURSOR C_detail_02 IS 
    select BATCH_CODE,MODE_CODE,sucode,sum(MSUM) 
      from st_temp a,model b 
     where a.SCODE=ls_transite 
       and a.sucode = ls_sucode 
       and a.MODE_CODE = b.model_code 
       and b.model_type ='02' 
   group by BATCH_CODE,MODE_CODE,sucode; 
/* 
    select MODE_CODE,OUT_CODE,MSUM,PID,SUCODE,BATCH_CODE 
      from st_temp a,model b 
     where a.SCODE=ls_transite 
       and a.MODE_CODE = b.model_code 
       and b.model_type ='02'; 
*/ 
 --03 
 CURSOR C_detail_03 IS 
 select MODE_CODE,sucode,sum(MSUM) 
      from st_temp a,model b 
     where a.SCODE=ls_transite 
       and a.sucode = ls_sucode 
       and a.MODE_CODE = b.model_code 
       and b.model_type ='03' 
  group by mode_code,sucode; 
/* 
    select MODE_CODE,OUT_CODE,MSUM,PID,SUCODE,BATCH_CODE 
      from st_temp a,model b 
     where a.SCODE=ls_transite 
       and a.MODE_CODE = b.model_code 
       and b.model_type ='03'; 
*/ 
BEGIN 
  update st_temp set sucode = 'OTH' where sucode is null; 
  update st_temp set sucode = 'OTH' 
   where sucode not in (select supply_id from supplier); 
 ai_respcode := -1; 
 as_resptext := 'Begin'; 
 i :=0; 
 j:=0; 
 OPEN C_TRANSITE; 
 LOOP 
  FETCH C_TRANSITE INTO ls_transite,ls_sucode; 
   EXIT WHEN C_TRANSITE%NOTFOUND; 
  ls_billno := 'OB'||ls_transite||'-'||ls_sucode; 
  ls_orderbill := 'SB'||ls_transite||'-'||ls_sucode; 
  if ls_sucode='' or ls_sucode is null then 
     ls_sucode:= 'OTH'; 
  end if; 
 
  as_resptext := 'insert into STOCK_REC transite:'||ls_transite||'billno:'||ls_billno||'orderbill:'||ls_orderbill||'i='||to_char(i); 
  insert into STOCK_REC(STOC_NO,SUPPLY_ID,STOC_DATE,STOC_MARK,PERS_USERNAME,IF_DELETE,STOR_ID) 
  values(ls_orderbill,ls_sucode,sysdate,'割接定单new','TEMP','0',ls_transite); 
 
 
  as_resptext := 'insert into STORE_IN_REC'||ls_transite||'billno:'||ls_billno; 
  insert into STORE_IN_REC(STOR_ID,STOC_NO,STOR_REC_TIME,STOR_REC_MARK,PERS_USERNAME,IF_DELETE,STOR_REC_NO) 
  values(ls_transite,ls_orderbill,sysdate,'割接数据new','TEMP',0,ls_billno); 
 
/*============================================*/ 
  OPEN C_detail_01; 
  LOOP 
    FETCH C_detail_01 INTO ls_modecode,ls_outcode,ls_sum,ls_pid,ls_sucode,ls_batchcode,ls_outcodeend; 
     EXIT WHEN C_detail_01%NOTFOUND; 
    ------- 
    if ls_outcodeend='' or ls_outcodeend is null then 
       ls_count :=1; 
    else 
       ls_count := ls_outcodeend - ls_outcode + 1; 
    end if; 
    if ls_batchcode='' or ls_outcodeend is null then 
       SELECT SEQ_BATCH_TEMP.NEXTVAL into  ls_batchcode FROM DUAL; 
    else 
       ls_batchcode := ls_batchcode; 
    end if; 
    if ls_sucode='' or ls_sucode is null then 
       ls_sucode:= 'OTH'; 
    end if; 
    -------- 
    j:=j+1; 
    as_resptext := 'select'; 
 
    select count(*) into ls_detail from stock_detail 
     where model_code=ls_modecode 
       and stoc_no=ls_orderbill; 
 
    if ls_detail>0 then 
        update stock_detail set STOCK_DETAIL_COUNT=STOCK_DETAIL_COUNT+ls_count 
         where model_code=ls_modecode and stoc_no=ls_orderbill; 
    else 
      insert into  STOCK_DETAIL(STOC_NO,STOCK_DETAIL_SN,MODEL_CODE,STOCK_DETAIL_COUNT) 
      values(ls_orderbill,j,ls_modecode,ls_count); 
    end if; 
 
    SELECT SEQ_BATCH_TEMP.NEXTVAL into  ls_batchcode FROM DUAL; 
    as_resptext := '01-insert into STORE_IN_DETAIL billno:'||ls_billno||'batchcode:'||ls_batchcode||'ls_modecode:'||ls_modecode||'count:'||ls_count; 
    insert into STORE_IN_DETAIL(STOR_REC_NO,STORE_BATCH_CODE,MODEL_CODE,STORE_IN_DET_COUNT,STOR_REC_MARK) 
    values(ls_billno,ls_batchcode,ls_modecode,ls_count,'01'); 
    as_resptext := '01-OK'; 
    select sum(STORE_SUM) into ls_store_sum from store_sum 
     where MODEL_CODE = ls_modecode 
       and STOR_ID = ls_transite; 
    if to_char(ls_store_sum)='' or ls_store_sum is null then 
       insert into store_sum(STOR_ID,MODEL_CODE,STORE_SUM) 
       values(ls_transite,ls_modecode,ls_count); 
    else 
       update store_sum set store_sum=store_sum + ls_count 
        where stor_id = ls_transite 
          and model_code = ls_modecode; 
    end if; 
    ii :=0; 
    if ls_count =1 then 
      as_resptext := '=1-insert into goods_first transite:'||ls_transite||'billno:'||ls_billno||'batchcode:'||ls_batchcode||'modecode:'||ls_modecode||'count:'||ls_count||'outcode'||ls_outcode||'--'||as_resptext; 
      insert into goods_first(MODEL_CODE,STOR_ID,STORE_BATCH_CODE,GOODS_SN,GOODS_STATUS,STOR_REC_NO) 
      values(ls_modecode,ls_transite,ls_batchcode,ls_outcode,0,ls_billno); 
    else 
        while ii<ls_count loop 
        as_resptext := '>1-insert into goods_first billno:'||ls_billno||'batchcode:'||ls_batchcode||'modecode:'||ls_modecode||'count:'||ls_count||'outcode:'||ls_outcode||'ii:'||to_char(ii); 
        insert into goods_first(MODEL_CODE,STOR_ID,STORE_BATCH_CODE,GOODS_SN,GOODS_STATUS,STOR_REC_NO) 
        values(ls_modecode,ls_transite,ls_batchcode,ls_outcode,0,ls_billno); 
        ls_outcode := ls_outcode +1; 
        ii := ii+1; 
      end loop; 
    end if; 
    update st_temp set flag='Y' where MODE_CODE=ls_modecode and OUT_CODE=ls_outcode and SCODE=ls_transite; 
    as_resptext := 'END loop'; 
  END LOOP; 
  as_resptext := 'END loop OK'; 
  CLOSE C_detail_01; 
 
/*============================================*/ 
OPEN C_detail_02; 
LOOP 
as_resptext := 'C_detail_02 loop OK'; 
--ls_batchcode:=''; 
--ls_sucode:=''; 
FETCH C_detail_02 INTO ls_batchcode,ls_modecode,ls_sucode,ls_sum; 
 EXIT WHEN C_detail_02%NOTFOUND; 
if ls_batchcode='' or ls_batchcode is null then 
  ai_respcode := -1; 
  as_resptext := 'Error:C_detail_02'; 
  rollback; 
   return; 
end if; 
if ls_sucode='' or ls_sucode is null then 
   ls_sucode:= 'OTH'; 
end if; 
 
j:=j+1; 
as_resptext := 'select count(*)'; 
select count(*) into ls_detail from stock_detail 
 where model_code=ls_modecode 
   and stoc_no=ls_orderbill; 
 
if ls_detail>0 then 
    as_resptext := '02--update stock_detail billno:'||ls_billno||'batchcode:'||ls_batchcode||'modelcode:'||ls_modecode||'sum:'||to_char(ls_sum); 
    update stock_detail set STOCK_DETAIL_COUNT=STOCK_DETAIL_COUNT+ls_sum 
     where model_code=ls_modecode and stoc_no=ls_orderbill; 
else 
    as_resptext := '02--insert into  STOCK_DETAIL billno:'||ls_billno||'batchcode:'||ls_batchcode||'modelcode:'||ls_modecode||'sum:'||to_char(ls_sum); 
  insert into  STOCK_DETAIL(STOC_NO,STOCK_DETAIL_SN,MODEL_CODE,STOCK_DETAIL_COUNT) 
  values(ls_orderbill,j,ls_modecode,ls_sum); 
end if; 
 
select count(*) into ls_detail from STORE_IN_DETAIL 
 where STORE_BATCH_CODE=ls_batchcode 
 and MODEL_CODE=ls_modecode 
-- and STOR_REC_NO=ls_billno 
; 
 
if ls_detail>0 then 
  as_resptext := '02--update STORE_IN_DETAIL'; 
  update STORE_IN_DETAIL set STORE_IN_DET_COUNT=STORE_IN_DET_COUNT + ls_sum 
   where STORE_BATCH_CODE=ls_batchcode 
     and MODEL_CODE=ls_modecode 
     --and STOR_REC_NO=ls_billno 
     ; 
else 
 as_resptext := '02--insert into STORE_IN_DETAIL billno:'||ls_billno||'batchcode:'||ls_batchcode||'modelcode:'||ls_modecode||'sum:'||to_char(ls_sum); 
 insert into STORE_IN_DETAIL(STOR_REC_NO,STORE_BATCH_CODE,MODEL_CODE,STORE_IN_DET_COUNT,STOR_REC_MARK) 
 values(ls_billno,ls_batchcode,ls_modecode,ls_sum,'02'); 
 as_resptext := '02--insert OK'; 
end if; 
 
select sum(STORE_SUM) into ls_store_sum from store_sum 
 where MODEL_CODE = ls_modecode 
   and STOR_ID = ls_transite; 
if to_char(ls_store_sum)='' or ls_store_sum is null then 
   as_resptext := 'null:insert into store_sum'; 
   insert into store_sum(STOR_ID,MODEL_CODE,STORE_SUM) 
   values(ls_transite,ls_modecode,ls_sum); 
else 
   as_resptext := '02-update store_sum set transite:'||ls_transite||'--modelcode:'||ls_modecode||'sum:'||to_char(ls_sum); 
   update store_sum set store_sum=store_sum + ls_sum 
    where stor_id = ls_transite 
      and model_code = ls_modecode; 
end if; 
 
select count(*) into ls_detail from STOCK_SUM_SECOND 
 where STORE_BATCH_CODE=ls_batchcode 
 and STOR_ID=ls_transite; 
if ls_detail>0 then 
  as_resptext := '02-insert into STOCK_SUM_SECOND batchcode:'||ls_batchcode||'transite:'||ls_transite||'sum:'||to_char(ls_sum); 
  update STOCK_SUM_SECOND set BATCH_SUM = BATCH_SUM + ls_sum 
   where STORE_BATCH_CODE = ls_batchcode 
     and STOR_ID = ls_transite; 
else 
  as_resptext := '02-insert into STOCK_SUM_SECOND batchcode:'||ls_batchcode||'transite:'||ls_transite||'sum:'||to_char(ls_sum); 
  insert into STOCK_SUM_SECOND(STORE_BATCH_CODE,STOR_ID,BATCH_SUM) 
  values(ls_batchcode,ls_transite,ls_sum); 
end if; 
 
update st_temp set flag='Y' where BATCH_CODE=ls_batchcode and SCODE=ls_transite; 
 
END LOOP; 
 
CLOSE C_detail_02; 
 
/*============================================*/ 
OPEN C_detail_03; 
LOOP 
ls_batchcode:=''; 
ls_sucode:=''; 
FETCH C_detail_03 INTO ls_modecode,ls_sucode,ls_sum; 
 EXIT WHEN C_detail_03%NOTFOUND; 
if ls_batchcode='' or ls_batchcode is null then 
   SELECT SEQ_BATCH_TEMP.NEXTVAL into  ls_batchcode FROM DUAL; 
end if; 
if ls_sucode='' or ls_sucode is null then 
   ls_sucode:= 'OTH'; 
end if; 
 
j:=j+1; 
select count(*) into ls_detail from stock_detail 
 where model_code=ls_modecode 
   and stoc_no=ls_orderbill; 
 
if ls_detail>0 then 
    update stock_detail set STOCK_DETAIL_COUNT=STOCK_DETAIL_COUNT+ls_sum 
     where model_code=ls_modecode and stoc_no=ls_orderbill; 
else 
  insert into  STOCK_DETAIL(STOC_NO,STOCK_DETAIL_SN,MODEL_CODE,STOCK_DETAIL_COUNT) 
  values(ls_orderbill,j,ls_modecode,ls_sum); 
end if; 
 
as_resptext := '03--insert into STORE_IN_DETAIL billno:'||ls_billno||'batchcode:'||ls_batchcode||'modelcode:'||ls_modecode||'sum:'||to_char(ls_sum); 
insert into STORE_IN_DETAIL(STOR_REC_NO,STORE_BATCH_CODE,MODEL_CODE,STORE_IN_DET_COUNT,STOR_REC_MARK) 
values(ls_billno,ls_batchcode,ls_modecode,ls_sum,'03'); 
 
as_resptext := '03--select sum(STORE_SUM) billno:'||ls_billno||'batchcode:'||ls_batchcode||'modelcode:'||ls_modecode||'sum:'||to_char(ls_sum); 
select sum(STORE_SUM) into ls_store_sum from store_sum 
 where MODEL_CODE = ls_modecode 
   and STOR_ID = ls_transite; 
if to_char(ls_store_sum)='' or ls_store_sum is null then 
   as_resptext := '03--insert into store_sum billno:'||ls_billno||'ls_transite:'||ls_transite||'modelcode:'||ls_modecode||'sum:'||to_char(ls_sum); 
 
   insert into store_sum(STOR_ID,MODEL_CODE,STORE_SUM) 
   values(ls_transite,ls_modecode,ls_sum); 
else 
   as_resptext := '03--update store_sum  billno:'||ls_billno||'batchcode:'||ls_batchcode||'modelcode:'||ls_modecode||'sum:'||to_char(ls_sum); 
   update store_sum set store_sum=store_sum + ls_sum 
    where stor_id = ls_transite 
      and model_code = ls_modecode; 
end if; 
 
i:=i+1; 
as_resptext := '03--insert into STOCK_SUM_THIRD billno:'||ls_billno||'ls_transite:'||ls_transite||'modelcode:'||ls_modecode||'sum:'||to_char(ls_sum)||'i='||to_char(i); 
 
insert into STOCK_SUM_THIRD 
(MODEL_CODE,STOCK_THIRD_SN,STOCK_THIRD_IN_TIME,STOCK_THIRD_GOODS_SUM,STOCK_THIRD_COUNT,STOR_REC_NO) 
values(ls_modecode,i,sysdate,ls_sum,ls_sum,ls_billno); 
 
update st_temp set flag='Y' where MODE_CODE=ls_modecode and SCODE=ls_transite; 
 
END LOOP; 
CLOSE C_detail_03; 
 
/*============================================*/ 
 
 
 
END LOOP; 
CLOSE C_TRANSITE; 
 
--commit; 
ai_respcode := 0; 
as_resptext := 'COMMIT OK'; 
 
EXCEPTION 
   WHEN OTHERS THEN 
    --rollback; 
    ai_respcode := -1; 
    as_resptext := '异常出错'||as_resptext; 
   return; 
END; 
