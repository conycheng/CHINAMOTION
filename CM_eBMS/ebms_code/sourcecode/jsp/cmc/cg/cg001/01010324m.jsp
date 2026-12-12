<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
<%@ page contentType="text/html; charset=gb2312" %>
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
<%
if ("POST".equals(request.getMethod())){
   if ("0101.jsp".equals((String)session.getAttribute("Submit_Page"))){
      String ST_stoc_no=(String)charType.UnicodeToGB(request.getParameter("textfield1"));         //单号
      String ST_stor_id=(String)charType.UnicodeToGB(request.getParameter("textfield2"));        //到货仓库
      String ST_supply_id=(String)charType.UnicodeToGB(request.getParameter("textfield3"));            //供货商
      String ST_stoc_date=(String)charType.UnicodeToGB(request.getParameter("textfield4"));       //到货日期
      String ST_contract_id=(String)charType.UnicodeToGB(request.getParameter("textfield5"));     //合同号
      String ST_stoc_goods_num=(String)charType.UnicodeToGB(request.getParameter("textfield7"));     //采购总量
      String ST_stoc_goods_amount=(String)charType.UnicodeToGB(request.getParameter("textfield8"));            //采购总金额
      String ST_mark=(String)charType.UnicodeToGB(request.getParameter("textfield6"));            //其他说明      
      
      Vector Vector_temp=new Vector();
      Vector_temp.add((String)ST_stoc_no);
      Vector_temp.add((String)ST_stor_id);
      Vector_temp.add((String)ST_supply_id);
      Vector_temp.add((String)ST_stoc_date);
      Vector_temp.add((String)ST_contract_id);
      Vector_temp.add((String)ST_stoc_goods_num);
      Vector_temp.add((String)ST_stoc_goods_amount);
      Vector_temp.add((String)ST_mark);      
      
      session.setAttribute("overall",Vector_temp);
   }
}
%>

<%
Vector Vector_overall=(Vector)session.getAttribute("overall");
int i=0;
%>

<html>
<head>
<title>采购明细单</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="../../../ebms.css">

</head>
<script language="javascript" src="../../../quickey.js"></script>

<script language="javascript" src="../../../enter.js"></script>

<script language="javascript" src="../../../zth2.js"></script>

<script language="javascript">
function Purchase()
{
	if(form1.class_id.value == "" ) {
	   alert ("必须输入品类号");
	   form1.class_id.focus();
		return false;
	}
	if(form1.quantity.value == "" ) {
	   alert ("必须输入数量");
	   form1.quantity.focus();
		return false;
	}	
	if(checkNumCanEmpty(form1.quantity.value)==false) {
	   alert ("数量必须输入数字");
	   form1.quantity.focus();
		return false;
	}	
	if(form1.sin_price.value == "" ) {
	   alert ("必须输入单价");
	   form1.sin_price.focus();
		return false;
	}	
	if(checkNumCanEmpty(form1.sin_price.value)==false) {
	   alert ("单价必须输入数字");
	   form1.sin_price.focus();
		return false;
	}		
	if(form1.protect_price.value == "" ) {
	   alert ("必须输入价格保护");
	   form1.protect_price.focus();
		return false;
	}	
	if(checkNumCanEmpty(form1.protect_price.value)==false) {
	   alert ("价格保护必须输入数字");
	   form1.protect_price.focus();
		return false;
	}			
	if(form1.account_date.value == "" ) {
	   alert ("必须输入帐期");
	   form1.account_date.focus();
		return false;
	} 
	if(checkNumCanEmpty(form1.account_date.value)==false) {
	   alert ("帐期(天数)必须输入数字");
	   form1.account_date.focus();
		return false;
	}			
	if(form1.validdate.value == "" ) {
	   alert ("必须输入有效期");
	   form1.validdate.focus();
		return false;
	}
	if(checkNumCanEmpty(form1.validdate.value)==false) {
	   alert ("有效期(天数)必须输入数字");
	   form1.validdate.focus();
		return false;
	}				
	return true;
}

function CheckAll(form)
{ var hidden_value='';
  for (var i=0;i<form.elements.length;i++){
    var e = form.elements[i];
    if (e.name.substring(0,5) == 'check')  e.checked = form.chkall.checked;
    if (e.name.substring(0,5) == 'check' && e.checked) hidden_value = e.value + '||' +  hidden_value;       
  }
  document.form1.Hidden_Check.value = hidden_value;
}

