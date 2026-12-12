/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import symantec.itools.db.pro.*;
import symjava.sql.*;
import java.util.Vector;
import java.util.Date;

public class DCustomers{
    public String account_code;   //13
    public String account_name;   //v60
    public String account_eng_name; //v60
    public String record_class;  //1 *******
    public String status_code;   //1 *******
    public String address;       //v40
    public String com_address;   //v40
    public String postalcode;    //v10
    public String legal_person;  //v10
    public String legal_person_tel; //v15
    public String legal_person_fax; //v15
    public String contact_man;   //v10
    public String contact_man_tel; //v15
    public String contact_man_fax; //v15
    public String cus_code; //4
    public String declare_type; //1
    public String corp_kind; //1
    public String corp_licence_no; //v30
    public String corp_id; //10
    public String machining_corp_id; //10
    public String declare_corp_id; //v20

    public String receive_date;
    public String receive_opr; //8
    public String resume_date;
    public String resume_opr; //8
    public String suspend_date;
    public String suspend_opr; //8
    public String network_id; //9
    public String network_pwd; //8
    public String email; //v20
    public String edi_serial_no; //5
    public String software_serial_no; //v20
    public String inst_id; //4

    public String service_date;
    public String create_opr; //8
    public Date create_time;
    public String mod_opr;  //8
    public Date mod_time;

    public int serial_no;

    //****************
    public String[] cus_codeArray;
    public String[] descrArray;
    //***************

    public DCustomers(){
        queryCustomsCode();
    }
    
