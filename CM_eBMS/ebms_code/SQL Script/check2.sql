-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
select 
//期初
//nvl((
//select sum(store_sum_h) from store_sum_history where stor_id = b.stor_id and model_code = b.model_code
//and store_sum_date<to_date('2001-06-08','yyyy-mm-dd')
//),0) -

nvl((
select store_sum_h from store_sum_history where stor_id = b.stor_id and model_code = b.model_code 
and trunc(store_sum_date,'dd') = to_date('2001-06-04','yyyy-mm-dd')
),0) sum_first,

//销售
nvl((
select sum(retail_goods_det_sum) from retail_goods_detail where  model_code = b.model_code
and retail_tran_sn in (select retail_tran_sn from retail_tran where stor_id = b.stor_id)
),0) sum_sale,
//调拨入
nvl((
select sum(dist_det_sum) from distribute_detail where dist_no in
 (select dist_no from distribute where sto_stor_id = b.stor_id and dist_road_flag = 0)
	and model_code = b.model_code
),0) sum_dis_in,
//
//调拨出
nvl((
select sum(dist_det_sum) from distribute_detail where dist_no in
 (select dist_no from distribute where stor_id = b.stor_id and dist_road_flag = 0)	
	and model_code = b.model_code
),0) sum_dis_out,

//当前库存
nvl((
select nvl(store_sum,0) + nvl(onroad_sum,0) from store_sum where stor_id = b.stor_id and model_code = b.model_code
),0) sum_now,

//入库
nvl((
select sum(store_in_det_count) from store_in_detail where stor_rec_no in (
	select stor_rec_no from store_in_rec where stor_id = b.stor_id
	and to_char(stor_in_time,'yyyy-mm-dd') > '2001-06-04'
	and if_delete = 0) and model_code = b.model_code
),0) sum_store_in,
//退厂
nvl((
select sum(return_goods_count) from store_return_det
where return_sn in 
	(select return_sn from store_return 
		where stor_id = b.stor_id and if_delete = 0) and model_code = b.model_code
),0) sum_back,

b.stor_id,d.stor_name,b.model_code,c.model_type,c.model_name
from store_sum b,model c,store d where b.stor_id like 'Z009'
and c.model_code = b.model_code and c.model_type != '04'
and d.stor_id = b.stor_id;