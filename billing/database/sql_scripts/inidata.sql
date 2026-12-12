-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/**
 *网关初始化数据
 */

insert into mms_hosts(host_id,ipaddr,date_changed)
values ('000','127.0.0.1',sysdate)
/

commit
/
insert into mms_category(category_id,filepath)
values('cm-mms-mt-000','c:\mms\mt')
/
commit
/

insert into mms_mt_ind(mms_id,filepath,filename,category_id)
values('000','20031126\001','cmind','cm-mms-mt-000')
/
commit
/

