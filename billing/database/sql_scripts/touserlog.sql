-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
insert into user_log(user_id,last_login_time,user_ip)
(select substrb(login_name,1,20),
 to_date(substrb(modifydate,1,19),'yyyy.mm.dd hh24:mi:ss'),
 substrb(userlastip,1,20)
 from members_personal );
