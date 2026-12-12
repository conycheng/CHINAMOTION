-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace PROCEDURE sp_report_4002
(     
      B_DATE          IN  varchar2, 
      E_DATE          IN  varchar2, 
      cc      IN  varchar2 
) IS 
  bdate date; 
  edate date; 
  ls_sales_count number ;
  ls_model_code  varchar2(100);
  ls_stor_id varchar2(30);
  cursor c_third is 
  		SELECT sum(b.retail_goods_det_sum) ,c.model_code,a.stor_id
 		FROM retail_tran a,retail_goods_detail b, model c 
 		WHERE a.retail_tran_sn = b.retail_tran_sn
	 	and b.model_code = c.model_code 
	 	and trunc(a.retail_tran_time,'dd') >= bdate 
		and trunc(a.retail_tran_time,'dd') <= edate
	 	and c.model_code like ''||cc||'%'
	 	group by c.model_code,a.stor_id
	;
  
BEGIN 
 bdate := to_date(b_date,'yyyy-mm-dd'); 
 edate := to_date(e_date,'yyyy-mm-dd'); 
 DELETE FROM REPORT_4002 ;
 open c_third;
 loop 		
 	
	FETCH c_third INTO ls_sales_count,ls_model_code,ls_stor_id; 
	EXIT WHEN c_third%NOTFOUND; 
 if ls_sales_count>0 then	 	
 	INSERT INTO REPORT_4002 
 	(stor_id,model_code,model_name,sales_num,store_sum,onroad_sum) 
 	
 	(
	 	select d.stor_id,c.model_code,c.model_name,ls_sales_count,d.store_sum,d.onroad_sum
	 	from model c ,store_sum d
	 	where c.model_code = d.model_code 
		and c.model_code = ls_model_code
		and d.stor_id = ls_stor_id
		--group by a.stor_id,c.model_name,d.store_sum,d.onroad_sum,c.model_code 
	)
	;
	
  
  end if ;
end loop  ;
	
INSERT INTO REPORT_4002 
 	(stor_id,model_code,model_name,sales_num,store_sum,onroad_sum) 
 	
 	(
	 	select d.stor_id,c.model_code,c.model_name,0,d.store_sum,d.onroad_sum
	 	from model c ,store_sum d
	 	where c.model_code = d.model_code 
	 	and d.store_sum >0 	
		and (
			c.model_code||d.stor_id not in (select distinct model_code||stor_id from report_4002)
			
		)
		and c.model_code like ''||cc||'%'

	)
	;
  COMMIT; 
  dbms_output.put_line(cc); 
  EXCEPTION 
   WHEN OTHERS THEN 
        dbms_output.put_line('jhkj'); 
        rollback; 
 return; 
 
END; 