function check()
{ var hidden_value='';
  for (var i=0;i<form1.elements.length;i++){
    var e = form1.elements[i];
    if (e.name.substring(0,5) == 'check' && e.checked){
       hidden_value = e.value + '||' +  hidden_value;
    }
  }
  document.form1.Hidden_Check.value = hidden_value;
}

function press_add()
{
   if ( Purchase() ) {
		document.form1.Hidden_Button.value = "add";
		document.form1.action="01010324.jsp";
		document.form1.submit();
   }      
}

function press_delete()
{
var num=0
for(var i=0;i<form1.elements.length;i++){
   if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
      num+=1
   }
}
if(num==0 ){
   alert("您最少要选择一个才能删除!")
}else {
 if (confirm("您选择了删除"+num+"个记录?")){
    document.form1.Hidden_Button.value = "delete";
    document.form1.action="01010324.jsp";
    document.form1.submit();
 }
}
}

function fNextStep(a) {
    document.form1.action=a;
    document.form1.submit();
}

function fPrevStep(a) {
    document.form1.Hidden_Button.value = "Modify";
    document.form1.action=a;
    document.form1.submit();
}
</script>

<body bgcolor="#FFFFFF" text="#000000" onload=foc()><form name="form1" method="post" action="">
<p align="center"> <font color="#0000FF">采购明细单录入</font></p>
  <table width="520" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">制单人: </td>
      <td align="left" width="34%"></td>
      <td align="left" width="13%">单号:</td>
      <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">到货仓库:</td>
      <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
      <td align="left" width="13%">供货商:</td>
      <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td align="left" width="16%">到货日期:</td>
      <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
      <td align="left" width="13%">合同号:</td>
      <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">采购总量:</td>
      <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
      <td align="left" width="13%">总金额:</td>
      <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">其他说明: </td>
      <td align="left" colspan="3"><%=(String)Vector_overall.elementAt(i)%></td>
    </tr>
  </table>

  <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" bgcolor="#003399" align="center">
    <tr> 
      <td>
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">品类号: </td>
            <td align="left" width="34%">
              <input type="text" name="class_id" size="20" class="pt9" onfocus="next(this)">
            </td>
            <td align="left" width="15%">数量:</td>
            <td align="left" width="35%">
              <input type="text" name="quantity" size="20" class="pt9" onfocus="next(this)">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">单价:</td>
            <td align="left" width="34%">
              <input type="text" name="sin_price" size="20" class="pt9" onfocus="next(this)">
            </td>
            <td align="left" width="15%">价格保护:</td>
            <td align="left" width="35%">
              <input type="text" name="protect_price" size="20" class="pt9" onfocus="next(this)">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">帐期:</td>
            <td align="left" width="34%">
              <input type="text" name="account_date" size="20" class="pt9" onfocus="next(this)">
            </td>
            <td align="left" width="15%">有效期:</td>
            <td align="left" width="35%">
              <input type="text" name="validdate" size="20" class="pt9" onfocus="next(this)">
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>

<p>&nbsp;</p><table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" bgcolor="#003399" align="center">
  <tr> 
    <td>
        <table width="100%" border="0" cellspacing="1" cellpadding="1">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9" width="20">&nbsp;</td>
            <td class="pt9" width="70">品类号 </td>
            <td class="pt9" width="70">数量</td>
            <td class="pt9" width="70">单价</td>
            <td class="pt9" width="70">价格保护</td>
            <td class="pt9" width="70">帐期</td>
            <td class="pt9" width="70">有效期</td>
        </tr>

