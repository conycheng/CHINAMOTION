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
				java.sql.*,
				java.text.*
				
				"

%>

<%				
String ST_now=new String("");
java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
ST_now = (String)formater.format(new java.util.Date());

//System.out.println("wy: ");

%>

<html>
<head>
<title><%=ST_now%></title>
</head>
<body>

<table border="0" cellspacing="0" cellpadding="0" align="center" width="530">
  <tr align="center" valign="middle"> 
    <td> 
      <p><b class="pt11"><font color="#0000FF">报表</font></b></p>
         <form name="form1" method="post" action="CeoServlet"> 
        <table width="320" border="0" cellspacing="1" cellpadding="1" class="pt9" height="27" bgcolor="#003399">
          <tr bgcolor="#FFFFFF"> 
            <td height="20" align="right" bgcolor="#EBEBEB" width="74"> 时间：</td>
            <td height="20" colspan="2"> 
              <input type="text" name="b_date" class="pt9" size="10" maxlength="10" value="2001-00-00" >
              至   
              <input type="text" name="textfield2" class="pt9" size="10"  maxlength="10" value="2001-00-00" >  
            </td>  
          </tr>  
          <tr bgcolor="#FFFFFF">  
            <td height="20" align="right" bgcolor="#EBEBEB" width="74">营业点：</td>  
            <td height="20" colspan="2">  
              <select name="TranSite" size="1" >  
                
				            <option value="0">0 广州公司所有店面</option> 
               
				            <option value="999">999 废弃仓</option> 
               
				            <option value="C001">C001 连锁-总仓</option> 
               
				            <option value="C002">C002 连锁-质量仓</option> 
               
				            <option value="C003">C003 连锁-质量仓2</option> 
               
				            <option value="C004">C004 连锁-丢失仓</option> 
               
				            <option value="C101">C101 深圳分仓</option> 
               
				            <option value="C201">C201 东莞分仓</option> 
               
				            <option value="C301">C301 佛山分仓</option> 
               
				            <option value="C401">C401 中山分仓</option> 
               
				            <option value="C501">C501 珠海分仓</option> 
               
				            <option value="C601">C601 惠州分仓</option> 
               
				            <option value="C701">C701 顺德分仓</option> 
               
				            <option value="C801">C801 湛江分仓</option> 
               
				            <option value="C901">C901 信通公司分仓</option> 
               
				            <option value="D001">D001  
                            连锁-003中南民航管理局</option> 
               
				            <option value="D002">D002 连锁-006知已通讯</option> 
               
				            <option value="D003">D003 连锁-011铃通电信</option> 
               
				            <option value="D004">D004 连锁-012讯恒通讯</option> 
               
				            <option value="D005">D005 连锁-016广联电讯</option> 
               
				            <option value="D006">D006 连锁-018畅宇贸易</option> 
               
				            <option value="D007">D007 连锁-022新市畅通</option> 
               
				            <option value="D008">D008 连锁-026文盛</option> 
               
				            <option value="D009">D009 连锁-032天河兴达</option> 
               
				            <option value="D010">D010 连锁-042黄埔佳讯</option> 
               
				            <option value="D011">D011 连锁-177摩托罗拉城</option> 
               
				            <option value="D012">D012 连锁-221国安通信</option> 
               
				            <option value="D013">D013 连锁-223新发展</option> 
               
				            <option value="D014">D014 连锁-2AA 广州银河系</option> 
               
				            <option value="D015">D015 连锁-118南沙</option> 
               
				            <option value="D016">D016 连锁-161竹料</option> 
               
				            <option value="D017">D017 连锁-175南岗</option> 
               
				            <option value="D018">D018 连锁-010建德电讯</option> 
               
				            <option value="D019">D019 连锁-027恒创科技</option> 
               
				            <option value="D020">D020 连锁-028大维电子</option> 
               
				            <option value="D021">D021 连锁-029新市永通</option> 
               
				            <option value="D022">D022 连锁-030八通电器</option> 
               
				            <option value="D023">D023 连锁-031龙迅文化</option> 
               
				            <option value="D024">D024 连锁-034同德宝通</option> 
               
				            <option value="D025">D025 连锁-036四海通迅</option> 
               
				            <option value="D026">D026 连锁-038日々通迅</option> 
               
				            <option value="D027">D027 连锁-044华联</option> 
               
				            <option value="D028">D028 连锁-045纵横</option> 
               
				            <option value="D029">D029 连锁-046利达</option> 
               
				            <option value="D030">D030 连锁-047大新</option> 
               
				            <option value="D031">D031 连锁-048建和</option> 
               
				            <option value="D032">D032 连锁-049创佳</option> 
               
				            <option value="D033">D033 连锁-053永联</option> 
               
				            <option value="D034">D034 连锁-058天宇</option> 
               
				            <option value="D035">D035 连锁-061恒新</option> 
               
				            <option value="D036">D036 连锁-062天玮</option> 
               
				            <option value="D037">D037 连代-101江南</option> 
               
				            <option value="D038">D038 连代-108开发区</option> 
               
				            <option value="D039">D039 连代-139石碑东</option> 
               
				            <option value="D040">D040 连锁-039赛格特</option> 
               
				            <option value="F001">F001 深圳分公司</option> 
               
				            <option value="F002">F002 东莞分公司</option> 
               
				            <option value="F003">F003 佛山分公司</option> 
               
				            <option value="F004">F004 中山分公司</option> 
               
				            <option value="F005">F005 珠海分公司</option> 
               
				            <option value="F006">F006 惠州分公司</option> 
               
				            <option value="F007">F007 顺德分公司</option> 
               
				            <option value="F008">F008 湛江分公司</option> 
               
				            <option value="F009">F009 广州信通公司</option> 
               
				            <option value="GZTYZG">GZTYZG 广州天音专柜</option> 
               
				            <option value="GZYH08">GZYH08 银河芳村</option> 
               
				            <option value="GZYH14">GZYH14 银河江南西</option> 
               
				            <option value="GZYH18">GZYH18 银河中心店</option> 
               
				            <option value="GZYH23">GZYH23 银河员村</option> 
               
				            <option value="GZYH25">GZYH25 银河中山八</option> 
               
				            <option value="GZYH26">GZYH26 银河中山三</option> 
               
				            <option value="GZYHZG">GZYHZG 银河概念</option> 
               
				            <option value="P001">P001 连锁-批发概念</option> 
               
				            <option value="P002">P002 连锁-批发江南西</option> 
               
				            <option value="P003">P003 连锁-批发人民南</option> 
               
				            <option value="P004">P004 连锁-批发新市</option> 
               
				            <option value="P005">P005 连锁-批发业务</option> 
               
				            <option value="P006">P006 连锁-批发增城</option> 
               
				            <option value="P007">P007 连锁-批发2</option> 
               
				            <option value="T001">T001 连锁-户外促销点</option> 
               
				            <option value="T002">T002 连锁-天音专柜</option> 
               
				            <option value="T003">T003 连锁-网上销售</option> 
               
				            <option value="T004">T004 连锁-银河专柜</option> 
               
				            <option value="T005">T005 连锁-公司直销</option> 
               
				            <option value="Z001">Z001 连锁-长堤</option> 
               
				            <option value="Z002">Z002 连锁-赤岗</option> 
               
				            <option value="Z003">Z003 连锁-德政中</option> 
               
				            <option value="Z004">Z004 连锁-东都</option> 
               
				            <option value="Z005">Z005 连锁-东风中</option> 
               
				            <option value="Z006">Z006 连锁-东湖</option> 
               
				            <option value="Z007">Z007 连锁-多宝路</option> 
               
				            <option value="Z008">Z008 连锁-芳村</option> 
               
				            <option value="Z009">Z009 连锁-概念店</option> 
               
				            <option value="Z011">Z011 连锁-和平西</option> 
               
				            <option value="Z012">Z012 连锁-黄埔</option> 
               
				            <option value="Z013">Z013 连锁-黄埔港湾路</option> 
               
				            <option value="Z014">Z014 连锁-江南西</option> 
               
				            <option value="Z015">Z015 连锁-人民南</option> 
               
				            <option value="Z016">Z016 连锁-寺右新马路</option> 
               
				            <option value="Z017">Z017 连锁-体育西</option> 
               
				            <option value="Z018">Z018 连锁-天河中心店</option> 
               
				            <option value="Z019">Z019 连锁-同和</option> 
               
				            <option value="Z020">Z020 连锁-小北</option> 
               
				            <option value="Z021">Z021 连锁-新长堤</option> 
               
				            <option value="Z022">Z022 连锁-新市</option> 
               
				            <option value="Z023">Z023 连锁-员村</option> 
               
				            <option value="Z024">Z024 连锁-增城营业点</option> 
               
				            <option value="Z025">Z025 连锁-中山八</option> 
               
				            <option value="Z026">Z026 连锁-中山三</option> 
               
				            <option value="Z027">Z027 连锁-站前路</option> 
               
				            <option value="Z999">Z999 临时连锁-东风中</option> 
               
              </select> 
            </td> 
          </tr> 
        </table> 
        <br> 
        <input type="submit" name="b_submit" value="查询(F2)" class="pt11" > 
        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=window.close()>    
      </form>               
      </td>               
    </tr>               
  </table>                
      
    
<table width="500" border="0" align="center" cellpadding="0" cellspacing="0">    
  <tr bgcolor="#EBEBEB">     
    <td width="50" height="25" class="pt11"><font color="#0000FF">说明：</font></td>    
    <td width="450" height="25" class="pt11"></td>    
  </tr>    
  <tr bgcolor="#EBEBEB">    
    <td colspan="2" height="25" class="pt11"><font color="#0000FF">1、</font></td>   
  </tr>   
  <tr bgcolor="#EBEBEB">    
    <td colspan="2" height="25" class="pt11">    
      <p align="left"><font color="#0000FF">2、</font></p>   
    </td>   
  </tr>   
</table>   
   
</body>   
</html>              
   
   
