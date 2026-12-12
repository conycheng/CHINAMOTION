-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
//============================
//              
//这是一个库存检查的程序计算公式为：
//期初+调入-调出-销售+入库-退厂-当前库存
//如果sum_all为零说明数据无误，如果不为零说明数据有问题
//对Store_id及Model_code 的查询条件可在程序最后进行设定
//
//=======================================================


select 
//期初

nvl((
select store_sum_h from store_sum_history where stor_id = b.stor_id and model_code = b.model_code 
and trunc(store_sum_date,'dd') = to_date('2001-06-04','yyyy-mm-dd')
),0) -

//销售
nvl((
select sum(retail_goods_det_sum) from retail_goods_detail where  model_code = b.model_code
and retail_tran_sn in (select retail_tran_sn from retail_tran where stor_id = b.stor_id
and retail_tran_time > to_date('2001-06-04','yyyy-mm-dd')
)
),0) +
//调拨入
nvl((
select sum(dist_det_sum) from distribute_detail where dist_no in
 (select dist_no from distribute where sto_stor_id = b.stor_id and dist_road_flag = 0)
	and model_code = b.model_code
),0) -
//
//调拨出
nvl((
select sum(dist_det_sum) from distribute_detail where dist_no in
 (select dist_no from distribute where stor_id = b.stor_id and dist_road_flag = 0)	
	and model_code = b.model_code
),0) -

//当前库存
nvl((
select nvl(store_sum,0) + nvl(onroad_sum,0) from store_sum where stor_id = b.stor_id and model_code = b.model_code
),0) +

//入库
nvl((
select sum(store_in_det_count) from store_in_detail where stor_rec_no in (
	select stor_rec_no from store_in_rec where stor_id = b.stor_id
	and to_char(stor_in_time,'yyyy-mm-dd') > '2001-06-04'
	and if_delete = 0) and model_code = b.model_code
),0) -
//退厂
nvl((
select sum(return_goods_count) from store_return_det
where return_sn in 
	(select return_sn from store_return 
		where stor_id = b.stor_id and if_delete = 0) and model_code = b.model_code
),0) sum_all,

b.stor_id,d.stor_name,b.model_code,c.model_type,c.model_name
from store_sum b,model c,store d where b.stor_id like 'Z%'
and c.model_code = b.model_code and c.model_type != '04'
and d.stor_id = b.stor_id;