<%
if ("POST".equals(request.getMethod())){
   if ("01010324.jsp".equals((String)session.getAttribute("Submit_Page"))){   
      Hashtable Hashtable_old=(Hashtable)session.getAttribute("Hashtable_save");
      Hashtable Hashtable_new=new Hashtable();
	
	    if (Hashtable_old==null) Hashtable_old=new Hashtable();
	       
      if ("add".equals(request.getParameter("Hidden_Button"))){     
             String ST_class_id = (String)charType.UnicodeToGB(request.getParameter("class_id"));              //品类号
             String ST_quantity = (String)charType.UnicodeToGB(request.getParameter("quantity"));              //数量
	          String ST_sin_price = (String)charType.UnicodeToGB(request.getParameter("sin_price"));            //单价
	          String ST_protect_price = (String)charType.UnicodeToGB(request.getParameter("protect_price"));    //保护价格
	          String ST_account_date = (String)charType.UnicodeToGB(request.getParameter("account_date"));      //帐期
	          String ST_validdate = (String)charType.UnicodeToGB(request.getParameter("validdate"));      //帐期
	          
		      Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
	          Vector_new.add((String)ST_class_id);
	          Vector_new.add((String)ST_quantity);
	          Vector_new.add((String)ST_sin_price);
	          Vector_new.add((String)ST_protect_price);
	          Vector_new.add((String)ST_account_date);
	          Vector_new.add((String)ST_validdate);
	          
	          VectorOprate VectorOprate_Tmp1=new VectorOprate();
	          Hashtable_new=(Hashtable)VectorOprate_Tmp1.add(Hashtable_old,Vector_new,false);
	          session.setAttribute("Hashtable_save",Hashtable_new);	   
      }
      
      if ("delete".equals(request.getParameter("Hidden_Button"))){  
          String ST_hidden=new String("");
          ST_hidden=(String)request.getParameter("Hidden_Check");
   
       	  int l,j,len1;
	        Vector Vector_Tmp=new Vector();			
					l=0;
					if (ST_hidden.length()>0){
				    j=0;
					  for (len1=0;ST_hidden.length()>0;len1++) {
						    j=ST_hidden.indexOf("||",0);
						    if (j==-1) break;
						    else {
				           Vector_Tmp.addElement(ST_hidden.substring(0,j));
						       ST_hidden=ST_hidden.substring(j+2,ST_hidden.length());
						    }
				    }
				  }
		      
		      VectorOprate VectorOprate_Tmp1=new VectorOprate();
       
          for (i=0;i<Vector_Tmp.size();i++){
              String ST_location=new String("");
              ST_location=(String)Vector_Tmp.elementAt(i);
              //Integer Int_location=new Integer(Integer.parseInt(ST_slocation));
              Integer Int_location=new Integer(ST_location);
              int i_location=Int_location.intValue();
           
              Hashtable_new=(Hashtable)VectorOprate_Tmp1.delete(Hashtable_old,i_location); 
		      }      

	        session.setAttribute("Hashtable_save",Hashtable_new);      
      }
   }
}
%>

<%
if ("POST".equals(request.getMethod()) && "01010324.jsp".equals((String)session.getAttribute("Submit_Page"))){
   Hashtable Hashtable_new=(Hashtable)session.getAttribute("Hashtable_save");
   Vector Vector_Tmp1=new Vector();
   Integer Int_j=new Integer(0);
   Vector_Tmp1=(Vector)Hashtable_new.get((Integer)Int_j);
   for (int j=0;j<Vector_Tmp1.size();j++){  
      int count=0;
      Integer IN_Count=new Integer(count);   
%>

        <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9"> 
              <input type="checkbox" name="check<%=j%>" value="<%=j%>" Onclick="check()">
          </td>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
        </tr>

<%
   }
}   
%>

<%
if (("POST".equals(request.getMethod())) && ("0101.jsp".equals((String)session.getAttribute("Submit_Page"))) && ("Modify".equals((String)session.getAttribute("Current_Act")))){
   Hashtable Hashtable_new2=(Hashtable)session.getAttribute("Hashtable_save");
   Vector Vector_Tmp12=new Vector();
   Integer Int_j2=new Integer(0);
   Vector_Tmp12=(Vector)Hashtable_new2.get((Integer)Int_j2);
   for (int j2=0;j2<Vector_Tmp12.size();j2++){  
      int count2=0;
      Integer IN_Count2=new Integer(count2);   
%>

        <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9"> 
              <input type="checkbox" name="check<%=j2%>" value="<%=j2%>" Onclick="check()">
          </td>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
          <%count2++;IN_Count2=new Integer(count2);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
          <%count2++;IN_Count2=new Integer(count2);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
          <%count2++;IN_Count2=new Integer(count2);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
          <%count2++;IN_Count2=new Integer(count2);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
          <%count2++;IN_Count2=new Integer(count2);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
        </tr>

<%
   }
}   
%>

        
      </table>
    </td>
  </tr>
</table>
  <p align="center"><font color="#0000FF"><span class="pt9"> 
    <input type="checkbox" name="chkall" value="checkbox" onClick="CheckAll(this.form)">
    全选</span></font></p>
  <p align="center"> 
    <input type="button" onfocus=clickbutton(this) name="b_add" value="增加(F7)" Onclick=press_add()>
    <input type="button" onfocus=clickbutton(this) name="b_delete" value="删除(F8)" Onclick=press_delete()>
    <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" onClick=fNextStep("010101.jsp")>
    <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick=fPrevStep("0101.jsp")>
    <input type="hidden" name="Hidden_Check" value="">
    <input type="hidden" name="Hidden_Button" value="">
  </p>
</form>
</body>
</html>

<%
session.setAttribute("Submit_Page","01010324.jsp");
%>