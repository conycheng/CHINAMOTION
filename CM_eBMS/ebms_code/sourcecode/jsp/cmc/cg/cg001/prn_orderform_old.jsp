<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
<%@ page contentType="text/html;charset=gb2312"%>  

<%@
page import="
        java.io.*,
        javax.servlet.*,
        java.util.*,
        javax.servlet.http.*,
        client.cm.ebms.cmc.share.*,
        java.awt.image.*,
        java.awt.print.*,
        java.awt.*,
        java.lang.String,
        com.sun.image.codec.jpeg.*
        "
%>

<%
//===================以下由各人提供一个Hashtable,此Hashtable是按行排列的(每个Vector为一行)!!!
//===================Vector_overall打印表单总表(包含制单人,单号,到货日期,到货仓库,供货商,其它说明,)
//===================并增加一个打印日期
//===================Hashtable里的内容为Vector,包括(品类名称,单位,单价,数量,价格保护,备注)
//以下为测试数据
  String[] ST_TmpArray1=(String[])session.getAttribute("cmc.ebms.lwf.master.result");
 
  Vector Vector_overall=new Vector();   //总表Vector
  //ST_TmpArray1[0]  //制单人
  //ST_TmpArray1[1]  //单号
  //ST_TmpArray1[2]  //到货仓库
  //ST_TmpArray1[3]  //供货商
  //ST_TmpArray1[4]  //到货日期
  //ST_TmpArray1[5]  //合同号
  //ST_TmpArray1[6]  //采购总量
  //ST_TmpArray1[7]  //总金额
  //ST_TmpArray1[8]  //其他说明
  Vector_overall.add(ST_TmpArray1[0]);  	//制单人
  Vector_overall.add(ST_TmpArray1[1]);		//单号
  Vector_overall.add(ST_TmpArray1[4]);  	//到货日期
  Vector_overall.add(ST_TmpArray1[2]);		//到货仓库
  Vector_overall.add(ST_TmpArray1[3]);		//供货商
  Vector_overall.add(ST_TmpArray1[8]);	  //其它说明
  
  System.out.println("制单人: " + ST_TmpArray1[0]);
  System.out.println("单号: " + ST_TmpArray1[1]);
  System.out.println("到货日期: " + ST_TmpArray1[4]);
  System.out.println("到货仓库: " + ST_TmpArray1[2]);
  System.out.println("供货商: " + ST_TmpArray1[3]);
  System.out.println("其它说明: " + ST_TmpArray1[8]);  

  Hashtable Hashtable_prn=new Hashtable();  //明细Hashtable
  Hashtable Hashtable_Tmp1=(Hashtable)session.getAttribute("cmc.ebms.lwf.detail.result");
  int i_count=0;
  Vector Vector_temp=new Vector();
  Vector Vector_Tmp1=new Vector();
  if (Hashtable_Tmp1!=null) {
  	 Hashtable_Tmp1=Translation.Hashtable_ColToRow(Hashtable_Tmp1);
  	 //Vector_temp=new Vector();
  	 //Vector_Tmp1=new Vector();
     for(i_count=0; i_count<Hashtable_Tmp1.size(); i_count++) {
     	  Vector_Tmp1=(Vector)Hashtable_Tmp1.get(new Integer(i_count));
     	  String ST_0 = new String("");
     	  String ST_11 = new String("");
        String ST_1 = new String("");
        String ST_2 = new String("");
        String ST_3 = new String("");
        String ST_4 = new String("");
        String ST_5 = new String("");
        String ST_6 = new String("");
     	  if (Vector_Tmp1!=null) {
				 	   ST_0=(String)Vector_Tmp1.elementAt(0);  //序列号
				 	   ST_11=(String)Vector_Tmp1.elementAt(1);  //品类
				 	   ST_1=(String)Vector_Tmp1.elementAt(2);  //品类名称
				 	   ST_2=(String)Vector_Tmp1.elementAt(3);  //数量
				 	   ST_3=(String)Vector_Tmp1.elementAt(4);  //单价 
				 	   ST_4=(String)Vector_Tmp1.elementAt(5);  //价格保护
				 	   ST_5=(String)Vector_Tmp1.elementAt(6);  //帐期
				 	   ST_6=(String)Vector_Tmp1.elementAt(7);  //有效期
				 	   
				 	   System.out.println("序列号: " + ST_0);
				 	   System.out.println("品类: " + ST_1);
				 	   System.out.println("数量: " + ST_2);
				 	   System.out.println("单价: " + ST_3);
				 	   System.out.println("价格保护: " + ST_4);
				 	   System.out.println("帐期: " + ST_5);
				 	   System.out.println("有效期: " + ST_6);				 	   
     	  }
     	  if (ST_0==null) { ST_0=new String(" "); System.out.println("序列号:null"); }
     	  if (ST_11==null) { ST_11=new String(" "); System.out.println("品类:null");  }
     	  if (ST_1==null) { ST_1=new String(" "); System.out.println("品类名称:null");  }
     	  if (ST_2==null) { ST_2=new String("0"); System.out.println("数量:null"); }
     	  if (ST_3==null) { ST_3=new String("0.00"); System.out.println("单价:null"); }
     	  if (ST_4==null) { ST_4=new String("0.00"); System.out.println("价格保护:null"); }
     	  if (ST_5==null) { ST_5=new String(" "); System.out.println("帐期:null"); }
     	  if (ST_6==null) { ST_6=new String(" "); System.out.println("有效期:null"); } 
     	  //(品类名称,单位,单价,数量,价格保护,备注)
     	  Vector_temp.add(ST_1);
     	  Vector_temp.add("个");
     	  Vector_temp.add(new Float(ST_3));
     	  Vector_temp.add(new Integer(ST_2));
     	  Vector_temp.add(new Float(ST_4));
        String ST_tmp = new String(" ");     	  
     	  ST_tmp=ST_tmp.concat("帐期");
     	  ST_tmp=ST_tmp.concat(ST_5);
     	  ST_tmp=ST_tmp.concat("有效期");
     	  ST_tmp=ST_tmp.concat(ST_6);
     	  if (ST_tmp==null) { ST_tmp=new String(" "); System.out.println("备注:null"); } 
     	  System.out.println("备注: " + ST_tmp);
     	  Vector_temp.add(ST_tmp);
     	  Hashtable_prn.put(new Integer(i_count++),Vector_temp);
     }	  	  
  }	else {
  			Vector_temp.add("无");
  			Vector_temp.add("个");
  			Vector_temp.add(new Float(0.00));
  			Vector_temp.add(new Integer(0));
  			Vector_temp.add(new Float(0.00));
  			Vector_temp.add("无采购定单明细");
     		Hashtable_prn.put(new Integer(i_count++),Vector_temp);
  }	
  //以下为测试数据
  //Vector Vector_temp=new Vector();
  //Vector_temp.add("马桶(抽水马桶)");
  //Vector_temp.add("个");
  //Vector_temp.add(new Float(50.00));
  //Vector_temp.add(new Integer(3));
  //Vector_temp.add(new Float(45.00));
  //Vector_temp.add("只限广州地区采购");
  //Hashtable_prn.put(new Integer(i_count++),Vector_temp);

  //Vector_temp=new Vector();
  //Vector_temp.add("坐厕");
  //Vector_temp.add("个");
  //Vector_temp.add(new Float(30.50));
  //Vector_temp.add(new Integer(2));
  //Vector_temp.add(new Float(30.00));
  //Vector_temp.add("只限广州地区采购");
  //Hashtable_prn.put(new Integer(i_count++),Vector_temp);
  
  //Vector_temp=new Vector();
  //Vector_temp.add("蹲厕");
  //Vector_temp.add("个");
	//Vector_temp.add(new Float(20.50));
  //Vector_temp.add(new Integer(5));
  //Vector_temp.add(new Float(20.00));
  //Vector_temp.add("只限广州地区采购");
  //Hashtable_prn.put(new Integer(i_count++),Vector_temp);
