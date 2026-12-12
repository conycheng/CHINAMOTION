create or replace procedure mms_mo_put_mms_id
(
 p_mms_id mms_mo_ind.mms_id%type,
 p_mms_path mms_mo_ind.filepath%type,
 p_mms_file mms_mo_ind.filename%type,
 p_cat_id   mms_mo_ind.category_id%type,
 rtn_code out varchar2
) 
is
 /**
  * save mo mms message filename & path to table mms_mo_ind 
  */
begin
     rtn_code := '9';
     insert into mms_mo_ind(mms_id,filepath,filename,category_id)
            values ( p_mms_id, p_mms_path, p_mms_file, p_cat_id);
     
     commit;    
     rtn_code := '0'; 
exception when others then
     rollback;
     
end mms_mo_put_mms_id;
/
