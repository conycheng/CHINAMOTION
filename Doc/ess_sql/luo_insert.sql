-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
insert into equipment ( equipseq,id,equipname,equipspec,equipfreq,unit,price,outno,seriesno,stationid,billno,status,flag,sign,companyid,memo,freqseg,stockform,remark)
select equip_seq.nextval,
		 id,
		 equipname,
		 equipspec,
		 equipfreq,
		 unit,
 		 price,
		 outno,
		 seriesno,
		 stationid,
		 billno,
		 status,
		 flag,
		 sign,
		 companyid,
		 memo,
		 freqseg,
		 stockform,
 		 remark
from backup_equipment_data,dual
where equipspec='001005' and companyid='005';