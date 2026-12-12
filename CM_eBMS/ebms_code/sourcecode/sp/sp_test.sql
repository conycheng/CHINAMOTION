-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_test 
IS 
      ls_temp         VARCHAR2(100); 
 
BEGIN 
   select pers_name into ls_temp from employee where pers_username='lsw' ; 
 
EXCEPTION 
   WHEN OTHERS THEN 
 return; 
 
END; 
