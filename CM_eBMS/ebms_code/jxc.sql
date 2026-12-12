-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
select   
hh.model_code,hh.model_name,
hh.model_type,  
gg.all_history_sum  A, B,C,D, 
aa.ONROAD_SUM_H E, F,G,H 

from 
(
select model_code from store_sum  where stor_id = 'C001' 
union  
select  model_code  from retail_tran p1,retail_goods_detail p2  
where  p1.if_delete = 0  
and  trunc(p1.RETAIL_TRAN_TIME,'dd') >= to_date('2001-09-01','yyyy-mm-dd') 
and  trunc(p1.RETAIL_TRAN_TIME,'dd') <= to_date('2001-09-10','yyyy-mm-dd') 
and  p1.retail_tran_sn = p2.retail_tran_sn and  p1.stor_id  = 'C001'
) pp,  

(  
select model_code,sum(dist_det_sum) ONROAD_SUM_H  
from distribute ca1,distribute_detail ca2   
where  ca1.if_delete = 0   
and  trunc(ca1.DIST_CONFIRM_DATE,'dd') >= to_date('2001-09-01','yyyy-mm-dd')  	
and  trunc(ca1.DIST_CONFIRM_DATE,'dd') <= to_date('2001-09-10','yyyy-mm-dd')  
and  ca1.dist_no = ca2.dist_no  and ca1.dist_road_flag=6   
and ca1.stor_id = 'C001'  group by model_code 
) aa,  
(
select model_code,sum(store_in_det_count) B  
from store_in_rec b1,store_in_detail b2  
where  b1.if_delete = 0  
and  trunc(b1.STOR_REC_TIME,'dd') >= to_date('2001-09-01','yyyy-mm-dd') 
and  trunc(b1.STOR_REC_TIME,'dd') <= to_date('2001-09-10','yyyy-mm-dd') 
and  b1.stor_rec_no = b2.stor_rec_no   
and b1.stor_id = 'C001' group by b2.model_code
) bb,  
(
select model_code,sum(dist_det_sum) C  
from distribute c1,distribute_detail c2  
where  c1.if_delete = 0  
and  trunc(c1.DIST_CONFIRM_DATE,'dd') >= to_date('2001-09-01','yyyy-mm-dd') 
and  trunc(c1.DIST_CONFIRM_DATE,'dd') <= to_date('2001-09-10','yyyy-mm-dd') 
and  c1.dist_no = c2.dist_no  and c1.dist_road_flag=0  
and c1.sto_stor_id = 'C001' group by model_code
) cc,  
(
select model_code,sum(dist_det_sum) D  
from distribute d1,distribute_detail d2  
where  d1.if_delete = 0  and  d1.dist_road_flag = 0 
and  trunc(d1.DIST_CONFIRM_DATE,'dd') >= to_date('2001-09-01','yyyy-mm-dd') 
and  trunc(d1.DIST_CONFIRM_DATE,'dd') <= to_date('2001-09-10','yyyy-mm-dd') 
and  d1.dist_no = d2.dist_no  and d1.dist_road_flag=0  and d1.stor_id = 'C001' 
group by model_code
) dd,  
(
select model_code,sum(retail_goods_det_sum) F, 
sum(abs(retail_goods_det_sum)*retail_goods_det_money) G  
from   retail_tran e1,retail_goods_detail e2  
where  trunc(e1.RETAIL_TRAN_TIME,'dd') >= to_date('2001-09-01','yyyy-mm-dd') 
and  trunc(e1.RETAIL_TRAN_TIME,'dd') <= to_date('2001-09-10','yyyy-mm-dd') 
and  e1.retail_tran_sn = e2.retail_tran_sn and e1.stor_id  = 'C001' 
group by model_code
) ee,  
(
select 
model_code,sum(return_goods_count) H  
from store_return f1,store_return_det f2  
where  f1.if_delete = 0  
and  trunc(f1.RETURN_DATE,'dd') >= to_date('2001-09-01','yyyy-mm-dd') 
and   trunc(f1.RETURN_DATE,'dd') <= to_date('2001-09-10','yyyy-mm-dd') 
and   f1.return_sn = f2.return_sn  and f1.stor_id = 'C001' 
group by model_code
) ff,  
(
select model_code,(NVL(store_sum_h,0)+NVL(ONROAD_SUM_H,0)) all_history_sum  
from store_sum_history  
where  trunc(STORE_SUM_DATE,'dd') = to_date('2001-08-31','yyyy-mm-dd') 
and stor_id = 'C001'
) gg,  
model hh  
where pp.model_code = aa.model_code(+) 
and  pp.model_code = bb.model_code(+) 
and  pp.model_code = cc.model_code(+) 
and  pp.model_code = dd.model_code(+) 
and  pp.model_code = ee.model_code(+) 
and  pp.model_code = ff.model_code(+) 
and  pp.model_code = gg.model_code(+) 
and  pp.model_code = hh.model_code(+) 
  
order by hh.model_type,hh.model_code 