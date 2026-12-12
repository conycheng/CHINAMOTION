-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
insert into members_personal1 
(select members_id,login_name,like_name,password,to_date(birthday,'yyyy.mm.dd hh24:mi:ss'),
question,answer,email,real_name,sex,country,area,city,if_hidden,if_contact,status,
to_date(substrb(created_date,1,19),'yyyy.mm.dd hh24:mi:ss'),url,stature,weight,diploma,
nation,works,blood_type,belief,marriage,native,intro,selfhood,fond,
to_date(substrb(star_date,1,19),'yyyy.mm.dd hh24:mi:ss'),to_number(star_sign),to_number(star_apply),
to_number(usercredit),to_number(userlevel),usericon,userarming,to_number(userenable),
useroicq,userphoto,userresume,userlastip,to_date(substrb(modifydate,1,19),'yyyy.mm.dd hh24:mi:ss'),
flea_attest,flea_estop from members_personal);
commit work;