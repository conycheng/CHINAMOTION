-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
insert into users(user_id,emp_name,password,user_type,status,first_name,
                  last_name,nick_name,sex,notion,country,city,
                  email,radius_id,attribute)
(select substrb(login_name,1,20),substrb(real_name,1,20),substrb(password,1,20),0,
        decode(status,'1',-1,'Ture',0,0),
        substrb(real_name,1,4),substrb(real_name,5,16),substrb(like_name,1,40),
        decode(sex,'True',0,'False',1,1),substrb(nation,1,20),
        substrb(country,1,20),substrb(city,1,20),
        substrb(email,1,20),radiusid_seq.nextval,'User-Password' 
 from members_personal );