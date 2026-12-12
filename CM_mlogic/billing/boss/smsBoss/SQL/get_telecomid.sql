-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
**  Search TeleCom's ID by MobileNumber and Return it
**  约定：表mobilenumber_list的start_number和end_number
**  皆补足11位长，start_number后补'0'，
**                end_number后补'9'。
**  History:
**    01. 2003/07/15 Created by lauhwa
**    02. 2003/08/05 决定不使用了
*/
create or replace function GetTeleComId
 (p_mobile_mo in  varchar2
 )
return varchar2
is
r_telecom_id telecom_list.telecom_id%type;
begin
  begin
    select telecom_id into r_telecom_id
      from mobilenumber_list 
      where p_mobile_mo between start_number and end_number; 
  exception
    when no_data_found then
      r_telecom_id := '*';
  end;
  return r_telecom_id;
end;
/
show errors;

