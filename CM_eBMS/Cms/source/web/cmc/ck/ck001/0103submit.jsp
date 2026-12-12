<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		周浩靓
Updated：		李富雄
Date：			2001-03-28
--> 
<%@ page contentType="text/html;charset=gb2312" %>
<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%> 
<%
if (!LoginCheck.isTruely(request,response))  return;
%>

<script language="javascript">
 function clickthis(str1){
	document.form1.action=str1;
	document.form1.submit();
}
</script>
<%
  SplitDisplay SplitDisplay_Tmp1;
	String[] ST_StrInXMLFiledDatas1={
		"stor_rec_no",
		"stor_rec_time",
		"stoc_no",
		"stor_id",
		"dhsj",
		"supply_id",
		"stor_rec_mark",
    "pername"
		};
	
	String[] ST_StrInXMLFiledDatas2={
		"model_id",
		"model_name",
		"dw",
		"jhsl",
		"store_in_det_count",
		"sotre_batch_validdate",
		"bz",
		"rklx",
		"splx",
		"count"
		};
	
	String[] ST_StrInXMLFiledDatas3={
		"serial_no",
		"class_id",
		"quantity"
		};
		
int i,j;
  String stor_rec_no=new String("");
  String stor_rec_time=new String("");
  String stoc_no=new String("");
  String stor_id=new String("");
  String dhsj=new String("");
  String supply_id=new String("");
  String stor_rec_mark=new String("");

  Vector Vector_temp;
  String ST_DtdElementName="";
	String[][] ST_ArrayHead=new String[1][1];
  String ST_StrServlet	 = new String("cms/Ck_010103submit");//远程SERVLET名称
  String ST_StrServerDTDName = new String("cms/dtd/in_ck010103submit_01.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	int i_ErrorNo=-1,k,i_Count=0,i_SerialNo=0;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=null;
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
  Vector Vector_overall;

  //以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
%>

<%

if ("POST".equals(request.getMethod())){
	if ("0102submit.jsp".equals(St_ReviewPage)){
      SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
      SplitDisplay_Tmp1.BackupTextDatas();
      Hashtable_Tmp1=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
      ST_ArrayHead=InvertFun.HashToArray(Hashtable_Tmp1);
      String[] ST_ArrayTmp1=ST_ArrayHead[ST_ArrayHead.length-1];//取出最后一行的明细数据
      Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
      //SplitDisplay_Tmp1.ClearSession();

      Hashtable_Tmp1=Translation.Hashtable_ColToRow(Hashtable_Tmp1);
      ST_ArrayHead=InvertFun.HashToArray(Hashtable_Tmp1);

      Hashtable_Tmp1=new Hashtable();
      Vector_XmlDTDElementName=new Vector();
		  //添加一条记录到HASH表	
		  Vector_Tmp1 = new Vector();//系统标志
		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
      Hashtable_Tmp1.put(new Integer(i_Count++),(Object)Vector_Tmp1);	//系统标志
		  Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
		  //以上代码请大家照抄
      System.out.println("OK+++++++++1");

      Vector_Tmp1 = new Vector();      //主表
      for (i=0;i<Vector_overall.size()-1;i++){ //有个一类判断，临时的最后一个，所以 -1
         XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas1[i],(String)Vector_overall.elementAt(i));
         Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
        }

     XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas1[i],XiTong_Value.getDTDNameValue());
     Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
      
     
      Hashtable_Tmp1.put(new Integer(i_Count++),Vector_Tmp1);//主表
		  Vector_XmlDTDElementName.add("clientheadtrade");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
//      System.out.println(" Vector_XmlDTDElementName length is "+Vector_XmlDTDElementName.size());
//      System.out.println(" Hashtable_Tmp1 length is "+Hashtable_Tmp1.size());
      System.out.println("OK+++++++++2");

      for (i=0;i<ST_ArrayHead.length;i++){ //一行一行，同时处理 子表,明细 数据
          Vector_Tmp1 = new Vector();      //子表
          int len2=0;
          String[][] ST_Array2Tmp1=new String[1][1];
          if (ST_ArrayTmp1[i].length()>0) {
              ST_Array2Tmp1=InvertFun.StringToArray(ST_ArrayTmp1[i]);
              System.out.println("ST_ArrayTmp1[i] is "+ST_ArrayTmp1[i]);
              len2=ST_Array2Tmp1.length;
              }
                    System.out.println("OK+++++++++3");

          for (j=0;j<ST_ArrayHead[i].length;j++){
		          XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas2[j],ST_ArrayHead[i][j]);
              if (j==ST_ArrayHead[i].length-1) XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas2[j],String.valueOf(len2));//如果是明细数据时，不放明细，放明细个数
		          Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
              }
          Hashtable_Tmp1.put(new Integer(i_Count++),Vector_Tmp1);//子表
                System.out.println("OK+++++++++4");

		      Vector_XmlDTDElementName.add("clienttrade");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
          //处理完一行子表后，继续处理这一行的明细
          for (j=0;j<len2;j++){  //len2为上面处理子表时得到的明细个数
              Vector_Tmp1 = new Vector();        //明细
              XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas3[0],String.valueOf(i_SerialNo++));//i_SerialNo序列号累加
              Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);//第一个序号i_SerialNo加到Vector_Tmp1
              for (k=0;k<ST_Array2Tmp1[j].length;k++){
                  XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas3[k+1],ST_Array2Tmp1[j][k]);//第一个是	serial_no,不是真正数据，所以要k+1
		              Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);//每组明细加到Vector_Tmp1
                  }
              Hashtable_Tmp1.put(new Integer(i_Count++),Vector_Tmp1);//明细
    		      Vector_XmlDTDElementName.add("clienttradedetail");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
              }
      }
		  ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		  ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		  ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		  ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		  ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		  ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		  ClientTranslate_Translate.TranslateData();
		  i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		  if (i_ErrorNo!=0){
%>
	<script language="javascript">
		alert("<%=charType.UnicodeToGB(ClientTranslate_Translate.getErrorMsg())%>");
		//document.location="0101.jsp";
    javascript:history.go(-2);
	</script>
<%
    return;
   }
  }
}
%>

