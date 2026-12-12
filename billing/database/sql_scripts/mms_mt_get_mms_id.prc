create or replace procedure mms_mt_get_mms_id
(
 p_mms_id mms_mt_ind.mms_id%type,
 rtn_name out varchar2,
 rtn_path out varchar2,
 rtn_code out varchar2
) 
is
  v_cat_path mms_category.filepath%type;
  v_mms_path mms_mt_ind.filepath%type;
  v_mms_file mms_mt_ind.filename%type;
  v_cat_id mms_mt_ind.category_id%type;
begin
/** 
 * get mt mms_id from category and mms_mt_ind
 */
 select category_id,filepath,filename
        into v_cat_id,v_mms_path,v_mms_file
        from mms_mt_ind
        where mms_id = p_mms_id;
        
 select filepath into v_cat_path
        from mms_category
        where category_id = v_cat_id;
 
 rtn_name :=   v_cat_path || '/' ||
               v_mms_path || '/' ||
               v_mms_file;
 rtn_path :=   v_cat_path || '/' ||
               v_mms_path;
               
 rtn_code := '0';
 
end mms_mt_get_mms_id;
/
