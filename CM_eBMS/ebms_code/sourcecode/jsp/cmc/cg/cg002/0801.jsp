<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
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
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();

if (St_ReviewPage.equals("0200.jsp")) {
   AprilDisplay AprilDisplayCao = new AprilDisplay(request,response);
	 AprilDisplayCao.ClearSession();
   SplitDisplay SplitDisplayCao = new SplitDisplay(request,response,out);
   SplitDisplayCao.ClearSession();	
}	
%>

<%	
	//分段编码长度限制
	int i_EveryUnitCount[] =	{
					3,
					3,
					3,
					3,
					3,
					0,
					0
					};
	int i_count=0;  //编码总长度
	int i;				
	for (i=0;i<i_EveryUnitCount.length;i++) i_count+=i_EveryUnitCount[i];						
%>

<%
String ST_choosepl = new String("");
String ST_maduan  = new String("");
String ST_len3 = new String("   ");
String ST_len15 = new String("               ");
if (St_ReviewPage.equals("060150.jsp")) {
    ST_choosepl = (String)request.getParameter("choosepl");	 
}
if (St_ReviewPage.equals("02011301.jsp")) {
    ST_choosepl = (String)session.getAttribute("lwf_choosepl");
}
if (ST_choosepl==null) {
	ST_choosepl = "";
}
if (ST_choosepl.equals(ST_len15)) {
	ST_choosepl = "";
}
int ibegin=0, iend=0, ilen=0;
ilen=ST_choosepl.length();
%>

<%
	Vector Vector_overall=(Vector)session.getAttribute("overall");
	//int i=0;
	i=0;
	int i_Head_Value_Length=10;//i_Head_Value_Length的初试化数值要各个人自己设定
	if (Vector_overall==null){
		Vector_overall=new Vector();
		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");//确保不空,页面调用Vector的数据不会错!
	}   
	i=0;	
%>

<html>
<head>
<title>售价查询</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
</head>

<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../zth2.js"></script>
<%
	AprilDisplay AprilDisplay_0401 = new AprilDisplay();
	AprilDisplay_0401.Show_fNextPrevBackHref(response, out);
%>

<script language="javascript">
function chk_validmd() {
	var md_value;
	<%	
	for (i=0;i<i_EveryUnitCount.length;i++){
	%>
			md_value=form1.maduan<%=i%>.value;
			if (md_value.length!=0 ) {
				if (!CmcIsLetter(md_value)) {
					 form1.maduan<%=i%>.focus();
				 	 return false;
				}	
			}
	<%
	}
	%>
	return true;
}	
function chk_maduan() {
	var element_value;
	var hidden_value="";	
	var count=0;
    document.form1.Hidden_Model.value = hidden_value;
	<%	
	for (i=0;i<i_EveryUnitCount.length;i++){
	%>
	//JS..........
		element_value=form1.maduan<%=i%>.value;
		hidden_value+=element_value;
		count+=element_value.length;
		if (element_value.length!=0) {
			if (element_value.length!=<%=i_EveryUnitCount[i]%>)	{
				alert("码段<%=i+1%>应该输入<%=i_EveryUnitCount[i]%>位编码!");
				form1.maduan<%=i%>.focus();
				return false;
			}		
		}	
	//JS..........
	<%
		}
		i=0;
	%>
   document.form1.Hidden_Model.value = hidden_value;
	return true;
}

function chk_dm() {
    document.form1.ALL_DIAN_MIAN.value="0";
	for(var i=0;i<form1.elements.length;i++){
	   if ((document.form1.elements[i].checked) && (document.form1.elements[i].name != "chkall") && (document.form1.elements[i].name =="checkboxdm")){
	        document.form1.ALL_DIAN_MIAN.value="1";
	   }
	}   
	if (document.form1.ALL_DIAN_MIAN.value=="1") {
   	    document.form1.choosedm.value="";  
	    return true;
	} else {
	    return false;
	}
}

function chooseshop()
{
	if( chk_dm() )  {
	    alert("你已经选择了所有店面!");
	} else {
		document.form1.action="08011301.jsp";
		document.form1.submit();   
	}	
}

