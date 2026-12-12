/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.io.*;
import java.util.*;
import com.sun.image.codec.jpeg.*;
import java.awt.image.*;
import java.awt.*;
import java.awt.print.*;
//import javax.servlet.*;
//import javax.servlet.http.*;

/*
	说明：		此文档是用来打印一些要套打的发票、小票等单据所用；
	测试结果：打印机将会按规定走纸,不会自动分页,并且;
	测试环境：JAVA3以上版本；
	设计：		章桂华
	日期：		2001-4-12
	注意：		有几个参数是要各个用户根据自己的打印机调整设置的；
						
*/
public class PrintTable implements Printable {
	public Font 	Font_Print;			//显示的字符串的字体

	public Vector V_InvoiceData;	//显示的字符串
	public Vector V_XPosition;		//显示的字符串的X坐标位置,mm
	public Vector V_YPosition;		//显示的字符串的Y坐标位置,mm

	public Vector V_Line;				  //边框的起始座标位置,mm
	
	public double d_PageWidth;		//打印发票的宽度,mm
	public double d_PageHeight;		//打印发票的高度,mm
	
	public int   i_XPrinterStart;	//能在纸张的最左边打印出一个完整字符的X坐标位置(打印机坐标系),pix
	public int   i_YPrinterStart;	//能在纸张的最左边打印出一个完整字符的Y坐标位置(打印机坐标系),pix

	public double d_XPageStart;		//能在纸张的最左边打印出一个完整字符的X坐标位置(纸张最左上角为0,0的坐标系),与i_XPrinterStart对应,mm
	public double d_YPageStart;		//能在纸张的最左边打印出一个完整字符的Y坐标位置(纸张最左上角为0,0的坐标系),与i_YPrinterStart对应,mm

	public double d_XPixPerMM;		//实际打印1毫米时所占用的打印机X方向单元个数,pix/mm
																//PrinterMaxX1/PageMaxX1,可以通过画矩形的方法得到这几个值
																//PrinterMaxX1	-----打印机所对应的最右边能画出水平直线的数值(用程序调,单位像素,此处值为468,能打印出字符的起点为0坐标)
																//PageMaxX1		-----纸上所对应的能画出最长水平直线的宽度数值(用尺量,单位毫米,此处值为165.1mm)

	public double d_YPixPerMM;		//实际打印1毫米时所占用的打印机Y方向单元个数,pix/mm
																//PrinterMaxY1/PageMaxY1,可以通过画矩形的方法得到这几个值
																//PrinterMaxY1	-----打印机所对应的最下边能画出竖直线的数值(用程序调,单位像素,此处值为384,能打印出字符的起点为0坐标)
																//PageMaxY1		  -----纸上所对应的能画出最长竖直线的高度数值(用尺量,单位毫米,此处值为133.5mm)

	public double d_XAdjustPage;	//安装人员可能要调整所有打印的位置的校准X坐标绝对值,保留,mm
	public double d_YAdjustPage;	//安装人员可能要调整所有打印的位置的校准Y坐标绝对值,保留,mm

	public double d_ActualHeightPerDefault;		//根据实际默认值时,得到实际打印出的高度(用尺量,单位毫米)
	public double d_ActualHeightWillPrint;		//根据实际默认值时,得到实际打印出的高度(用尺量,单位毫米)
	public String ST_FontName = "SimHei";
	public int iFontSize = 8;

