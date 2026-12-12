-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
//select a.model_code,c.model_name,a.store_sum,
//	a.onroad_sum,b.basic_unitprice,
//		(a.store_sum*b.basic_unitprice ) sum_money1,(a.onroad_sum*b.basic_unitprice) sum_money2
//from store_sum a,basic_price b,model c 
//where a.stor_id = 'Z024' and a.model_code = b.model_code
//and a.model_code = c.model_code;
////
//
//select sum(a.store_sum*b.basic_unitprice ) + sum(a.onroad_sum*b.basic_unitprice)
//from store_sum a,basic_price b 
//where a.stor_id like 'Z%' and a.model_code = b.model_code
//	and a.model_code <>'OTHWPC002000000'
//	and a.model_code <>'OTHWPC001000000';
//
//
////select * from store where stor_name like '%жа%';
////
//
//
//select c.stor_id,c.stor_name,
//(select sum(a.store_sum*b.basic_unitprice ) + sum(a.onroad_sum*b.basic_unitprice)
//	from store_sum a,basic_price b 
//	where  a.model_code = b.model_code
//	and a.stor_id = c.stor_id
//	and a.model_code <>'OTHWPC002000000'
//	and a.model_code <>'OTHWPC001000000')  money_sum
//from store c
// where c.stor_id like 'Z%';
//

//select sum(a.store_sum*b.basic_unitprice ) + sum(a.onroad_sum*b.basic_unitprice)
//	from store_sum a,basic_price b 
//	where  a.model_code = b.model_code
//	and a.stor_id = c.stor_id
//	and a.model_code <>'OTHWPC002000000'
//	and a.model_code <>'OTHWPC001000000'
//   and a.stor_id like 'Z%';
//
select * from sys_msg where msg_detail like 'ДЫ%';