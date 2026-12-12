/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
interface Basic{
    public  abstract boolean contactorListaddItem(String str1,String str2);
    public  abstract boolean networkuserListaddItem(String str);
    public  abstract boolean departmentListaddItem(String str);
    public  abstract boolean contactorListdeleteItem(String id);
    public  abstract boolean networkuserListdeleteItem(String id);
    public  abstract boolean departmentListdeleteItem(String account_code);
    public  abstract boolean contactorListdeleteItem();
    public  abstract boolean networkuserListdeleteItem();
    public  abstract boolean departmentListdeleteItem();
    public  abstract boolean billingaddItem(String str);
    public  abstract boolean billingdelete();
    public  abstract boolean getData(DCustomers d);
    public  abstract void setSvcDate();
    public  abstract void enableNetworkuser();
    public  abstract void disableNetworkuser();
    public  abstract void doRefresh();
}