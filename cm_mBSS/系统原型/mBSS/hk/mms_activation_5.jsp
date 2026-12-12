<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<div align="center"> 
  <form name="form1" method="post" action="">
    <br>
    <table width="650" border="1" align="center" bordercolorlight=#006830 bordercolordark=#FFFFFF>
      <tr> 
        <td width="324">
          <table width="317" border="0" cellspacing="0" cellpadding="0">
            <tr> 
              <td width="79"> 
                <div align="right">收取</div>
              </td>
              <td>
                <input type="text" name="textfield2">
              </td>
            </tr>
            <tr> 
              <td> 
                <div align="right">支付方式</div>
              </td>
              <td>
                <select name="select">
                </select>
              </td>
            </tr>
            <tr> 
              <td> 
                <div align="right">支票信用卡号</div>
              </td>
              <td>
                <input type="text" name="textfield">
              </td>
            </tr>
            <tr> 
              <td valign="top"> 
                <div align="right">备注栏</div>
              </td>
              <td>
                <textarea name="textarea" cols="30" rows="3"></textarea>
              </td>
            </tr>
            <tr>
              <td valign="top">&nbsp;</td>
              <td>&nbsp;</td>
            </tr>
          </table>
        </td>
        <td width="324"><table width="310" border="0" cellspacing="0" cellpadding="0">
            <tr> 
              <td colspan="2">
                <div align="left">客户资料</div>
              </td>
            </tr>
            <tr> 
              <td width="77">
                <div align="right">剩上节余</div>
              </td>
              <td width="233"><input type="text" name="textfield3"></td>
            </tr>
            <tr> 
              <td>
                <div align="right">应付银码</div>
              </td>
              <td><input type="text" name="textfield4"></td>
            </tr>
            <tr> 
              <td>
                <div align="right">实收银码</div>
              </td>
              <td><input type="text" name="textfield5"></td>
            </tr>
            <tr> 
              <td>
                <div align="right">户口结余</div>
              </td>
              <td><input type="text" name="textfield6"></td>
            </tr>
            <tr>
              <td>&nbsp;</td>
              <td>&nbsp;</td>
            </tr>
            <tr> 
              <td><div align="right"></div></td>
              <td>&nbsp;</td>
            </tr>
          </table></td>
      </tr>
    </table>
    <table width="650" border="0" cellspacing="0" cellpadding="0">
    <applet code=com.objectplanet.gui.Table
		width=650 height=154 name="Table"
		archive=com.objectplanet.gui.Table.jar VIEWASTEXT>
		<param name=columnCount value=5>
		<param name=gridOn value=true>
		<param name=header value="代码,内容,数量,折扣,金额">
		<param name=columnStretchOn value=false>
		<param name=filterBarOn value=true>
		<param name=decimalCount_2 value= 2>
		<param name=decimalCount_3 value= 2>
		<param name=decimalCount_4 value= 2>
		
		<param name=row_0 value="EasyCharts, binary, no, 233, 199">
		<param name=row_1 value="EasyCharts, binary, yes, 233, 299">
		<param name=row_2 value="EasyCharts, source, no, 431, 549">
		<param name=row_3 value="EasyCharts, source, yes, 431, 649">
		<param name=row_4 value="BarChartApplet, binary, no, 84, 139">
		<param name=row_5 value="BarChartApplet, binary, yes, 84, 199">
		<param name=row_6 value="BarChartApplet, source, yes, 113, 399">
		<param name=row_7 value="PieChartApplet, binary, no, 73, 139">
		<param name=row_8 value="PieChartApplet, binary, yes, 73, 199">
		<param name=row_9 value="PieChartApplet, source, yes, 95, 399">
		<param name=row_10 value="LineChartApplet, binary, no, 83, 139">
		<param name=row_11 value="LineChartApplet, binary, yes, 83, 199">
		<param name=row_12 value="LineChartApplet, source, yes, 111, 399">
		<param name=row_13 value="Surveyor, binary, no, 760, 499">
		<param name=row_14 value="Surveyor, binary, yes, 760, 799">
		<param name=row_15 value="Surveyor, source, yes, 960, 2000">
		<param name=row_16 value="Neptune, 1 probe, yes, 3350, 1500">
		<param name=row_17 value="TabbedPanel, binary, no, 77, 99">
		<param name=row_18 value="TabbedPanel, source, no, 103, 299">
		<param name=row_19 value="ProgressBar, binary, no, 46, 0">
		<param name=row_20 value="ProgressBar, source, no, 51, 99">
		<param name=row_21 value="Border, binary, no, 54, 0">
		<param name=row_22 value="Border, source, no, 57, 99">
		<param name=row_23 value="Table, binary, no, 63, 139">
		<param name=row_24 value="Table, source, yes, 91223, 399.03">
		<param name=selectionMode value=single>
		<param name=columnWidth value="60, 328, 80, 80, 80">
		<param name=columnAlignment value="left, left, right, right, right">
		<param name=columnType value="text, text, number, number, number">
		</applet> 
    </table>
    <br>
    <p> 
      <input type="submit" name="Submit5" value="上一步">
      <input type="submit" name="Submit" value="下一步">
      <input type="submit" name="Submit2" value="结束">
    </p>
    <p>&nbsp;</p>
  </form>
</div>
