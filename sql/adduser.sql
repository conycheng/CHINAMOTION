-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 create user ers IDENTIFIED BY __SET_AT_DEPLOY__

 grant connect to ers;

 grant resource to ers;

create or replace PROCEDURE sp_get_bms_password(
      as_password  OUT VARCHAR2
) IS
BEGIN
as_password := '__SET_AT_DEPLOY__';
END;
