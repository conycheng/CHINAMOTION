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
  Hashtable Hashtable_old=(Hashtable)session.getAttribute("Hashtable_save");
  Hashtable Hashtable_new=new Hashtable();
	
	if (Hashtable_old==null){
	  Hashtable_old=new Hashtable();
	}  

  if ("0101.jsp".equals((String)session.getAttribute("Submit_Page"))){
     String ST_pers_username  = (String)charType.UnicodeToGB(request.getParameter("textfield1"));         //制单人
     String ST_stoc_no     = (String)charType.UnicodeToGB(request.getParameter("textfield2"));         //单号
	  String ST_stor_id      = (String)charType.UnicodeToGB(request.getParameter("textfield3"));         //到货仓库
	  String ST_supply_id   = (String)charType.UnicodeToGB(request.getParameter("textfield4"));         //供货商
	  String ST_stoc_date  = (String)charType.UnicodeToGB(request.getParameter("textfield5"));         //到货日期
	  String ST_contract_no = (String)charType.UnicodeToGB(request.getParameter("textfield6"));         //合同号
	  String ST_stoc_mark  = (String)charType.UnicodeToGB(request.getParameter("textfield7"));         //其他说明

	  String ST_act = (String)session.getAttribute("Current_Act");

	  Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
	  Vector_new.add((String)ST_stoid);
	  Vector_new.add((String)ST_stoname);
	  Vector_new.add((String)ST_stograde);
	  Vector_new.add((String)ST_stolocation);
	  Vector_new.add((String)ST_stoarea);
	  Vector_new.add((String)ST_stoatt);
	  Vector_new.add((String)ST_stobuild);
	  Vector_new.add((String)ST_stotel);
	  Vector_new.add((String)ST_stomemo);
    
    if ("Act_Update".equals(ST_act)){          //if Update
       String ST_Rowid=(String)session.getAttribute("Current_Rowid");
       Integer Int_Rowid=new Integer(ST_Rowid);
       int i_rowid=Int_Rowid.intValue();
       session.removeAttribute("Current_Act");
       session.removeAttribute("Current_Rowid");
       VectorOprate VectorOprate_Tmp1=new VectorOprate();
	     Hashtable_new=(Hashtable)VectorOprate_Tmp1.update(Hashtable_old,i_rowid,Vector_new);
	     session.setAttribute("Hashtable_save",Hashtable_new);
    }
    else{
	     VectorOprate VectorOprate_Tmp1=new VectorOprate();
	     Hashtable_new=(Hashtable)VectorOprate_Tmp1.add(Hashtable_old,Vector_new);
	     session.setAttribute("Hashtable_save",Hashtable_new);
	  }
	}
  else {
    if ("010102.jsp".equals((String)session.getAttribute("Submit_Page"))){       //if Submit Page is itself
       if ("delete".equals(request.getParameter("Hidden_Button"))){              //if press delete button                //if press b_delete
          String ST_hidden=new String("");
          ST_hidden=(String)request.getParameter("Hidden_Check");
   
       	  int l,i,j,len1;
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
}
%>

<html>

<head>

<title>采购定单</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="../../../ebms.css">

</head>

<script language="javascript" src="../../../quickey.js"></script>

<script language="javascript" src="../../../enter.js"></script>

<script language="javascript">

function CheckAll(form)
{ 
	for(var i=0;i<form1.elements.length;i++){
		if (form1.elements[i].type=="checkbox"){
			form1.elements[i].click()
	}  
  var hidden_value='';
  for (var i=0;i<form.elements.length;i++){
    var e = form.elements[i];
   // if (e.name.substring(0,5) == 'check')  e.checked = form.chkall.checked;
   // if (e.name.substring(0,5) == 'check' && e.checked) hidden_value = e.value + '||' +  hidden_value;       
    if (e.name.substring(0,5) == 'check' ) hidden_value = e.value + '||' +  hidden_value;       
  }
  document.form1.Hidden_Check.value = hidden_value;
}

function href()
{
//window.location.href="0100.jsp"
form1.action="0100.jsp";
form1.submit();
}

function fadd()
{
//window.location.href="0101.jsp"
form1.action="0101.jsp";
form1.submit();
}

function fdelete()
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
    document.form1.action="0101.jsp";
    document.form1.submit();
 }
}
}
</script>
<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue">采购定单<br>

      <form method="post" action="010101.jsp" name="form1">
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9">