function chk_choosedm() {
   		if (( document.form1.ALL_DIAN_MIAN.value=="0")  && (document.form1.choosedm.value=="")) {
   			document.form1.checkboxdm.focus();
   			alert("请确认店面选择!");
   			return false;
   		} else {
   		   return true;
   		}
}

function ftijiao(a) {
	 if (!chk_validmd()) { return; }
   if ( chk_maduan() ) {
   		chk_dm();
   		if ( chk_choosedm() ) {
			document.form1.action=a;
			document.form1.submit();   
		}	
	}	
}
</script>
<link rel="stylesheet" href="../../../ebms.css">
<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 
    <td class="pt11blue"> 售 价 查 询<br>
      <form method="post" action="" name="form1">
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td align="center" class="pt11">请输入查询条件</td>
          </tr>
          <tr> 
            <td align="center" class="pt11">&nbsp;</td>
          </tr>
        </table>

        <table width="374" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9" align="center">序列</td>
            <td class="pt9">商品编码</td>
            <td class="pt9" align="center">代码</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">1</td>
            <td class="pt9">码段1</td>
            <td class="pt9" align="center"> 
              <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			iend = ibegin +  i_EveryUnitCount[0];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>
              <input type="text" name="maduan0" class="pt9" size="6" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">2</td>
            <td class="pt9">码段2</td>
            <td class="pt9" align="center"> 
              <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<1;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[1];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>
              <input type="text" name="maduan1" class="pt9" size="6" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">3</td>
            <td class="pt9">码段3</td>
            <td class="pt9" align="center"> 
              <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<2;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[2];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>
              <input type="text" name="maduan2" class="pt9" size="6" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">4</td>
            <td class="pt9">码段4</td>
            <td class="pt9" align="center"> 
              <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<3;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[3];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>
              <input type="text" name="maduan3" class="pt9" size="6" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">5</td>
            <td class="pt9">码段5</td>
            <td class="pt9" align="center"> 
              <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<4;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[4];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>
              <input type="text" name="maduan4" class="pt9" size="6" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">6</td>
            <td class="pt9">码段6</td>
            <td class="pt9" align="center"> 
              <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<5;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[5];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>
              <input type="text" name="maduan5" class="pt9" size="6" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">7</td>
            <td class="pt9">码段7</td>
            <td class="pt9" align="center"> 
              <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<6;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[6];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>
              <input type="text" name="maduan6" class="pt9" size="6" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF">
            <td class="pt9" align="center" width="57">8</td>
            <td class="pt9" width="114">所有店面</td>
            <td class="pt9" align="center" width="193"> 
                  <%
	                  String ST_Var1=(String)Vector_overall.elementAt(i++);
	                  if (ST_Var1.equals("1")) {
	                  	ST_Var1="checked";
	                 	} else {
	                 		ST_Var1="";
	                 	}	
                  %>
              <input type="checkbox" name="checkboxdm" value="checkbox" onfocus="next(this)" class="pt9" onclick=chk_dm() <%=ST_Var1%>>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" width="57">9</td>
            <td class="pt9" width="114">店面选择</td>
            <td class="pt9" align="center" width="193"> 
                    <%
                         String ST_choosedm = new String("");
                         ST_choosedm = (String)Vector_overall.elementAt(i++);
                         if (St_ReviewPage.equalsIgnoreCase("08011301_bridge.jsp")) {
                         		ST_choosedm = (String)session.getAttribute("lwf_choosedm");
                         }		
                         if (ST_choosedm == null) {
                             	ST_choosedm = "";
                         }
                    %>
              <input type="text" name="choosedm" readonly=true class="pt9" readonly=true  value="<%=ST_choosedm%>">
            </td>
          </tr>
        </table>
        <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 
            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_choosedm" value="店面选择(Alt+D)" onClick=chooseshop() class="pt11">
             <br> 
             <br>
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)" onClick=ftijiao("080101.jsp") class="pt11">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" onClick=back("0200.jsp") class="pt11">
  				<input type="hidden" name="Hidden_Check" value="">
  				<input type="hidden" name="Hidden_Button" value="">               
  				<input type="hidden" name="Hidden_Model" value="">    
  				<input type="hidden" name="ALL_DIAN_MIAN" value="">                                      
            </td>
          </tr>
        </table>
      </form>
    </td>
  </tr>
</table>
</body>
</html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
