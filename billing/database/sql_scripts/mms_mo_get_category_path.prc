create or replace procedure mms_mo_get_category_path
(
 p_category_id mms_category.category_id%type,
 rtn_pathname out varchar2,
 rtn_code out varchar2
)
is
/**
 * get mms_mo path from cateory_id
 * created by zhst 2003/12/5
 */
begin
  rtn_code := '0';
  select mms_category.filepath 
  into rtn_pathname 
  from mms_category
  where mms_category.category_id = p_category_id;
  
exception when others then
  rtn_code := '9';
  
end mms_mo_get_category_path;
/
