/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
public class DCustomer_Profile{
    public String account_code;
    public String business_code;
    public String business_desc;
    public String num_employee;
    public String revenue;
    public String ytd_margin;
    public String ytd_revenue;
    public void trim(){
        if(account_code!=null){
            account_code=account_code.trim();
            if(account_code.length()==0){
                account_code=null;
            }
        }
        if(business_code!=null){
            business_code=business_code.trim();
            if(business_code.length()==0){
                business_code=null;
            }
        }
        if(business_desc!=null){
            business_desc=business_desc.trim();
            if(business_desc.length()==0){
                business_desc=null;
            }
        }
        if(num_employee!=null){
            num_employee=num_employee.trim();
            if(num_employee.length()==0){
                num_employee=null;
            }
        }
        if(revenue!=null){
            revenue=revenue.trim();
            if(revenue.length()==0){
                revenue=null;
            }
        }
        if(ytd_margin!=null){
            ytd_margin=ytd_margin.trim();
            if(ytd_margin.length()==0){
                ytd_margin=null;
            }
        }
        if(ytd_revenue!=null){
            ytd_revenue=ytd_revenue.trim();
            if(ytd_revenue.length()==0){
                ytd_revenue=null;
            }
        }
    }
}
