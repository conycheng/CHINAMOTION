-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--该过程用于产生客户交费信息
--name sp_dms_receipt_fee
--create by kevin 98.8.17
--modify by kevin 98.9.3

CREATE OR REPLACE PROCEDURE sp_dms_receipt_fee
( v_cust_id    IN VARCHAR2,
  v_fee_num    IN NUMBER,
  v_tran_site  IN VARCHAR2,
  v_opr        IN VARCHAR2,
  v_debit_id   OUT VARCHAR2,
  v_receipt_id OUT VARCHAR2,
  v_flag       OUT VARCHAR2,
  v_err_code   OUT NUMBER,
  v_err_desc   OUT VARCHAR2
)IS
   ls_err_desc   VARCHAR2(100);
   ls_debit_id   VARCHAR2(10);
   ls_fee_type   VARCHAR2(2);
   li_qty        NUMBER(3);
   ld_unit_fee   NUMBER(10,2);
   ld_fee        NUMBER(10,2);
   ld_all_fee    NUMBER(10,2);
   ls_receipt_id    VARCHAR2(10);
   ls_user_type  VARCHAR2(1);
   ls_flag       VARCHAR2(1);
   li_flag       NUMBER(5) :=1;

   CURSOR C_DET IS
     SELECT fee_type,qty,unit_fee,fee From dms_tmp_debit_note_det where 
           dms_debit_id=ls_debit_id;
   CURSOR C_RECEIPT IS 
         Select dms_debit_id,amount  From dms_debit_note
           where cust_id=v_cust_id and settle_flag='N';

BEGIN
  
   Open c_receipt;
   Loop
   Fetch c_receipt Into ls_debit_id,ld_all_fee;
   Exit When c_receipt%NOTFOUND;
      li_flag :=li_flag + 1;
      Select dms_receipt_id_seq.NEXTVAL into ls_receipt_id From dual;
      INSERT INTO dms_tmp_receipt (dms_receipt_id,cust_id,pay_type,amount,flag,
             tran_site,tran_date,opr)
      VALUES(ls_receipt_id,v_cust_id,'C',ld_all_fee,'C',v_tran_site,sysdate,v_opr);
      INSERT INTO dms_tmp_debit_note_det (select * from dms_debit_note_det 
       where dms_debit_id=ls_debit_id);
      INSERT INTO dms_tmp_debit_receipt VALUES(ls_receipt_id,ls_debit_id);

   if v_fee_num>1 then
      Open c_det;
      loop
         Fetch c_det Into ls_fee_type,li_qty,ld_unit_fee,ld_fee;
         Exit when C_DET%NOTFOUND;
         if ls_fee_type='02' then
            Update dms_tmp_debit_note_det Set qty=v_fee_num,
                   fee=ld_fee+ld_unit_fee * (v_fee_num-1)
            Where dms_debit_id=ls_debit_id and fee_type='02';
            Select sum(fee) Into ld_all_fee From dms_tmp_debit_note_det
              where dms_debit_id=ls_debit_id;
            Update dms_tmp_receipt Set amount=ld_all_fee 
                Where dms_receipt_id=ls_receipt_id;
         end if;
      end loop;
      CLOSE C_DET;
   end if;  
   End loop;
   Close c_receipt;
   ls_flag :='O';
  if li_flag=1 then
    Select service_type Into ls_user_type From dms_cust where cust_id=v_cust_id;
    select price into ld_unit_fee from dms_month_price where fee_type='02' and 
           service_type=ls_user_type;
    Select dms_receipt_id_seq.NEXTVAL into ls_receipt_id From dual;
    ld_all_fee :=ld_unit_fee*v_fee_num;
    INSERT INTO dms_tmp_receipt (dms_receipt_id,cust_id,pay_type,amount,flag,
             tran_site,tran_date,opr)
      VALUES(ls_receipt_id,v_cust_id,'C',ld_all_fee,'C',v_tran_site,sysdate,v_opr);
    Select dms_debit_id_seq.NextVal Into ls_debit_id from dual;
    Insert into dms_tmp_debit_note_det(dms_debit_id,fee_type,unit_fee,qty,fee)
       Values(ls_debit_id,'02',ld_unit_fee,v_fee_num,ld_all_fee);
   
    INSERT INTO dms_tmp_debit_receipt VALUES(ls_receipt_id,ls_debit_id);
    ls_flag :='N'; 
  end if;
  COMMIT;
  v_debit_id :=ls_debit_id;
  v_receipt_id :=ls_receipt_id;
  v_err_code :=0;
  v_err_desc :='success';
  v_flag :=ls_flag;
EXCEPTION WHEN OTHERS THEN
  ROLLBACK;
  v_err_code :=SQLCODE;
  v_err_desc :=ls_err_desc||SQLERRM;
END;
/