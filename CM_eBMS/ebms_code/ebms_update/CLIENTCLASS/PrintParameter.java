/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.io.*;
import java.io.InputStream;
import java.util.*;
//import javax.servlet.*;
//import javax.servlet.http.*;
import java.net.URL;
import java.net.MalformedURLException;
//import client.cm.ebms.cmc.share.StringSplit;

//package	client.cm.ebms.cmc.share;

public class PrintParameter	{
  private final static String[] ST_CoverPrintValue = {
    "dialog.plain                      ",
    "0                                 ",
    "10                                ",
    "0                                 ",
    "8                                 ",
    "16.2                              ",
    "37.0                              ",
    "2.8346456692913385826771653543307 ",
    "2.8764044943820224719101123595506 ",
    "0.0                               ",
    "13.90625                          ",
    "293.46                            ",
    "148.5                             "
    };

  private final  static String[] ST_Title   =     {
    "Font_Name             ",
    "Font_Type             ",
    "Font_Size             ",
    "XPrinterStart         ",
    "YPrinterStart         ",
    "XPageStart            ",
    "YPageStart            ",
    "XPixPerMM             ",
    "YPixPerMM             ",
    "XAdjustPage           ",
    "YAdjustPage           ",
    "ActualHeightPerDefault",
    "ActualHeightWillPrint "
    };                      

	public PrintParameter(){ 
		}											 

	public static Vector	getCoverPrintParas(){
		String str="";
		int	i,j;
		boolean b_Find=false;
		Vector Vector_Para=new Vector();
		String ST_FilePro="r"; 
		String ST_FileName="c:"	+	System.getProperty("file.separator") + System.getProperty("file.separator")	+	"cm.ebms.cmc"	+	System.getProperty("file.separator")	+	System.getProperty("file.separator") + "printer.ini";
		try{
			RandomAccessFile RandomAccessFile_File=null;
			File File_Name=new File(ST_FileName);
			for	(i=0;i<ST_Title.length;i++){
				str=ST_Title[i] + "=" + ST_CoverPrintValue[i]+"\r\n";
				Vector_Para.add(str);
				}
			if (!File_Name.exists()) {
				System.out.println("File "+ST_FileName+"不存在！");
				ST_FilePro="rw";
				RandomAccessFile_File=new	RandomAccessFile(File_Name,ST_FilePro);
				str="<print>\r\n";
				RandomAccessFile_File.writeBytes(str);
				for	(i=0;i<ST_Title.length;i++){
					str=ST_Title[i] + "=" + ST_CoverPrintValue[i]+"\r\n";
					RandomAccessFile_File.writeBytes(str);
					//RandomAccessFile_File.writeUTF(str);
					}
				str="</print>\r\n";
				RandomAccessFile_File.writeBytes(str);
				RandomAccessFile_File.close();
				return Sort(Vector_Para);
				}
			RandomAccessFile_File=new	RandomAccessFile(File_Name,ST_FilePro);
			b_Find=false;
			str="";	
			while	((str!=null)&&(!b_Find)){//是否以<print>开头
				b_Find = str.toLowerCase().equals("<print>");
				if (!b_Find) str = RandomAccessFile_File.readLine();
				}
			if (!b_Find){
				System.out.println("文件" + ST_FileName + "的格式<print>不存在！");
				RandomAccessFile_File.close();
				return Sort(Vector_Para);
				}
			b_Find=false;
			str="";
			while	((str!=null)&&(!b_Find)){//是否以</print>继续
				b_Find =str.toLowerCase().equals("</print>");
				if (!b_Find) str = RandomAccessFile_File.readLine();
				}
			if (!b_Find){
				System.out.println("文件" + ST_FileName + "的格式</print>不存在！");
				RandomAccessFile_File.close();
				return Sort(Vector_Para);
				}
			RandomAccessFile_File.seek(0L);
			b_Find=false;
			str="";//重先定位到print位置上
			while	((str!=null)&&(!b_Find)) {
				b_Find=str.toLowerCase().equals("<print>");
				if (!b_Find) str = RandomAccessFile_File.readLine();
				}
			Vector_Para=new Vector();
			b_Find=false;
			str = "";
			while	((str!=null)&&(!b_Find)){
				str = RandomAccessFile_File.readLine();
				b_Find=str.toLowerCase().equals("</print>");//</print>结束
				if (b_Find) continue;
				for (i=0;i<ST_Title.length;i++){
					if (-1!=str.toLowerCase().trim().indexOf(ST_Title[i].toLowerCase().trim())){
						Vector_Para.add(str);
						break;
						}
					}
				}
			RandomAccessFile_File.close();
			for (i=0;i<ST_Title.length;i++){
				str=ST_Title[i].toLowerCase();
				for (j=0;j<Vector_Para.size();j++){
					String ST_Temp2=(String)Vector_Para.elementAt(j);
					ST_Temp2=ST_Temp2.toLowerCase();
					b_Find=(-1!=ST_Temp2.indexOf(str));
					if (b_Find) break;
					}
				if (!b_Find){
					str=ST_Title[i]+"="+ST_CoverPrintValue[i];
					Vector_Para.add(str);
					}
				}
			return Sort(Vector_Para);
			}										 
		catch	(IOException e){ 
			System.out.println(e.toString());
			return null;
			}										 
		catch	(Exception e){	 
			System.out.println(e.toString());
			return null;
			}										 
		}

	private static Vector Sort(Vector Vector_Para){
		Vector Vector_Para1=new Vector();
		Object[] Objs =Vector_Para.toArray();
		Arrays.sort(Objs);
		StringSplit StringSplit_Tmp1=new StringSplit();
		for (int i = 0;i < Objs.length; i++){
			StringSplit_Tmp1.ResetString((String)Objs[i],"=");
			String[] St_ArrayTmp1=StringSplit_Tmp1.toArray();
			Vector_Para1.add(St_ArrayTmp1[1]);
			}
		return Vector_Para1;
		}
	/*
	public static	void main(String args[]){
		PrintParameter PrintParameter_Tmp1=new PrintParameter();
		Vector Vector_Tmp1=PrintParameter_Tmp1.getCoverPrintParas();
		System.out.println("Vector_Tmp1.size() is"+Vector_Tmp1.size());
		for (int i=0;i<Vector_Tmp1.size();i++)
			System.out.println("i is"+(String)Vector_Tmp1.elementAt(i));
												 
//			Properties Properties_V2=System.getProperties();
//			Enumeration	Enumeration_T1=Properties_V2.propertyNames();
//			while	(Enumeration_T1.hasMoreElements()){
//				String ST_Tmp1=(String)Enumeration_T1.nextElement();
//				System.out.println("ST_Tmp1	is "+ST_Tmp1);
//				System.out.println(System.getProperty(ST_Tmp1));
				}									 
		}											 
*/
	}												 
