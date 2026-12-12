/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _UTILITY_H
#define _UTILITY_H

/*****************************************************
       工具类
*****************************************************/
class CVarHouse;
class ServiceKey;
class UTIL{
public:
//字符串类帮助方法
    static int    getArraySize(String name);                      //name = "a[128]",return 128.
                                                                  //       "a",     return 1.
 								  //       "a[]",   return -1.表示不确定大下！可能很大。
 								  
    static int    getArrayIndex(String name);                     //name = "a[128]",return 128.    								 
 								  //name = "a",     return 0
 								  //name = "a[]",   return 0;
 								  //name = "a[ ]",  return 0;
 								  //name = "a[0]",  return 0;
 								  
    static String getArrayBaseName(String name);                  //name = "a[128]",return "a" 
                                                                  //       "a"     ,return "a"

                                                                           
    static Bool   searchArrayVarName(String name);                //name = "a[@b]",if @b exist,return true.  
/*    
    static String replaceArrayIndex(String name,CVarHouse* pVars);//name = "a[@b]",return "a[123]"
                                                                  //        else   return ""
*/
    static Bool   replaceArrayIndex(CVarHouse* pVars,String &src, String &dest);
                                                                
    static String getArrayIndexVarName(String name);              //name = "a[@b]",return "b".
     								  //        else   return ""
    static Bool   convertNormal(CVarHouse* pVars, String &src, String &dest);     								  
    
    static int    parseMsg(String &Msg,char chSep,String result[]);    
    
    static Bool   isMatchKey(String &Msg,ServiceKey &key);        //判断一条消息是否符合一个ServiceKey
 
    static void   encode(char *dst, const char *src, int srclen); 
    static void   decode(char *dst, const char *src, int srclen);   
      
    static String ltrim(String &s);                               //左边去空格
    static String rtrim(String &s);                               //右边去空格
    static String alltrim(String &s);                             //两边去空格
    static String lowerSQLString(String &s);                      //把sql语句中除变量外的东西字符小写
    static String upperSQLString(String &s);                      //把sql语句中除变量外的东西字符小写
    
    
    static int  getInputVarList(String &exp, String result[]);    //取出一条SQL语句中的变量表达式.
    static int  getOutputVarList(String &exp, String result[]);   //取出一条SQL语句中的变量表达式.
    static int  removeSelectVar(String &exp,String removeList[],int size);  //去掉select ... from间的变量. 
    
//时间函数
    static int  getCurYear();
    static int  getCurMonth();
    static int  getCurDay();     	
    static int  getCurHour();
    static int  getCurMinute();
    static int  getCurSecond();
    static Date getCurDate();

//UNIX系统调用方法.

    static Bool  lock_pid();                 //当然系统是否正在运行.  
    static int   makedir(char* path);    

    static void  daemon();
    
    static int   pri_atoi(const char *p);

	//static unsigned int   seqmaker();
    //static unsigned int   seqmaker(unsigned int svcid, unsigned int smpid, unsigned int random);
    static unsigned int  UTIL::seqmaker(unsigned int highbit,unsigned int random);

    static unsigned int   seq;        	
};

#endif

