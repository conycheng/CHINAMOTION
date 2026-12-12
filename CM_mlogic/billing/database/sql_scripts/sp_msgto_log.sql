-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.

/*         ******************************
 *   该过程将p_smsswitch中due_flag<>'N'
 *   的数据移到p_smsswitch_log中
 *   create by kevin  2002.12.4
 **********************************8 */
 
CREATE OR REPLACE procedure sp_msgto_log

IS
  v_CallmsgData p_SmsSwitch%ROWTYPE;
  CURSOR c_Statistics IS
    SELECT *
      FROM p_SmsSwitch
      WHERE sendflag<>'N';
  l_count  number;
BEGIN
  OPEN c_Statistics;
  FETCH c_Statistics INTO v_CallmsgData;
  WHILE c_Statistics%FOUND LOOP
    If LENGTH(LTRIM(v_CallmsgData.sid))>0 Then
              INSERT INTO p_SmsSwitch_log (sid, sourceno,targetno,sendcontent,smscenterid,servicetype,
              encodetype,feeno,feetype,feevalue,moflag,sendflag,intime,fee_user_type,data_type,mobile_vendor,
              mobile_model)
      VALUES (v_CallmsgData.sid,
              v_CallmsgData.sourceno,
              v_CallmsgData.targetno,
              v_CallmsgData.sendcontent,
              v_CallmsgData.smscenterid,
              v_CallmsgData.servicetype,
              v_CallmsgData.encodetype,
              v_CallmsgData.feeno,
              v_CallmsgData.feetype,
              v_CallmsgData.feevalue,
              v_CallmsgData.moflag,
              v_CallmsgData.sendflag,
              
              v_CallmsgData.intime,
              v_CallmsgData.fee_user_type,
              v_CallmsgData.data_type,
              v_CallmsgData.mobile_vendor,
              v_CallmsgData.mobile_model);
       
        DELETE FROM p_SmsSwitch WHERE sid = v_CallmsgData.sid;
        commit;
  
    END IF;
    FETCH c_Statistics INTO v_CallmsgData;
  END LOOP;
  CLOSE c_Statistics;
  
EXCEPTION
  WHEN OTHERS THEN
  rollback;
    raise_application_error(-20007, SQLERRM||'error happen!');
END SP_MSGTO_LOG;
/



