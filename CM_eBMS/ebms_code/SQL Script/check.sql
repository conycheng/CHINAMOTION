-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
//select * from retail_tran where if_delete <>0
//and stor_id = 'Z008';
//select * from retail_goods_detail where retail_tran_sn = '1377';
//
//MBTPK0001HBZ000

//当前库存
//select * from store_sum where stor_id = 'Z008' and model_code = 'MBTPK0001HBZ000';
//销售
//select * from retail_goods_detail where  model_code = 'MBTPK0001HBZ000'
//and retail_tran_sn in (select retail_tran_sn from retail_tran where stor_id = 'Z008');
//调拨入
//select * from distribute_detail where dist_no in
// (select dist_no from distribute where sto_stor_id = 'Z008' and dist_road_flag = 0)
//	and model_code = 'MBTPK0001HBZ000';
//
//调拨出
//select * from distribute_detail where dist_no in
// (select dist_no from distribute where stor_id = 'Z008' and dist_road_flag = 0)
//	and model_code = 'MBTPK0001HBZ000';
//

//期初
//select * from store_sum_history where stor_id = 'Z008' and model_code = 'MBTPK0001HBZ000';


//select * from store_in_rec where stor_id like 'Z%';


//当前库存
//select nvl(store_sum,0) + nvl(onroad_sum,0) from store_sum where stor_id = 'Z008' and model_code = 'MBTPK0001HBZ000';
//销售
//select sum(retail_goods_det_sum) from retail_goods_detail where  model_code = 'MBTPK0001HBZ000'
//and retail_tran_sn in (select retail_tran_sn from retail_tran where stor_id = 'Z008');
//调拨入
//select sum(dist_det_sum) from distribute_detail where dist_no in
// (select dist_no from distribute where sto_stor_id = 'Z008' and dist_road_flag = 0)
//	and model_code = 'MBTPK0001HBZ000';
//
//调拨出
//select sum(dist_det_sum) from distribute_detail where dist_no in
// (select dist_no from distribute where stor_id = 'Z008' and dist_road_flag = 0)	
//	and model_code = 'MBTPK0001HBZ000';


//期初
//select store_sum_h from store_sum_history where stor_id = 'Z026' and model_code = 'MBLP00012AG2000'
//and trunc(store_sum_date,'dd') = to_date('2001-06-04','yyyy-mm-dd');

//
select 
//期初
nvl((
select store_sum_h from store_sum_history where stor_id = 'Z026' and model_code = 'MBLP00012AG2000'
and trunc(store_sum_date,'dd') = to_date('2001-06-04','yyyy-mm-dd')
),0) qichu,

//销售
nvl((
select sum(retail_goods_det_sum) from retail_goods_detail where  model_code = 'MBLP00012AG2000'
and retail_tran_sn in (select retail_tran_sn from retail_tran where stor_id = 'Z026')
),0) soldout,
//调拨入
nvl((
select sum(dist_det_sum) from distribute_detail where dist_no in
 (select dist_no from distribute where sto_stor_id = 'Z026' and dist_road_flag = 0)
	and model_code = 'MBLP00012AG2000'
),0) diaoru,
//
//调拨出
nvl((
select sum(dist_det_sum) from distribute_detail where dist_no in
 (select dist_no from distribute where stor_id = 'Z026' and dist_road_flag = 0)	
	and model_code = 'MBLP00012AG2000'
),0) diaochu,

//当前库存
nvl((
select nvl(store_sum,0) + nvl(onroad_sum,0) from store_sum where stor_id = 'Z026' and model_code = 'MBLP00012AG2000'
),0) nowsum

from dual;