	public PrintTable(){
		int i=0;
		this.V_InvoiceData=new Vector();
		this.V_XPosition=new Vector();
		this.V_YPosition=new Vector();
		this.V_Line=new Vector();

		this.Font_Print = new Font(this.ST_FontName,1,this.iFontSize);
		this.i_XPrinterStart = 0;
		this.i_YPrinterStart = 8;//48
		this.d_XPageStart = 16.2;//根据实际需要可以调整
		this.d_YPageStart = 37.0;//根据实际需要可以调整
		this.d_XPixPerMM = 2.8346456692913385826771653543307;
		this.d_YPixPerMM = 2.8764044943820224719101123595506;
		this.d_XAdjustPage = 0.0;				//根据实际需要可以调整X方向的值,防止打印机坏或错位
		this.d_YAdjustPage = 13.90625;	//根据实际需要可以调整Y方向的值,防止打印机坏或错位
		this.d_ActualHeightPerDefault = 97.82*3.0;	//根据实际默认值时,得到实际打印出的高度(用尺量,单位毫米)
		this.d_ActualHeightWillPrint = 148.5;				//根据实际默认值时,得到实际打印出的高度(用尺量,单位毫米)

	/*	Vector Vector_Para1=PrintParameter.getCoverPrintParas();
		i=0;
		String ST_ActualHeightPerDefault 	= (String)Vector_Para1.elementAt(i++);
		String ST_ActualHeightWillPrint  	= (String)Vector_Para1.elementAt(i++);
		String ST_Font_Name              	= (String)Vector_Para1.elementAt(i++);
		String ST_Font_Size              	= (String)Vector_Para1.elementAt(i++);
		String ST_Font_Type              	= (String)Vector_Para1.elementAt(i++);
		String ST_XAdjustPage            	= (String)Vector_Para1.elementAt(i++);
		String ST_XPageStart             	= (String)Vector_Para1.elementAt(i++);
		String ST_XPixPerMM              	= (String)Vector_Para1.elementAt(i++);
		String ST_XPrinterStart          	= (String)Vector_Para1.elementAt(i++);
		String ST_YAdjustPage            	= (String)Vector_Para1.elementAt(i++);
		String ST_YPageStart             	= (String)Vector_Para1.elementAt(i++);
		String ST_YPixPerMM              	= (String)Vector_Para1.elementAt(i++);
		String ST_YPrinterStart          	= (String)Vector_Para1.elementAt(i++);
		
		this.i_XPrinterStart         			= Integer.valueOf(ST_XPrinterStart       .trim()).intValue();
		this.i_YPrinterStart         			= Integer.valueOf(ST_YPrinterStart       .trim()).intValue();
		this.d_XPageStart            			= Float.valueOf(ST_XPageStart            .trim()).doubleValue();//根据实际需要可以调整
		this.d_YPageStart            			= Float.valueOf(ST_YPageStart            .trim()).doubleValue();//根据实际需要可以调整
		this.d_XPixPerMM             			= Float.valueOf(ST_XPixPerMM             .trim()).doubleValue(); 
		this.d_YPixPerMM             			= Float.valueOf(ST_YPixPerMM             .trim()).doubleValue(); 
		this.d_XAdjustPage           			= Float.valueOf(ST_XAdjustPage           .trim()).doubleValue(); //根据实际需要可以调整X方向的值,防止打印机坏或错位
		this.d_YAdjustPage           			= Float.valueOf(ST_YAdjustPage           .trim()).doubleValue(); //根据实际需要可以调整Y方向的值,防止打印机坏或错位
		this.d_ActualHeightPerDefault			= Float.valueOf(ST_ActualHeightPerDefault.trim()).doubleValue(); //根据实际默认值时,得到实际打印出的高度(用尺量,单位毫米)
		this.d_ActualHeightWillPrint 			= Float.valueOf(ST_ActualHeightWillPrint .trim()).doubleValue(); //根据实际默认值时,得到实际打印出的高度(用尺量,单位毫米)
		this.Font_Print										=	new Font(ST_Font_Name.trim(),Integer.valueOf(ST_Font_Type.trim()).intValue(),Integer.valueOf(ST_Font_Size.trim()).intValue());
		*/
		}

/**
	*setFontSize设置字体大小
	*
	*/	
	public void setFontSize(int iSize){
		this.iFontSize = iSize;
		this.Font_Print=new Font(this.ST_FontName,1,this.iFontSize);
		}
	
/**
	*setFontName设置字体名称
	*
	*/	
	public void setFontName(String ST_FontName){
		this.ST_FontName = ST_FontName;
		this.Font_Print=new Font(this.ST_FontName,1,this.iFontSize);
		}

/**
	*setPrintHeight设置打印高度
	*
	*/
	public void setPrintHeight(float f_Height){
		this.d_ActualHeightWillPrint = f_Height;
		}
	
