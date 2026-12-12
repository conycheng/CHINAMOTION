-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
select members_id,login_name,like_name,password,birthday,question,answer,email,
      real_name,sex,country,area,city,status,created_date,
      nation,native,userlastip,modifydate
from members_personal order by members_id;