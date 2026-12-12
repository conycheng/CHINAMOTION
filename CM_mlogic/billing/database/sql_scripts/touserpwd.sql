-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
insert into user_pwd(user_id,pw_question,pw_answer,email)
(select substrb(login_name,1,20),question,answer,substrb(email,1,20)
 from members_personal );