	public void DisplayFonts(){
    GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
    Font allfonts[] = ge.getAllFonts();
    for (int i = 0; i < allfonts.length; i++) 
        if (allfonts[i].canDisplayUpTo(allfonts[i].getName())>0) System.out.println(i+ " is " + allfonts[i]);
		}

/**
	*Function:	setXAdjustPage--------设置打印机并开始打印
	*Parameter：double d_XAdjustPage--用尺量出的值(Vector),用户要调整的宽度位置的绝对偏量值,相对最左上角(左上角为0,0),单位为毫米
	*Return：		
	**/	
	public void setXAdjustPage(double d_XAdjustPage){
		this.d_XAdjustPage=d_XAdjustPage;
		}

/**
	*Function:	setYAdjustPage--------设置打印机并开始打印
	*Parameter：double d_YAdjustPage--用尺量出的值(Vector),用户要调整的高度位置的绝对偏量值,相对最左上角(左上角为0,0),单位为毫米
	*Return：		
	**/	
	public void setYAdjustPage(double d_YAdjustPage){
		this.d_YAdjustPage=d_YAdjustPage;
		}

/**
	*Function:	setPrintData--------设置打印机并开始打印
	*Parameter：Vector V_InvoiceData--从上到下要打印的字符串
	*Return：		
	**/	
	public void setPrintData(Vector V_InvoiceData){
		this.V_InvoiceData=V_InvoiceData;
		}
	
/**
	*Function:	setYPosition--------设置打印机并开始打印
	*Parameter：Vector V_XPosition--用尺量出的所有要打印的页面上元素的宽度的值(Vector),相对最左上角(左上角为0,0),单位为毫米
	*Return：		
	**/	
	public void setXPosition(Vector V_XPosition){
		this.V_XPosition=V_XPosition;
		}

/**
	*Function:	setYPosition--------设置打印机并开始打印
	*Parameter：Vector V_YPosition--用尺量出的所有要打印的页面上元素的高度的值(Vector),相对最左上角(左上角为0,0),单位为毫米
	*Return：		
	**/	
	public void setYPosition(Vector V_YPosition){
		this.V_YPosition=V_YPosition;
		}

/**
	*Function:	setXLine--------设置打印机并开始打印
	*Parameter：Vector V_XLine--用尺量出的所有要打印的页面上元素的宽度的值(Vector),相对最左上角(左上角为0,0),单位为毫米
	*Return：		
	**/	
	public void setLine(Vector V_Line){
		this.V_Line=V_Line;
		}


/**
	*Function:	BeginPrint---设置打印机并开始打印
	*Parameter：Graphics g---显示的图象
	*Return：		
	**/	
	public void BeginPrint(Graphics g){
		int len1,len2,len3;
		
		if ((this.V_InvoiceData==null)||(this.V_XPosition==null)||(this.V_YPosition==null)){
			System.out.println("Error:PrintReport.BeginPrint is null's wrong!");
			return;
		}
		
		len1=this.V_InvoiceData.size();		
		len2=this.V_XPosition.size();
		len3=this.V_YPosition.size();
		if (len1!=len2){
			System.out.println("Error:PrintReport.BeginPrint len1!=len2 is wrong!");
			return;
			}

		if (len2!=len3){
			System.out.println("Error:PrintReport.BeginPrint len2!=len3 is wrong!");
			return;
			}

		if (len1!=len3){
			System.out.println("Error:PrintReport.BeginPrint len1!=len3 is wrong!");
			return;
			}
    
    PageFormat pageFormat=new PageFormat();
		Paper paper1=pageFormat.getPaper();
		Paper paper2=new Paper();
		double d_Height1=paper1.getHeight();
		d_Height1=d_Height1*(d_ActualHeightWillPrint/d_ActualHeightPerDefault);//调整打印的发票的页面的高度
		paper2.setSize(paper1.getWidth(),d_Height1);
		System.out.println("paper2.getWidth()  is "+paper2.getWidth());
		pageFormat.setPaper(paper2);
		PrinterJob printJob1 = PrinterJob.getPrinterJob();		
		printJob1.setPrintable(this,pageFormat);
		printJob1.validatePage(pageFormat);

//down update by zhangguihua 2001-5-28
		try{
			printJob1.print();
			}
		catch(PrinterException e){
			System.out.println("Error:PrintReport.BeginPrint Exception Wrong!");
			e.printStackTrace();
			}
// up  update by zhangguihua 2001-5-28
/*
		if(printJob1.printDialog()){
			try{
				printJob1.print();
				}
			catch(PrinterException e){
				System.out.println("Error:PrintReport.BeginPrint Exception Wrong!");
				e.printStackTrace();
				}
			}
*/
		}

/**
	*Function:	print---打印时日期转换函数
	*Parameter：Date-----日期
	*						flag--标志,用13
	*Return：		String日期的形式:yyyy.mm.dd
	**/
	