<%
if ("POST".equals(request.getMethod())){
	if ("0102submit.jsp".equals(St_ReviewPage)){
  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
  int len1=ClientTranslate_Translate.getRowCounts(ST_DtdElementName);
  int len2=ClientTranslate_Translate.getMaxColCounts(ST_DtdElementName);		
  j=0;
  for (i=0;i<len1;i++){
	j=0;
  stor_rec_no=(String)(ST_ArrayHead[i][j++]);
  stor_rec_time=(String)(ST_ArrayHead[i][j++]);
      stoc_no=(String)(ST_ArrayHead[i][j++]);
      stor_id=(String)(ST_ArrayHead[i][j++]);
      dhsj=(String)(ST_ArrayHead[i][j++]);
      supply_id=(String)(ST_ArrayHead[i][j++]);
      stor_rec_mark=(String)(ST_ArrayHead[i][j++]);
}

      Vector_temp=new Vector();
      Vector_temp.add((String)stor_rec_no);
      Vector_temp.add((String)stor_rec_time);
      Vector_temp.add((String)stoc_no);
      Vector_temp.add((String)stor_id);
      Vector_temp.add((String)dhsj);
      Vector_temp.add((String)supply_id);
      Vector_temp.add((String)stor_rec_mark);
      //Vector_temp.add((String)request.getParameter("Hidden_One"));

      session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
      session.setAttribute("cm.ebms.cmc.lfx.overall", Vector_temp);
  
  }
}
%>
<%
   Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
   i=0;
	 int i_Head_Value_Length=7;//i_Head_Value_Length的初试化数值要各个人自己设定
   if (Vector_overall==null){
   		Vector_overall=new Vector();
   		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");//确保不空,页面调用Vector的数据不会错!
   		}   
   i=0;
%>

