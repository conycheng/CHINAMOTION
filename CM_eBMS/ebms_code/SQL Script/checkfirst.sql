-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
//select * from store_in_detail where stor_rec_no in (
//	select stor_rec_no from store_in_rec where stor_id != 'C001'
//	and to_char(stor_in_time,'yyyy-mm-dd') > '2001-06-04');

//select sum(return_goods_count) from store_return_det
//where return_sn in 
//	(select return_sn from store_return 
//		where stor_id = 'C001');

//入库单
select * from (
select '入库' attrib,a.stor_rec_no,c.stor_name,b.stor_rec_time m_time,d.pers_name 
	from goods_first a,store_in_rec b,store c,employee d 
	where a.stor_rec_no = b.stor_rec_no 
	and b.stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.goods_sn like '%898601016020008112%' 
	and b.if_delete = 0
	
//

//调拨单--IN
union
select '调入' attrib,a.dist_no,c.stor_name,b.dist_date m_time,d.pers_name 
	from distribute_goods_det a,distribute b,store c,employee d 
	where a.dist_no = b.dist_no 
	and b.sto_stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.goods_sn like '%898601016020008112%'
	and b.if_delete = 0
//调拨单--OUT
union
select '调出' attrib,a.dist_no,c.stor_name,b.dist_date m_time,d.pers_name 
	from distribute_goods_det a,distribute b,store c,employee d 
	where a.dist_no = b.dist_no 
	and b.stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.goods_sn like '%898601016020008112%'
	and b.if_delete = 0
union
select '销售交易' attrib,a.retail_tran_sn,c.stor_name,b.retail_tran_time m_time,d.pers_name 
	from retail_goods_detail a,retail_tran b,store c,employee d 
	where a.retail_tran_sn = b.retail_tran_sn 
	and b.stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.goods_sn like '%898601016020008112%'


//退厂
union
select '退厂' attrib,a.return_sn,c.stor_name,b.return_date m_time,d.pers_name 
	from store_return_det a,store_return b,store c,employee d 
	where a.return_sn = b.return_sn 
	and b.stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.goods_sn like '%898601016020008112%'
	and b.if_delete = 0
//损益
union
select '损益' attrib,a.sn,c.stor_name,b.lost_date m_time,d.pers_name 
	from lost_det a,lost_rec b,store c,employee d 
	where a.sn = b.sn 
	and b.stor_id = c.stor_id
	and d.pers_username = b.pers_username
	and a.goods_sn like '%898601016020008112%' 
	and b.if_delete = 0	
) order by m_time
;