	public String DatetoString(Date dateValue,int flag)
	{
		dateValue= new Date(dateValue.getTime());
		String str = "", S_Date = "";
		String S_Year, S_Month, S_Day, S_Hour, S_Minute, S_Second;
		S_Date = dateValue.toGMTString();
		int epos;
		epos = S_Date.indexOf(' ');
		S_Day = S_Date.substring(0, epos);
		if(S_Day.length()<2)
		{
			S_Day = "0" + S_Day;
		}
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Month = S_Date.substring(0, epos);
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Year = S_Date.substring(0, epos);
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Hour = S_Date.substring(0, 2);
		S_Minute	= S_Date.substring(3, 5);
		S_Second	= S_Date.substring(6, 8);
		if(S_Month.toLowerCase().equals("jan"))	 {S_Month = "01";}
		else if(S_Month.toLowerCase().equals("feb")){S_Month = "02";}
		else if(S_Month.toLowerCase().equals("mar")){S_Month = "03";}
		else if(S_Month.toLowerCase().equals("apr")){S_Month = "04";}
		else if(S_Month.toLowerCase().equals("may")){S_Month = "05";}
		else if(S_Month.toLowerCase().equals("jun")){S_Month = "06";}
		else if(S_Month.toLowerCase().equals("jul")){S_Month = "07";}
		else if(S_Month.toLowerCase().equals("aug")){S_Month = "08";}
		else if(S_Month.toLowerCase().equals("sep")){S_Month = "09";}
		else if(S_Month.toLowerCase().equals("oct")){S_Month = "10";}
		else if(S_Month.toLowerCase().equals("nov")){S_Month = "11";}
		else if(S_Month.toLowerCase().equals("dec")){S_Month = "12";}
		switch(flag)
		{
			case 0:
				str = S_Year + "-" + S_Month + "-" + S_Day + " " + S_Hour + ":" + S_Minute + ":" + S_Second;
				break;
			case 1:
				str = S_Year;
				break;
			case 2:
				str = S_Month;
				break;
			case 3:
				str = S_Day;
				break;
			case 4:
				str = S_Hour;
				break;
			case 5:
				str = S_Minute;
				break;
			case 6:
				str = S_Second;
				break;
			case 7:
				str = S_Year + S_Month + S_Day + S_Hour + S_Minute + S_Second;
				break;
			case 8:
				str = S_Year + S_Month + S_Day;
				break;
			case 9:
				str = S_Year + "-" + S_Month + "-" + S_Day;
				break;
			case 10:
				str = S_Hour + S_Minute + S_Second;
				break;
			case 11:
				str = S_Hour + ":" + S_Minute + ":" + S_Second;
				break;
			case 12:
				str = S_Year.substring(2) + "." + S_Month + "." + S_Day + "/" + S_Hour + ":" + S_Minute + ":" + S_Second;
		  case 13:
		    str = S_Year + "." + S_Month + "." + S_Day;
				break;
			default:
				str = S_Year + "-" + S_Month + "-" + S_Day + " " + S_Hour + ":" + S_Minute + ":" + S_Second;
		}
		return str;
	}  
	
/**
	*Function:	print---打印重载的默认Api
	*Parameter：Graphics g-----图象
	*						PageFormat pf--页面格式
	*						int pageIndex--页面的个数
	*Return：		是否成功标志
	**/
	public int print(Graphics g, PageFormat pf,int pageIndex) 
		throws PrinterException{
		if (pageIndex >= 1){
			return Printable.NO_SUCH_PAGE;
			}
		
		int i;
		Float F_XTmp=new Float(0.0);
		Float F_YTmp=new Float(0.0);
		Float F_StartXTmp=new Float(0.0);
		Float F_EndXTmp=new Float(0.0);
		Float F_StartYTmp=new Float(0.0);
		Float F_EndYTmp=new Float(0.0);
		double d_StartXTmp,d_EndXTmp,d_StartYTmp,d_EndYTmp,d_XTmp,d_YTmp;

		g.translate((int) pf.getImageableX(),(int) pf.getImageableY());
		Graphics2D g2d = (Graphics2D) g;
		//g.setFont(this.Font_Print);

//down update by zhangguihua 2001-5-28
		//this.Font_Print=g.getFont();
		this.Font_Print = new Font(this.Font_Print.getFontName(),1,10);
		System.out.println("this.Font_Print.getFontName() is "+this.Font_Print.getFontName());
		g2d.setFont(this.Font_Print);
//up   update by zhangguihua 2001-5-28

		for (i=0;i<V_Line.size();i++){
      LineObj LineObj_Tmp=new LineObj();
			LineObj_Tmp=(LineObj)V_Line.elementAt(i);
			
			F_StartXTmp=(Float)LineObj_Tmp.getStartXPosition();
			d_StartXTmp=F_StartXTmp.doubleValue();
			d_StartXTmp=(d_StartXTmp-this.d_XPageStart+this.d_XAdjustPage)*this.d_XPixPerMM;
			F_StartXTmp=new Float(d_StartXTmp);

			F_EndXTmp=(Float)LineObj_Tmp.getEndXPosition();
			d_EndXTmp=F_EndXTmp.doubleValue();
			d_EndXTmp=(d_EndXTmp-this.d_XPageStart+this.d_XAdjustPage)*this.d_XPixPerMM;
			F_EndXTmp=new Float(d_EndXTmp);

			F_StartYTmp=(Float)LineObj_Tmp.getStartYPosition();
			d_StartYTmp=F_StartYTmp.doubleValue();
			d_StartYTmp=(d_StartYTmp-this.d_YPageStart+this.d_YAdjustPage)*this.d_YPixPerMM;
			F_StartYTmp=new Float(d_StartYTmp);

			F_EndYTmp=(Float)LineObj_Tmp.getEndYPosition();
			d_EndYTmp=F_EndYTmp.doubleValue();
			d_EndYTmp=(d_EndYTmp-this.d_YPageStart+this.d_YAdjustPage)*this.d_YPixPerMM;
			F_EndYTmp=new Float(d_EndYTmp);		
			
			int i_StartXPos = F_StartXTmp.intValue() + this.i_XPrinterStart;
			int i_EndXPos = F_EndXTmp.intValue() + this.i_XPrinterStart;
			int i_StartYPos = F_StartYTmp.intValue() + this.i_YPrinterStart;
			int i_EndYPos = F_EndYTmp.intValue() + this.i_YPrinterStart;
			
			g2d.drawLine(i_StartXPos,i_StartYPos,i_EndXPos,i_EndYPos);
		}
		
		for (i=0;i<V_InvoiceData.size();i++){
			F_XTmp=(Float)V_XPosition.elementAt(i);
			d_XTmp=F_XTmp.doubleValue();
			d_XTmp=(d_XTmp-this.d_XPageStart+this.d_XAdjustPage)*this.d_XPixPerMM;
			F_XTmp=new Float(d_XTmp);

			F_YTmp=(Float)V_YPosition.elementAt(i);
			d_YTmp=F_YTmp.doubleValue();
			d_YTmp=(d_YTmp-this.d_YPageStart+this.d_YAdjustPage)*this.d_YPixPerMM;
			F_YTmp=new Float(d_YTmp);
			
			int i_XPos = F_XTmp.intValue() + this.i_XPrinterStart;
			int i_YPos = F_YTmp.intValue() + this.i_YPrinterStart;
			g2d.drawString((String)this.V_InvoiceData.elementAt(i),i_XPos,i_YPos);
			//g2d.drawString(this.Font_Print.getFontName(),i_XPos,i_YPos);
		}

		return Printable.PAGE_EXISTS;
		}