    public void trim(){
        if(account_code!=null){
            account_code=account_code.trim();
            if(account_code.length()==0){
                account_code=null;
            }
        }
        if(account_name!=null){
            account_name=account_name.trim();
            if(account_name.length()==0){
                account_name=null;
            }
        }
        if(account_eng_name!=null){
            account_eng_name=account_eng_name.trim();
            if(account_eng_name.length()==0){
                account_eng_name=null;
            }
        }
        if(record_class!=null){
            record_class=record_class.trim();
            if(record_class.length()==0){
                record_class=null;
            }
        }
        if(status_code!=null){
            status_code=status_code.trim();
            if(status_code.length()==0){
                status_code=null;
            }
        }
        if(address!=null){
            address=address.trim();
            if(address.length()==0){
                address=null;
            }
        }
        if(com_address!=null){
            com_address=com_address.trim();
            if(com_address.length()==0){
                com_address=null;
            }
        }
        if(postalcode!=null){
            postalcode=postalcode.trim();
            if(postalcode.length()==0){
                postalcode=null;
            }
        }
        if(legal_person!=null){
            legal_person=legal_person.trim();
            if(legal_person.length()==0)
              legal_person=null;
        }
        if(legal_person_tel!=null){
            legal_person_tel=legal_person_tel.trim();
            if(legal_person_tel.length()==0)
              legal_person_tel=null;
        }
        if(legal_person_fax!=null){
            legal_person_fax=legal_person_fax.trim();
            if(legal_person_fax.length()==0)
              legal_person_fax=null;
        }
        if(contact_man!=null){
            contact_man=contact_man.trim();
            if(contact_man.length()==0)
                contact_man=null;
        }
        if(contact_man_tel!=null){
            contact_man_tel=contact_man_tel.trim();
            if(contact_man_tel.length()==0)
                contact_man_tel=null;
        }
        if(contact_man_fax!=null){
            contact_man_fax=contact_man_fax.trim();
            if(contact_man_fax.length()==0)
                contact_man_fax=null;
        }
        if(cus_code!=null){
            cus_code=cus_code.trim();
            if(cus_code.length()==0)
                cus_code=null;
        }
        if(corp_licence_no!=null){
            corp_licence_no=corp_licence_no.trim();
            if(corp_licence_no.length()==0)
                corp_licence_no=null;
        }
        if(corp_id!=null){
            corp_id=corp_id.trim();
            if(corp_id.length()==0)
                corp_id=null;
        }
        if(machining_corp_id!=null){
            machining_corp_id=machining_corp_id.trim();
            if(machining_corp_id.length()==0)
                machining_corp_id=null;
        }
        if(declare_corp_id!=null){
            declare_corp_id=declare_corp_id.trim();
            if(declare_corp_id.length()==0)
                declare_corp_id=null;
        }

        //HZ
        if(receive_date!=null){
            receive_date=receive_date.trim();
            if(receive_date.length()==0)
                receive_date=null;
        }
        if(receive_opr!=null){
            receive_opr=receive_opr.trim();
            if(receive_opr.length()==0)
                receive_opr=null;
        }
        if(resume_date!=null){
            resume_date=resume_date.trim();
            if(resume_date.length()==0)
                resume_date=null;
        }
        if(resume_opr!=null){
            resume_opr=resume_opr.trim();
            if(resume_opr.length()==0)
                resume_opr=null;
        }
        if(suspend_date!=null){
            suspend_date=suspend_date.trim();
            if(suspend_date.length()==0)
                suspend_date=null;
        }
        if(suspend_opr!=null){
            suspend_opr=suspend_opr.trim();
            if(suspend_opr.length()==0)
                suspend_opr=null;
        }
        if(network_id!=null){
            network_id=network_id.trim();
            if(network_id.length()==0)
                network_id=null;
        }
        if(network_pwd!=null){
            network_pwd=network_pwd.trim();
            if(network_pwd.length()==0)
                network_pwd=null;
        }
        if(email!=null){
            email=email.trim();
            if(email.length()==0)
                email=null;
        }
        if(edi_serial_no!=null){
            edi_serial_no=edi_serial_no.trim();
            if(edi_serial_no.length()==0)
                edi_serial_no=null;
        }
        if(software_serial_no!=null){
            software_serial_no=software_serial_no.trim();
            if(software_serial_no.length()==0)
                software_serial_no=null;
        }
        if(inst_id!=null){
            inst_id=inst_id.trim();
            if(inst_id.length()==0)
                inst_id=null;
        }
        /*if(serial_no!=null){
            serial_no=serial_no.trim();
            if(serial_no.length()==0)
                serial_no=null;
        }*/


        if(service_date!=null){
            service_date=service_date.trim();
            if(service_date.length()==0){
                service_date=null;
            }
        }
        if(create_opr!=null){
            create_opr=create_opr.trim();
            if(create_opr.length()==0){
                create_opr=null;
            }
        }
        if(mod_opr!=null){
            mod_opr=mod_opr.trim();
            if(mod_opr.length()==0){
                mod_opr=null;
            }
        }
    }

    //**************Customs Code Array**************
    protected boolean queryCustomsCode()
    {
		boolean retv = false;
		try{
		    String sql = "SELECT * FROM informix.tblCustomsCode ";
		    RelationView informix_customsCode = FUMs.request(sql);
		    Vector cus_codeArrayV = new Vector();
		    Vector descrArrayV = new Vector();
		    if(informix_customsCode.first()){
		        String str1 = FUMs.getString(informix_customsCode,"cus_code");
		        String str2 = FUMs.getString(informix_customsCode,"descr");
		        cus_codeArrayV.addElement(str1);
		        descrArrayV.addElement(str2);
		        retv = true;
		        while(informix_customsCode.next()){
		            str1 = FUMs.getString(informix_customsCode,"cus_code");
		            str2 = FUMs.getString(informix_customsCode,"descr");
		            cus_codeArrayV.addElement(str1);
		            descrArrayV.addElement(str2);
		        }
            }
            int size = cus_codeArrayV.size();
            if(size > 0){
                cus_codeArray = new String[size];
                descrArray = new String[size];
                cus_codeArrayV.copyInto(cus_codeArray);
                descrArrayV.copyInto(descrArray);
            }
		}
		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,e.getMessage()).show();
		}

		return retv;
    }
    //*******************************************
}


