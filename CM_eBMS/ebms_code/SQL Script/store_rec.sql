-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
//select * from store_in_detail where stor_rec_no in (
//	select stor_rec_no from store_in_rec where stor_id != 'Z008'
//	and to_char(stor_in_time,'yyyy-mm-dd') > '2001-06-04');

//select sum(return_goods_count) from store_return_det
//where return_sn in 
//	(select return_sn from store_return 
//		where stor_id = 'Z008');

//入库单
select * from (
select '入库' attrib,e.model_name model_name,a.store_in_det_count,a.stor_rec_no,b.stor_rec_time m_time,d.pers_name,b.if_delete statue 
	from store_in_detail a,store_in_rec b,store c,employee d,model e
	where a.stor_rec_no = b.stor_rec_no 
	and b.stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.model_code = e.model_code and e.model_code like '%CAR200030064%'  
	and b.if_delete = 0 
	and b.stor_id = 'Z008'
	and trunc(b.stor_rec_time,'dd') >=
				to_date('2001-06-30','yyyy-mm-dd') 
	and trunc(b.stor_rec_time,'dd') <=
				to_date('2001-07-01','yyyy-mm-dd')
	
//

//调拨单--IN
union
select '调入' attrib,e.model_name model_name,a.dist_det_sum,a.dist_no,b.dist_date m_time,d.pers_name,b.if_delete statue 
	from distribute_detail a,distribute b,store c,employee d, model e
	where a.dist_no = b.dist_no 
	and b.sto_stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.model_code = e.model_code and e.model_code like '%CAR200030064000%' 
	and b.if_delete = 0
	and b.stor_id = 'Z008'
	and trunc(b.dist_date,'dd') >=
				to_date('2001-06-30','yyyy-mm-dd') 
	and trunc(b.dist_date,'dd') <=
				to_date('2001-07-01','yyyy-mm-dd')
//调拨单--OUT
union
select '调出' attrib,e.model_name model_name,a.dist_det_sum,a.dist_no,b.dist_date m_time,d.pers_name,b.if_delete statue 
	from distribute_detail a,distribute b,store c,employee d, model e
	where a.dist_no = b.dist_no 
	and b.stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.model_code = e.model_code and e.model_code like '%CAR200030064000%' 
	and b.if_delete = 0
	and b.stor_id = 'Z008'
	and trunc(b.dist_date,'dd') >=
				to_date('2001-06-09','yyyy-mm-dd') 
	and trunc(b.dist_date,'dd') <=
				to_date('2001-07-01','yyyy-mm-dd')

union
select '销售交易' attrib,e.model_name model_name,a.retail_goods_det_sum,a.retail_tran_sn,b.retail_tran_time m_time,d.pers_name,b.if_delete statue 
	from retail_goods_detail a,retail_tran b,store c,employee d,model e
	where a.retail_tran_sn = b.retail_tran_sn 
	and b.stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.model_code = e.model_code and e.model_code like '%CAR200030064000%' 
	and b.if_delete in ( 0,3,4)
	and b.stor_id = 'Z009'
	and trunc(b.retail_tran_time,'dd') >=
				to_date('2001-06-09','yyyy-mm-dd') 
	and trunc(b.retail_tran_time,'dd') <=
				to_date('2001-07-01','yyyy-mm-dd')
//退厂
union
select '退厂' attrib,e.model_name model_name,a.return_goods_count,a.return_sn,b.return_date m_time,d.pers_name,b.if_delete statue 
	from store_return_det a,store_return b,store c,employee d,model e
	where a.return_sn = b.return_sn 
	and b.stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.model_code = e.model_code and e.model_code like '%CAR200030064000%' 
	and b.if_delete = 0
	and trunc(b.return_date,'dd') >=
				to_date('2001-06-09','yyyy-mm-dd') 
	and trunc(b.return_date,'dd') <=
				to_date('2001-07-01','yyyy-mm-dd')
//损益
union
select '损益' attrib,e.model_name model_name,a.lost_goods_sum,a.sn,b.lost_date m_time,d.pers_name,b.if_delete statue 
	from lost_det a,lost_rec b,store c,employee d,model e
	where a.sn = b.sn 
	and b.stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.model_code = e.model_code and e.model_code like '%CAR200030064000%'  
	and b.if_delete = 0	
	and trunc(b.lost_date,'dd') >=
				to_date('2001-06-09','yyyy-mm-dd') 
	and trunc(b.lost_date,'dd') <=
				to_date('2001-07-01','yyyy-mm-dd')
) order by model_name,m_time
;