<script language="javascript" src="/cms/js/quickey.js"></script> 
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>
 
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript">
function a()
{
window.showModalDialog("0107-0060103.jsp")
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" >
  
<table border="0" cellspacing="0" cellpadding="0" align="center" >
  <tr align="center" valign="middle"> 
      
    <td> 
      <p><b class="pt11"><font color="#0000FF">入 库 单 输 入 成 功</font></b></p>
        
         <form name="form1" method="post" action=""> 
         
        <table width="551" border="0" cellspacing="0" cellpadding="0" class="pt9" height="27">
          <tr> 
            <td height="20" width="100"> 
              <p align="right">入库单编号：</p>
            </td>
            <td height="20" width="160"><%=(String)Vector_overall.elementAt(i)%></td>
    <%i++;%>
            <td height="20" width="100"> 
              <p align="right">&nbsp;入库时间：</p>
            </td>
            <td height="20" width="180"><%=(String)Vector_overall.elementAt(i)%></td>
    <%i++;%>
          </tr>
          <tr> 
            <td height="25" width="100" align="right">订单编号：</td>
            <td height="25" width="160"> <%=(String)Vector_overall.elementAt(i)%></td>
    <%i++;%>
            <td height="25" width="100" align="right">入库地点：</td>
            <td height="25" width="180"><%=(String)Vector_overall.elementAt(i)%></td>
    <%i++;%>
          </tr>
          <tr> 
            <td height="20" align="right" width="100">到货时间：</td>
            <td height="20" width="160"> <%=(String)Vector_overall.elementAt(i)%></td>
    <%i++;%>
            <td align="right" height="20" width="100">供应商：</td>
            <td height="20" width="180"> <%=(String)Vector_overall.elementAt(i)%></td>
    <%i++;%>
          </tr>
          <tr> 
            <td height="20" align="right" width="100">其它说明：</td>
            <td height="20" width="160"> </td>
            <td align="right" height="20" width="100"><%=(String)Vector_overall.elementAt(i)%></td>
    <%i++;%>
            <td height="20" width="180"> </td>
          </tr>

        </table>



<!--**重要:有明细才有以下--><!--**重要:以下的要各个人自己加入到页面中-->
<input type="hidden" name="Hidden_Select_Detail" class="pt9" value=''>
<!--**重要:有明细才有以上--><!--**重要:以上的要各个人自己加入到页面中-->

<%
   SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
	if ("POST".equals(request.getMethod())){
	   if (St_ReviewPage.equals("0102submit.jsp")){
			ST_DtdElementName="servlettrade";
//<明细处理
      ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
      ST_DtdElementName="servlettradedetail";
      String[][] ST_ArrayDetail=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
      ST_ArrayHead=DetailReplace.ArrayRepl(ST_ArrayHead,ST_ArrayDetail);
      System.out.println(" ST_ArrayHead length() "+ST_ArrayHead.length);
      System.out.println(" ST_ArrayHead[0] length() "+ST_ArrayHead[0].length);
//>明细处理   
      SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);

			}
		}
		Vector_temp = new Vector();
		Vector_temp.add("商品代码");
		Vector_temp.add("商品名称");
		Vector_temp.add("单位");
		Vector_temp.add("计划数量");
		Vector_temp.add("单品数");
		Vector_temp.add("有效期");
		Vector_temp.add("备注");
		Vector_temp.add("入库单价");		
 		Vector_temp.add("商品类型");		
   //<!--**重要:有明细才有以下-->
   Vector_temp.add("明细");
  //<!--**重要:有明细才有以上-->

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("010201.jsp");

   Vector Vector_Position=new Vector();
   SplitDisplay_Tmp1.setInputButton(Vector_Position);

   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);
   SplitDisplay_Tmp1.setRowPerPage(500);
   SplitDisplay_Tmp1.setShowButton(-1);

	SplitDisplay_Tmp1.setShowCheckButton(false);
   //以上display的显示做准备
   SplitDisplay_Tmp1.Display();%>
<input type='hidden' name='Hidden_Check' value=''>
<input type='hidden' name='Hidden_Select_Name' value=''>

 <input type="button"  onfocus=clickbutton(this)   name="b_print" value="打印(Alt+P)" onclick=submitform("01prn.jsp") class="pt11">
 <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"  onclick=href("0101.jsp") class="pt11">


</form>
<SCRIPT LANGUAGE="JavaScript">
 var obj;
 var i=0;
 var str_name="";
 for (i=0;i<document.form1.elements.length;i++){
      obj=document.form1.elements[i];
      str_name=obj.name;
   if (str_name.substring(0,6)=="mingxi")
   {
         obj.disabled=true;
    }
}
</SCRIPT>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