	public void DebugSet(){
		DebugSetPrintData();
		DebugSetXPosition();
		DebugSetYPosition();
		}
	
	public void DebugSetPrintData(){
		String[] ST_Data={
			"13809885588                   ",   //电话                       
			"2001                          ",   //年                         
			"4                             ",   //月                         
			"16                            ",   //日                         
			"2001-04                       ",   //计费期限                   
			"                              ",   //公司帐号                   
			"                              ",   //公司开户银行               
			"壹仟壹佰零拾零元              ",   //金额(大写)                 
			"￥1,100.00                    ",   //金额(小写)                 
			"518001                        ",   //用户邮政编码               
			"深圳市嘉宾路4051号金威大厦14楼",   //用户地址1                  
			"深圳信息技术有限公司          ",   //用户地址2                  
			"测试用户                      ",   //用户姓名                   
			"46547788                      ",   //用户帐号                   
			"招商银行                      ",   //用户开户银行                                     
			"500.00                        ",   //本地呼叫 || 国内长途       
			"0.00                          ",   //本地呼叫 || 国际长途       
			"0.00                          ",   //本地呼叫 || 移动话费       
			"50.00                         ",   //本地呼叫 || 月租费         
			"550.00                        ",   //本地呼叫 || 总计           
			"400.00                        ",   //省内漫游 || 国内长途       
			"0.00                          ",   //省内漫游 || 国际长途       
			"0.00                          ",   //省内漫游 || 移动话费       
			"0.00                          ",   //省内漫游 || 月租费         
			"400.00                        ",   //省内漫游 || 总计           
			"100.00                        ",   //省外漫游 || 国内长途       
			"0.00                          ",   //省外漫游 || 国际长途       
			"50.00                         ",   //省外漫游 || 移动话费       
			"0.00                          ",   //省外漫游 || 月租费         
			"150.00                        ",   //省外漫游 || 总计           
			"0.00                          ",   //国际漫游 || 国内长途       
			"0.00                          ",   //国际漫游 || 国际长途       
			"0.00                          ",   //国际漫游 || 移动话费       
			"0.00                          ",   //国际漫游 || 月租费         
			"0.00                          ",   //国际漫游 || 总计           
			"0.00                          ",   //其它                       
			"壹仟壹佰零拾零元              ",   //应付总额-->人民币(大写)
			"￥1,100.00                    ",   //应付总额-->人民币(小写)
			"这是测试打印时的假数据!       "	  //备注
			};
		for (int i=0;i<ST_Data.length;i++)	this.V_InvoiceData.add(ST_Data[i]);
		}