<%
if ("POST".equals((String)request.getMethod())){  


%>        

<%
}
else {
%>
          <tr bgcolor="#FFFFFF"> 
            <td align="right">制单人: </td>
            <td align="left">
              <input type="text" name="textfield1" size="20" class="pt9">
            </td>
            <td align="right">单号:</td>
            <td align="left"> 
              <input type="text" name="textfield2" size="20" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right">到货仓库:</td>
            <td align="left"> 
              <input type="text" name="textfield3" size="20" class="pt9">
            </td>
            <td align="right">供货商:</td>
            <td align="left">
              <input type="text" name="textfield4" size="20" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right">到货日期:</td>
            <td align="left">
              <input type="text" name="textfield5" size="20" class="pt9">
            </td>
            <td align="left">合同号:</td>
            <td align="left">
              <input type="text" name="textfield6" size="20" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right">其他说明: </td>
            <td align="left" colspan="3"> 
              <textarea name="textfield7" cols="60" class="pt9"></textarea>
            </td>
          </tr>
        </table>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" bgcolor="#003399">
          <tr> 
            <td>
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" width="4%">&nbsp;</td>
                  <td class="pt9" width="16%">品类号</td>
                  <td class="pt9" width="20%">数量</td>
                  <td class="pt9" width="20%">单价</td>
                  <td class="pt9" width="20%">价格保护</td>
                  <td class="pt9" width="20%">帐期</td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" height="32" width="4%">
                    <input type="checkbox" name="checkbox1" value="checkbox">
                  </td>
                  <td class="pt9" height="32" width="16%"> 
                    <input type="text" name="textfield422" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4222" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4223" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4224" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4225" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" height="32" width="4%">
                    <input type="checkbox" name="checkbox2" value="checkbox">
                  </td>
                  <td class="pt9" height="32" width="16%"> 
                    <input type="text" name="textfield4227" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4228" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield4229" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42210" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42211" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" height="32" width="4%">
                    <input type="checkbox" name="checkbox3" value="checkbox">
                  </td>
                  <td class="pt9" height="32" width="16%"> 
                    <input type="text" name="textfield42213" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42214" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42215" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42216" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42217" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" height="32" width="4%">
                    <input type="checkbox" name="checkbox4" value="checkbox">
                  </td>
                  <td class="pt9" height="32" width="16%"> 
                    <input type="text" name="textfield42219" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42220" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42221" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42222" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42223" size="10" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center">
                  <td class="pt9" height="32" width="4%">
                    <input type="checkbox" name="checkbox5" value="checkbox">
                  </td>
                  <td class="pt9" height="32" width="16%"> 
                    <input type="text" name="textfield42225" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42226" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42227" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42228" size="10" class="pt9">
                  </td>
                  <td class="pt9" width="20%"> 
                    <input type="text" name="textfield42229" size="10" class="pt9">
                  </td>
                </tr>
              </table>
            </td>
<%
}
%>            
          </tr>
        </table>  <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 
            <td align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)" class="pt11"  onClick="submit()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt11"  onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick="href()">
            </td>
          </tr>
          <tr align="center">
            <td align="center">&nbsp;</td>
          </tr>
          <tr align="center"> 
            <td align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_selectall" value="全选(Alt+F1)" class="pt11" onClick="CheckAll(this.form)">
              <input type="button" onfocus=clickbutton(this) name="b_add" value="增加(F7)" class="pt11"  onClick="fadd()">
              <input type="button" onfocus=clickbutton(this) name="b_delete" value="删除(F8)" class="pt11"  onClick="fdelete()">
          		<input type="hidden" name="Hidden_Check" value="">
          		<input type="hidden" name="Hidden_Button" value="">              
            </td>
          </tr>
          <tr align="center"> 
            <td> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
          </tr>
        </table>

      </form>

    </td>

  </tr>

</table>

</body>

</html>
<%
session.setAttribute("Submit_Page","0101.jsp");
%>
