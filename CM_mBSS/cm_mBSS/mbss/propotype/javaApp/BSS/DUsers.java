/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.util.Date;
public class DUsers{
    public long   user_id;
    public String name;
    public String account_code;
    public String status_flag;
    public String title;
    public String sex;
    public String address;
    public String city;
    public String province;
    public String country;
    public String postal_code;
    public String email;
    public String phone1;
    public String phone2;
    public String fax;
    public String beeper;
    public String comm_mode;
    public String user_group;
    public String network_id;
    public String network_pwd;
    public String mod_opr;
    public Date mod_time;
    public String notes;
    public void trim(){
        if(name!=null){
            name=name.trim();
            if(name.length()==0){
                name=null;
            }
        }
        if(account_code!=null){
            account_code=account_code.trim();
            if(account_code.length()==0){
                account_code=null;
            }
        }
        if(status_flag!=null){
            status_flag=status_flag.trim();
            if(status_flag.length()==0){
                status_flag=null;
            }
        }
        if(title!=null){
            title=title.trim();
            if(title.length()==0){
                title=null;
            }
        }
        if(sex!=null){
            sex=sex.trim();
            if(sex.length()==0){
                sex=null;
            }
        }
        if(address!=null){
            address=address.trim();
            if(address.length()==0){
                address=null;
            }
        }
        if(city!=null){
            city=city.trim();
            if(city.length()==0){
                city=null;
            }
        }
        if(province!=null){
            province=province.trim();
            if(province.length()==0){
                province=null;
            }
        }
        if(country!=null){
            country=country.trim();
            if(country.length()==0){
                country=null;
            }
        }
        if(postal_code!=null){
            postal_code=postal_code.trim();
            if(postal_code.length()==0){
                postal_code=null;
            }
            
        }
        if(email!=null){
            email=email.trim();
            if(email.length()==0){
                email=null;
            }
        }
        if(phone1!=null){
            phone1=phone1.trim();
            if(phone1.length()==0){
                phone1=null;
            }
        }
        if(phone2!=null){
            phone2 =phone2.trim();
            if(phone2.length()==0){
                phone2=null;
            }
        }
        if(fax!=null){
            fax=fax.trim();
            if(fax.length()==0){
                fax=null;
            }
        }
        if(beeper!=null){
            beeper=beeper.trim();
            if(beeper.length()==0){
                beeper=null;
            }
        }
        if(comm_mode!=null){
            comm_mode=comm_mode.trim();
            if(comm_mode.length()==0){
                comm_mode=null;
            }
        }
        if(user_group!=null){
            user_group=user_group.trim();
            if(user_group.length()==0){
                user_group=null;
            }
        }
        if(network_id!=null){
            network_id=network_id.trim();
            if(network_id.length()==0){
                network_id=null;
            }
        }
        if (network_pwd!=null) {
            network_pwd=network_pwd.trim();
            if (network_pwd.length()==0) {
                network_pwd=null;
            }
        }
        if(mod_opr!=null){
            mod_opr=mod_opr.trim();
            if(mod_opr.length()==0){
                mod_opr=null;
            }
        }
        if(notes!=null){
            notes=notes.trim();
            if(notes.length()==0){
                notes=null;
            }
        }
    }
}