	private void DebugSetYPosition(){
		double[] d_YPos={//毫米
			41.0,  		//电话
			41.0,  		//年
			41.0,  		//月
			41.0,  		//日
			41.0,  		//计费期限
			47.0,  		//公司帐号
			47.0,   	//公司开户银行
			53.0,  		//金额(大写)
			53.0,  		//金额(小写)
			61.5,  		//用户邮政编码
			72.0,  		//用户地址1
			76.5,  		//用户地址2
			81.5, 		//用户姓名
			91.0,  		//用户帐号
			91.0,  		//用户开户银行
			105.5,  	//本地呼叫 || 国内长途
			105.5,  	//本地呼叫 || 国际长途
			105.5,  	//本地呼叫 || 移动话费
			105.5,  	//本地呼叫 || 月租费
			105.5,  	//本地呼叫 || 总计
			111.5,  	//省内漫游 || 国内长途
			111.5,  	//省内漫游 || 国际长途
			111.5,  	//省内漫游 || 移动话费
			111.5,  	//省内漫游 || 月租费
			111.5,  	//省内漫游 || 总计
			117.5,  	//省外漫游 || 国内长途
			117.5,  	//省外漫游 || 国际长途
			117.5,  	//省外漫游 || 移动话费
			117.5,  	//省外漫游 || 月租费
			117.5,  	//省外漫游 || 总计
			123.5,  	//国际漫游 || 国内长途
			123.5,  	//国际漫游 || 国际长途
			123.5,  	//国际漫游 || 移动话费
			123.5,  	//国际漫游 || 月租费
			123.5,  	//国际漫游 || 总计
			129.5,  	//其它
			135.5,  	//应付总额-->人民币(大写)
			135.5,  	//应付总额-->人民币(小写)
			141.5	  	//备注
			};
		for (int i=0;i<d_YPos.length;i++)	this.V_YPosition.add(new Float(d_YPos[i]));
		}