//以上为测试数据
//===================================提供完毕,以下开始打印

  PrintTable PrintTable_Tmp=new PrintTable();
  BufferedImage image = new BufferedImage(100,100, BufferedImage.TYPE_INT_RGB);
  Graphics g = image.getGraphics();

  Vector Vector_String=new Vector();
  Vector Vector_XPosition=new Vector();
  Vector Vector_YPosition=new Vector();
  Vector Vector_Line=new Vector();
  //double[] d_line={0,0,0,0};
  double xstart=0;
  double xend=0;
  double ystart=0;
  double yend=0;
  double d_XPosition=0;
  double d_YPosition=0;
  LineObj LineObj_Tmp;

  LineObj_Tmp=new LineObj();//-
  xstart=30;
  ystart=50;
  xend=180;
  yend=50; 
  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
  Vector_Line.add(LineObj_Tmp);

  LineObj_Tmp=new LineObj();//|
  xstart=30;
  ystart=50;
  xend=30;
  yend=60; 
  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
  Vector_Line.add(LineObj_Tmp);

  LineObj_Tmp=new LineObj();//-
  xstart=30;
  ystart=60;
  xend=180;
  yend=60; 
  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
  Vector_Line.add(LineObj_Tmp);

  LineObj_Tmp=new LineObj();//|
  xstart=180;
  ystart=60;
  xend=180;
  yend=50; 
  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
  Vector_Line.add(LineObj_Tmp);

  LineObj_Tmp=new LineObj();//|
  xstart=70;
  ystart=50;
  xend=70;
  yend=60; 
  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
  Vector_Line.add(LineObj_Tmp);

  LineObj_Tmp=new LineObj();//|
  xstart=85;
  ystart=50;
  xend=85;
  yend=60; 
  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
  Vector_Line.add(LineObj_Tmp);

  LineObj_Tmp=new LineObj();//|
  xstart=110;
  ystart=50;
  xend=110;
  yend=60; 
  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
  Vector_Line.add(LineObj_Tmp);

  LineObj_Tmp=new LineObj();//|
  xstart=130;
  ystart=50;
  xend=130;
  yend=60; 
  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
  Vector_Line.add(LineObj_Tmp);

  LineObj_Tmp=new LineObj();//|
  xstart=150;
  ystart=50;
  xend=150;
  yend=60;
  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
  Vector_Line.add(LineObj_Tmp);
	  
  Vector_String.add("CMC 采 购 定 单");
	Vector_String.add("制单人:");
	Vector_String.add("单号:");
	Vector_String.add("到货日期:");
	Vector_String.add("到货仓库:");
	Vector_String.add("供货商:");
	Vector_String.add("其它说明:");

	Vector_String.add("品类名称");
	Vector_String.add("单位");
	Vector_String.add("单价");
	Vector_String.add("数量");
	Vector_String.add("价格保护");
	Vector_String.add("备注");
  
  d_XPosition=90;
	Vector_XPosition.add(new Float(d_XPosition));
	d_XPosition=35;
	Vector_XPosition.add(new Float(d_XPosition));
	d_XPosition=110;
	Vector_XPosition.add(new Float(d_XPosition));
	d_XPosition=35;
	Vector_XPosition.add(new Float(d_XPosition));
	d_XPosition=110;
	Vector_XPosition.add(new Float(d_XPosition));
	d_XPosition=35;
	Vector_XPosition.add(new Float(d_XPosition));
  d_XPosition=110;
	Vector_XPosition.add(new Float(d_XPosition));
	
	d_XPosition=45;  //title
	Vector_XPosition.add(new Float(d_XPosition));
	d_XPosition=75;
	Vector_XPosition.add(new Float(d_XPosition));
	d_XPosition=92;
	Vector_XPosition.add(new Float(d_XPosition));
	d_XPosition=116;
	Vector_XPosition.add(new Float(d_XPosition));
	d_XPosition=132;
	Vector_XPosition.add(new Float(d_XPosition));
	d_XPosition=160;
	Vector_XPosition.add(new Float(d_XPosition));

  d_YPosition=25;	
	Vector_YPosition.add(new Float(d_YPosition));
	d_YPosition=31;	
	Vector_YPosition.add(new Float(d_YPosition));
	d_YPosition=31;	
	Vector_YPosition.add(new Float(d_YPosition));
	d_YPosition=37;	
	Vector_YPosition.add(new Float(d_YPosition));
	d_YPosition=37;	
	Vector_YPosition.add(new Float(d_YPosition));
	d_YPosition=43;	
	Vector_YPosition.add(new Float(d_YPosition));
	d_YPosition=43;	
	Vector_YPosition.add(new Float(d_YPosition));

	d_YPosition=55;	 //title
	Vector_YPosition.add(new Float(d_YPosition));
	d_YPosition=55;	
	Vector_YPosition.add(new Float(d_YPosition));
	d_YPosition=55;	
	Vector_YPosition.add(new Float(d_YPosition));
	d_YPosition=55;	
	Vector_YPosition.add(new Float(d_YPosition));
	d_YPosition=55;	
	Vector_YPosition.add(new Float(d_YPosition));
	d_YPosition=55;	
	Vector_YPosition.add(new Float(d_YPosition));

  String ST_Operator=new String("");
  String ST_BillId=new String("");
  String ST_Date=new String("");
  String ST_SupplyId=new String("");
  String ST_SupplyName=new String("");
  String ST_Explain=new String("");
  
  ST_Operator=(String)Vector_overall.elementAt(0);     //制单人
  ST_BillId=(String)Vector_overall.elementAt(1);       //单号
  ST_Date=(String)Vector_overall.elementAt(2);   			 //到货日期
  ST_SupplyId=(String)Vector_overall.elementAt(3);     //到货仓库
  ST_SupplyName=(String)Vector_overall.elementAt(4);   //供货商
  ST_Explain=(String)Vector_overall.elementAt(5);      //其它说明
  
  Vector_String.add(ST_Operator);
  Vector_String.add(ST_BillId);
  Vector_String.add(ST_Date);
  Vector_String.add(ST_SupplyId);
  Vector_String.add(ST_SupplyName);
  Vector_String.add(ST_Explain);
  
	d_XPosition=48;	
	Vector_XPosition.add(new Float(d_XPosition));  
	d_XPosition=120;	
	Vector_XPosition.add(new Float(d_XPosition));  	
	d_XPosition=55;	
	Vector_XPosition.add(new Float(d_XPosition));  
	d_XPosition=130;	
	Vector_XPosition.add(new Float(d_XPosition));  	
	d_XPosition=55;	
	Vector_XPosition.add(new Float(d_XPosition));
	d_XPosition=130;	
	Vector_XPosition.add(new Float(d_XPosition));
	
	d_YPosition=31;	
	Vector_YPosition.add(new Float(d_YPosition));  
	d_YPosition=31;	
	Vector_YPosition.add(new Float(d_YPosition));  
	d_YPosition=37;	
	Vector_YPosition.add(new Float(d_YPosition));  
	d_YPosition=37;	
	Vector_YPosition.add(new Float(d_YPosition));  
	d_YPosition=43;	
	Vector_YPosition.add(new Float(d_YPosition));  
	d_YPosition=43;	
	Vector_YPosition.add(new Float(d_YPosition));  
    
	String ST_Name=new String("");					//品类名称
	String ST_Unit=new String("");      		//单位
	Float F_SinPrice=new Float(0);					//单价Float
	Integer Int_Qty=new Integer(0);					//数量Integer
	Float F_Protect=new Float(0);						//保护价格Float
  String ST_Memo=new String("");    	    //备注
  
  String ST_SinPrice=new String("");      //单价String
  String ST_Qty=new String("");						//数量String
  String ST_Protect=new String("");       //保护价格String
  xstart=30;
  xend=180;
  ystart=60;
  yend=70;
  d_XPosition=35;
  d_YPosition=50;

  Vector Vector_element;
  for (int i=0;i<Hashtable_prn.size();i++){
    Vector_element=new Vector();
  	Vector_element=(Vector)Hashtable_prn.get(new Integer(i));
  	ST_Name=(String)Vector_element.elementAt(0);
  	ST_Unit=(String)Vector_element.elementAt(1);
  	F_SinPrice=(Float)Vector_element.elementAt(2);
  	Int_Qty=(Integer)Vector_element.elementAt(3);
  	F_Protect=(Float)Vector_element.elementAt(4);
  	ST_Memo=(String)Vector_element.elementAt(5);
  	
  	ST_SinPrice=F_SinPrice.toString();
  	ST_Qty=Int_Qty.toString();
  	ST_Protect=F_Protect.toString();

		Vector_String.add(ST_Name);
		Vector_String.add(ST_Unit);
	  Vector_String.add(ST_SinPrice);
		Vector_String.add(ST_Qty);
		Vector_String.add(ST_Protect);
		Vector_String.add(ST_Memo);

	  LineObj_Tmp=new LineObj();//|
	  xstart=30;
	  xend=30;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//|
	  xstart=70;
	  xend=70;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//|
	  xstart=85;
	  xend=85;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//|
	  xstart=110;
	  xend=110;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	
	  LineObj_Tmp=new LineObj();//|
	  xstart=130;
	  xend=130;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//|
	  xstart=150;
	  xend=150;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);
	  
	  LineObj_Tmp=new LineObj();//|
	  xstart=180;
	  xend=180;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(ystart),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

	  LineObj_Tmp=new LineObj();//-
	  xstart=30;
	  xend=180;
	  LineObj_Tmp.setAll(new Float(xstart),new Float(yend),new Float(xend),new Float(yend));
	  Vector_Line.add(LineObj_Tmp);

		d_XPosition=34;
		Vector_XPosition.add(new Float(d_XPosition));	
		d_XPosition=75;
		Vector_XPosition.add(new Float(d_XPosition));	
		d_XPosition=92;
		Vector_XPosition.add(new Float(d_XPosition));	
		d_XPosition=115;
		Vector_XPosition.add(new Float(d_XPosition));
		d_XPosition=135;
		Vector_XPosition.add(new Float(d_XPosition));	
		d_XPosition=152;
		Vector_XPosition.add(new Float(d_XPosition));	

		d_YPosition=(ystart+yend)/2;	
		Vector_YPosition.add(new Float(d_YPosition));
		Vector_YPosition.add(new Float(d_YPosition));
		Vector_YPosition.add(new Float(d_YPosition));
		Vector_YPosition.add(new Float(d_YPosition));
		Vector_YPosition.add(new Float(d_YPosition));
		Vector_YPosition.add(new Float(d_YPosition));
		
	  ystart+=10;
	  yend+=10;
	}
  Vector_String.add("打印日期:");
  Date Date_Tmp=new Date();
  String ST_PrintDate=new String("");
  ST_PrintDate=PrintTable_Tmp.DatetoString(Date_Tmp,13);
  Vector_String.add(ST_PrintDate);

  d_XPosition=135;
  Vector_XPosition.add(new Float(d_XPosition));
  d_XPosition=150;
  Vector_XPosition.add(new Float(d_XPosition));
  d_YPosition=yend;
  Vector_YPosition.add(new Float(d_YPosition));
  Vector_YPosition.add(new Float(d_YPosition));

  PrintTable_Tmp.setPrintData(Vector_String);
  PrintTable_Tmp.setXPosition(Vector_XPosition);
  PrintTable_Tmp.setYPosition(Vector_YPosition);
  PrintTable_Tmp.setLine(Vector_Line);
  PrintTable_Tmp.BeginPrint(g);
%>
<script language="javascript">
function turnto(a){
	form1.action=a;
	form1.submit();
}
</script>
<form name="form1" method="post">
    
</form>
<script language="javascript">
	turnto("0100.jsp");
</script>
