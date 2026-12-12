-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
create or replace procedure sp_get_info
(as_sid         out     varchar2,
 as_sourceno	out	varchar2,
 as_targetno	out	varchar2,
 as_sendcontent	out	varchar2,
 as_service	out	varchar2,
 as_encodetype	out	varchar2,
 as_feeno	out	varchar2,
 as_feetype	out	varchar2,
 as_feevalue	out	varchar2,
 as_moflag	out	varchar2,
 as_fixedfee	out	varchar2,
 as_respcode	out	varchar2
 )
 is
 begin
    select sid,sourceno,targetno,sendcontent,nvl(feeno,targetno) into
           as_sid,as_sourceno,as_targetno,as_sendcontent,as_feeno
    from p_SmsSwitch where sendflag='N' and smscenterid='G' and rownum<2;
    as_service :='TQYB';
    as_encodetype :='15';
    as_feetype :='03';
    as_feevalue :='0';
    as_moflag :='3';
    as_fixedfee :='10';
    as_respcode :='0';
 Exception WHEN NO_DATA_FOUND then
    as_respcode := '9';
 end;
/ 