	private void DebugSetXPosition(){
		double[] d_XPos={//毫米
			29.0,  		//电话
			54.0,  		//年
			72.0,  		//月
			92.0,  		//日
			136,  		//计费期限
			87.0,  		//公司帐号
			150,  		//公司开户银行
			82.0,  		//金额(大写)
			164,  		//金额(小写)
			82.0,  		//用户邮政编码
			82.0,  		//用户地址1
			82.0,  		//用户地址2
			82.0,  		//用户姓名
			82.0,  		//用户帐号
			146,  		//用户开户银行
			54.0,  		//本地呼叫 || 国内长途
			77.0,  		//本地呼叫 || 国际长途
			100,  		//本地呼叫 || 移动话费
			123,  		//本地呼叫 || 月租费
			146,  		//本地呼叫 || 总计
			54.0,  		//省内漫游 || 国内长途
			77.0,  		//省内漫游 || 国际长途
			100,  		//省内漫游 || 移动话费
			123,  		//省内漫游 || 月租费
			146,  		//省内漫游 || 总计
			54.0,  		//省外漫游 || 国内长途
			77.0,  		//省外漫游 || 国际长途
			100,  		//省外漫游 || 移动话费
			123,  		//省外漫游 || 月租费
			146,  		//省外漫游 || 总计
			54.0,  		//国际漫游 || 国内长途
			77.0,  		//国际漫游 || 国际长途
			100,  		//国际漫游 || 移动话费
			123,  		//国际漫游 || 月租费
			146,  		//国际漫游 || 总计
			54.0,  		//其它
			68.0,  		//应付总额-->人民币(大写)
			146,  		//应付总额-->人民币(小写)
			30.0   		//备注
			};
		for (int i=0;i<d_XPos.length;i++)	this.V_XPosition.add(new Float(d_XPos[i]));
		}


}
