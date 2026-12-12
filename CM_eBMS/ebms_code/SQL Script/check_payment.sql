-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
select
nvl((
        select sum(b.retail_pay_amount) from retail_tran_pay b
                where b.retail_tran_sn = a.retail_tran_sn
),0) payment,
nvl((
        select sum(c.retail_goods_det_money * abs(c.retail_goods_det_sum)) from retail_goods_detail c
                where c.retail_tran_sn = a.retail_tran_sn
),0) detail_money,
a.retail_tran_amount,
a.retail_tran_sn,
a.if_delete
from  retail_tran a
where if_delete <>0
  ;

