/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Short Middleware
 *     Code: zst.     Date: 2002-06-27.
 *     Note
 *         Modify:
 *
 *****************************************************************/
#include "../include/inc.h"
#include "../include/If.h"

/**
* 逻辑操作符
*/

String CIf::op[] = {">=", "==", "<=", "!=", "<", ">"};

/*************************************************
  IF元素
**************************************************/
void CIf::debug()
{
    cout <<"条件判断SME：CIf(ID:" << getID() << ")" << endl;
    cout <<"\t--条件表达式:" << m_strCondition << endl;   
    cout <<"----------" << endl;
}
/*构造函数*/
CIf::CIf() {
    m_strCondition = "";
    m_nSplitter = " ";
}


CIf::CIf(SMEID smeid, CVarHouse* pVars) : CSME(SME_IF, smeid) {
    m_strCondition = "";
    m_nSplitter = " ";
    m_pVars = pVars;
}

/*析构函数*/

CIf::~CIf() {
    //LOG("~CIf()");
}

int CIf::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[3];
    REGEVT(0, "onTrue", 0);
    REGEVT(1, "onFalse", 1);
    REGEVT(2, "onError", 2);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}

/*设置条件表达式*/

void CIf::setCondition(String condition) {
    m_strCondition = condition;
}

/*处理判断的方法：真-1、假-2、其他错误-3*/

EVENT CIf::toDo() {
    SMELOG("-->条件判断SME");
    //the expression such as : @a op @b can be effectively
    //handled with, as for complex ex, the machine
    //throw an error exception.
    //op : > >= == < <=
    if (m_strCondition == "" )
        return ON_IFERROR;

    String sLeft, sRight, sOp;
    String sin(m_strCondition); // = " @left <   @right ";

    int pos = sizeof(op);
    for (int i = 0;i < L_OP_MAX ;i++) {
        pos = sin.find(op[i]);
        if (pos != -1) {
            sLeft	= sin.substr(0, pos);
            sOp	= op[i];
            sRight	= sin.substr(pos + sOp.length(),
                                sin.length() - pos - sOp.length());
#ifdef _DEBUG
            printf("B%d%sE\n", pos, (char*)sin.c_str());
            printf("B%sE\n", (char*)sLeft.c_str());
            printf("B%sE\n", (char*)sOp.c_str());
            printf("B%sE\n", (char*)sRight.c_str());
#endif 
            return GetLogicValue(sLeft, sOp, sRight);
        }
    }

    return ON_IFERROR;
}

/*截去分界符*/

bool CIf::OmitSplitter(string& sin) //,string sSplitter)
{

    int pos;
    //left
    pos = sin.find_first_not_of(m_nSplitter, 0);
    if (pos == -1)
        return false;
    sin = sin.substr(pos , sin.length() - pos);

    //right
    pos = sin.find_first_of(m_nSplitter, 0);
    sin = sin.substr(0, pos);

    return true;
}

/*查找、替换变量、数组、常数等*/

VARJUDGE CIf::JudgeAndGetPureDataOfCVS(
    string &sin,
    string &sReturn) {
    if (sin.find("@", 0) != -1) {
        //		sin = sin.substr(1,sin.length() - 1);
        if (GetAskVarName(sin)) {
            sReturn = sin;
            return Var_Variable;
        } else
            return Var_Error;
    } else if (sin.find("'", 0) != -1) {
        sin = sin.substr(1, sin.length() - 1);
        int pos;
        if ((pos = sin.find("'", 0)) == -1)
            return Var_Error;
        sin = sin.substr(0, pos);
        sReturn = sin;
        return Var_Constant_String;
    }

    int p1 = sin.find_first_of("[");
    int p2 = sin.find_last_of("]");

    if (p1 != p2 && p1 != -1 && p2 != -1) {
        sReturn = "@" + sin;
        if (GetAskVarName(sReturn)) {
            //	sReturn = sin;
            return Var_Variable;
        } else
            return Var_Error;

    }

    sReturn = sin;
    return Var_Constant_Common;
};

/*字符串比较*/

EVENT CIf::XXYYJudge_String(String sVarLeft, String op, String sVarRight) {
    if (op == ">") {
        if (sVarLeft > sVarRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == ">=") {
        if (sVarLeft >= sVarRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "==") {
        if (sVarLeft == sVarRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "!=") {
        if (sVarLeft != sVarRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "<=") {
        if (sVarLeft <= sVarRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "<") {
        if (sVarLeft < sVarRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    return ON_IFERROR;
}

/*日期比较*/

EVENT CIf::XXYYJudge_Date(String sVarLeft, String op, String sVarRight) {
    CDate dateLeft((char*)sVarLeft.c_str());
    CDate dateRight((char*)sVarRight.c_str());


    if (op == ">") {
        if (dateLeft > dateRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == ">=") {
        if (dateLeft >= dateRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "==") {
        if (dateLeft == dateRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "!=") {
        if (dateLeft != dateRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "<=") {
        if (dateLeft <= dateRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "<") {
        if (dateLeft < dateRight)
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    return ON_IFERROR;
}

/*整数、浮点数比较*/

EVENT CIf::XXYYJudge_IntFloat(
    void* f1(char*), void* f2(char*),
    String sVarLeft, String op, String sVarRight) {

    char *cLeft = (char*)sVarLeft.c_str();
    char *cRight = (char*)sVarRight.c_str();
    if (op == ">") {
        if (f1(cLeft) > f2(cRight))
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == ">=") {
        if (f1(cLeft) >= f2(cRight))
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "==") {
        if (f1(cLeft) == f2(cRight))
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "!=") {
        if (f1(cLeft) != f2(cRight))
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "<=") {
        if (f1(cLeft) <= f2(cRight))
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    if (op == "<") {
        if (f1(cLeft) < f2(cRight))
            return ON_TRUE;
        else
            return ON_FALSE;
    }
    return ON_IFERROR;
}

/*在变量仓库查询该变量是否存在*/

bool CIf::GetAskVarName(String& sAskVarName) {
    string sTest(sAskVarName);
    if (sTest.length() > 0)
        sTest = sTest.substr(1, sTest.length() - 1);
    else
        sTest = sTest;

    //	sAskVarName = sTest;
    VARTYPE type;
    if (m_pVars->isExist(sTest, type))
        return true;
    else
        return false;
}

/*变量的数值替换*/

String CIf::GetAskVarValue(String sAskVarName, VARTYPE& xmlType) {
    String sReturn("找不到变量值!无法替换变量");

#undef MAX_CHAR_LEN
#define MAX_CHAR_LEN 128

    string sTest(sAskVarName);
    if (sTest.length() > 0)
        sTest = sTest.substr(1, sTest.length() - 1);
    else
        sTest = sTest;

    //	xmlType  = m_pVars->GetVarType(sTest);
    if (!m_pVars->isExist(sTest, xmlType))
        return sReturn;

    switch (xmlType) {
        case XMLINT: {
                char* cTemp = new char[MAX_CHAR_LEN];
                memset(cTemp, 0, MAX_CHAR_LEN);
                int rtn;
                m_pVars->getVar(sTest, rtn);
                sprintf(cTemp, "%d", rtn);
                sReturn = cTemp;
                delete [] cTemp;
            }
            return sReturn;
        case	XMLFLOAT: {
                char* cTemp = new char[MAX_CHAR_LEN];
                memset(cTemp, 0, MAX_CHAR_LEN);
                float rtn;
                m_pVars->getVar(sTest, rtn);
                sprintf(cTemp, "%f", rtn);
                sReturn = cTemp;
                delete [] cTemp;
            }
            return sReturn;
        case	XMLSTRING: {
                m_pVars->getVar(sTest, sReturn);
                return sReturn;
            }
        case	XMLDATE:
            ////注意：需要修改
            {
                Date rtn;
                m_pVars->getVar(sTest, rtn);
                rtn.GetDate(sReturn);
                return sReturn;
            }
        case	XMLBOOL:
            ////注意：是否为下面的定义
            Bool rtn;
            m_pVars->getVar(sTest, rtn);
            if (rtn)
                sReturn = "TRUE";
            else
                sReturn = "FALSE";
            return sReturn;
	default:
		break;
    }
    return sReturn;
}

/*变量的数值替换*/

bool CIf::GetAskVarValue(string sAskVarName, string& sReturn) {

#define MAX_CHAR_LEN 128

    string sTest(sAskVarName);

#ifdef _DEBUG
    printf("变量名为%s\n", sTest.c_str());
#endif

    if (sTest.length() > 0)
        sTest = sTest.substr(1, sTest.length() - 1);
    else
        sTest = sTest;

    VARTYPE xmlType;

    m_pVars->isExist(sTest, xmlType);

#ifdef _DEBUG
    printf("Ask var Name is : %s Not fail\n", sTest.c_str());
#endif

    switch (xmlType) {
        case XMLINT: {
                char* cTemp = new char[MAX_CHAR_LEN];
                memset(cTemp, 0, MAX_CHAR_LEN);
                int rtn;
                m_pVars->getVar(sTest, rtn);
                sprintf(cTemp, "%d", rtn);
                sReturn = cTemp;
                delete [] cTemp;
            }
            return true;
        case	XMLFLOAT: {
                char* cTemp = new char[MAX_CHAR_LEN];
                memset(cTemp, 0, MAX_CHAR_LEN);
                float rtn;
                m_pVars->getVar(sTest, rtn);
                sprintf(cTemp, "%f", rtn);
                sReturn = cTemp;
                delete [] cTemp;
            }
            return true;
        case	XMLSTRING: {
                m_pVars->getVar(sTest, sReturn);
                return true;
            }
        case	XMLDATE:
            ////注意：需要修改
            {
                char* cTemp = new char[MAX_CHAR_LEN];

                CDate rtn;
                m_pVars->getVar(sTest, rtn);

                char pDate[15];
                rtn.GetDate(pDate);

                memset(cTemp, 0, MAX_CHAR_LEN);
                memcpy(cTemp, pDate, 4);
                sReturn = cTemp ;
                //	sReturn = sReturn + "-";


                memset(cTemp, 0, MAX_CHAR_LEN);
                memcpy(cTemp, &pDate[4], 2);
                sReturn = sReturn + cTemp; // + "-";

                memset(cTemp, 0, MAX_CHAR_LEN);
                memcpy(cTemp, &pDate[6], 2);
                sReturn = sReturn + cTemp ; //+ " ";

                memset(cTemp, 0, MAX_CHAR_LEN);
                memcpy(cTemp, &pDate[8], 2);
                sReturn = sReturn + cTemp ; //+ ":";

                memset(cTemp, 0, MAX_CHAR_LEN);
                memcpy(cTemp, &pDate[10], 2);
                sReturn = sReturn + cTemp ; //+ ":";

                memset(cTemp, 0, MAX_CHAR_LEN);
                memcpy(cTemp, &pDate[12], 2);
                sReturn = sReturn + cTemp;

                delete [] cTemp;
                return true;

            }
        case	XMLBOOL:
            ////注意：是否为下面的定义
            Bool rtn;
            m_pVars->getVar(sTest, rtn);
            if (rtn)
                sReturn = "TRUE";
            else
                sReturn = "FALSE";
            return true;
	default:
		return false;
    }
    return false;
}

/*逻辑判断的主程序*/

EVENT CIf::GetLogicValue(String sLeft, String sOp, String sRight) {
    //bool bResult = false;
    string sValLeft, sValRight; //var name,const value
    string sVarLeft, sVarRight; //var value

    OmitSplitter(sLeft); //,m_nSplitter);
    OmitSplitter(sOp); //,sSplitter);
    OmitSplitter(sRight); //,sSplitter);

    VARJUDGE varLeft, varRight;
    VARTYPE	xmlLeft, xmlRight;

#define FUNC_TYPE  (void * (*)(char*))

    varLeft = JudgeAndGetPureDataOfCVS(sLeft , sValLeft);
    switch (varLeft) {
        case Var_Variable:
            //
            GetVarName(sValLeft, sValLeft);

            sVarLeft = GetAskVarValue(sValLeft, xmlLeft);

            if (xmlLeft == XMLINT) {
                //Begin:Left int
                varRight = JudgeAndGetPureDataOfCVS(
                               sRight, //in
                               sValRight); //out
                switch (varRight) {
                    case Var_Variable:
                        //
                        GetVarName(sValRight, sValRight);
                        sVarRight = GetAskVarValue(sValRight, xmlRight);
                        switch (xmlRight) {
                            case XMLINT:
                                return XXYYJudge_IntFloat(
                                           FUNC_TYPE&atoi,
                                           FUNC_TYPE&atoi,
                                           sVarLeft, sOp, sVarRight);
                            case XMLFLOAT:
                                return XXYYJudge_IntFloat(
                                           FUNC_TYPE&atoi,
                                           FUNC_TYPE&atof,
                                           sVarLeft, sOp, sVarRight);

                            case XMLSTRING:
                            case XMLDATE:
                            case XMLBOOL:
			default:
                                return ON_IFERROR;
                        }
                    case Var_Constant_Common:
                        sVarRight = sValRight;
                        if (atof(sValRight.c_str()) - atoi(sValRight.c_str()) > 0)
                            return XXYYJudge_IntFloat(
                                       FUNC_TYPE&atoi,
                                       FUNC_TYPE&atof,
                                       sVarLeft, sOp, sVarRight);

                        else
                            return XXYYJudge_IntFloat(
                                       FUNC_TYPE&atoi,
                                       FUNC_TYPE&atoi,
                                       sVarLeft, sOp, sVarRight);

                    case Var_Constant_String:
			default:
                        return ON_IFERROR;
                }
            }
            //End:Left int

            //Begin:Left float

            if (xmlLeft == XMLFLOAT) {
                varRight = JudgeAndGetPureDataOfCVS(
                               sRight, //in
                               sValRight); //out
                switch (varRight) {
                    case Var_Variable:
                        //
                        GetVarName(sValRight, sValRight);
                        sVarRight = GetAskVarValue(sValRight, xmlRight);
                        switch (xmlRight) {
                            case XMLINT:
                                return XXYYJudge_IntFloat(
                                           FUNC_TYPE&atof,
                                           FUNC_TYPE&atoi,
                                           sVarLeft, sOp, sVarRight);

                            case XMLFLOAT:
                                return XXYYJudge_IntFloat(
                                           FUNC_TYPE&atof,
                                           FUNC_TYPE&atof,
                                           sVarLeft, sOp, sVarRight);
                            case XMLSTRING:
                            case XMLDATE:
                            case XMLBOOL:
				default:
                                return ON_IFERROR;
                        }
                    case Var_Constant_Common:
                        sVarRight = sValRight;
                        if (atof(sValRight.c_str()) - atoi(sValRight.c_str()) > 0)
                            return XXYYJudge_IntFloat(
                                       FUNC_TYPE&atof,
                                       FUNC_TYPE&atof,
                                       sVarLeft, sOp, sVarRight);
                        else
                            return XXYYJudge_IntFloat(
                                       FUNC_TYPE&atof,
                                       FUNC_TYPE&atoi,
                                       sVarLeft, sOp, sVarRight);

                    case Var_Constant_String:
			default:
                        return ON_IFERROR;
                }
            }
            //end:Left float
            //Begin:Left string

            if (xmlLeft == XMLSTRING) {
                varRight = JudgeAndGetPureDataOfCVS(
                               sRight, //in
                               sValRight); //out

                switch (varRight) {
                    case Var_Variable:
                        //
                        GetVarName(sValRight, sValRight);
                        sVarRight = GetAskVarValue(sValRight, xmlRight);
                        switch (xmlRight) {
                            case XMLINT:
                            case XMLFLOAT:
                            case XMLDATE:
                            case XMLBOOL:
                                return ON_IFERROR;
                            case XMLSTRING:
                                return XXYYJudge_String(
                                           sVarLeft, sOp, sVarRight);
				default:
					return ON_IFERROR;
                        }
                    case Var_Constant_Common:
                        return ON_IFERROR;
                    case Var_Constant_String:
                        sVarRight = sValRight;
                        return XXYYJudge_String(
                                   sVarLeft, sOp, sVarRight);
			default:
				return ON_IFERROR;
                }
            }


            //end:Left string
            if (xmlLeft == XMLDATE) {
                varRight = JudgeAndGetPureDataOfCVS(
                               sRight, //in
                               sValRight); //out

                switch (varRight) {
                    case Var_Variable:
                        //
                        GetVarName(sValRight, sValRight);
                        sVarRight = GetAskVarValue(sValRight, xmlRight);
                        switch (xmlRight) {
                            case XMLINT:
                            case XMLFLOAT:
                            case XMLSTRING:
                            case XMLBOOL:
                                return ON_IFERROR;
                            case XMLDATE:
                                return XXYYJudge_Date(
                                           sVarLeft, sOp, sVarRight);
			default:
				return ON_IFERROR;
                        }
                    case Var_Constant_Common: {
                            varRight = JudgeAndGetPureDataOfCVS(sRight , sValRight);
                            sVarRight = sValRight;
                            if (sValRight.length() == 14)
                                return XXYYJudge_Date(
                                           sVarLeft, sOp, sVarRight);
                            else
                                return ON_IFERROR; //########
                        }
                    case Var_Constant_String:
			default:
                        return ON_IFERROR;
                        //sVarRight = sValRight;
                        //return XXYYJudge_String(
                        //		sVarLeft,sOp,sVarRight);
                }
            }
            break;
        case Var_Constant_Common:
            sVarLeft = sValLeft;
            //#######日期#######
            if (IsDateConst(sVarLeft)) // && sValRight.length() == 14)
            {
                varRight = JudgeAndGetPureDataOfCVS(sRight , sValRight);

                //if(sValRight.length() == 14)
                //right is of date type too.

                if (IsDateConst(sValRight)) {
                    sVarRight = sValRight;
                    return XXYYJudge_Date(
                               sVarLeft, sOp, sValRight);
                } else {
                    //				varRight = JudgeAndGetPureDataOfCVS(
                    //				sRight,//in
                    //				sValRight);//out
                    GetVarName(sValRight, sValRight);
                    sVarRight = GetAskVarValue(sValRight, xmlRight);

                    if (xmlRight == XMLDATE)
                        return XXYYJudge_Date(
                                   sVarLeft, sOp, sVarRight);
                }
            }

            if (atof(sVarLeft.c_str()) - atoi(sVarLeft.c_str()) > 0) {
                //begin:left float
                varRight = JudgeAndGetPureDataOfCVS(
                               sRight, //in
                               sValRight); //out
                switch (varRight) {
                    case Var_Variable:
                        sVarRight = GetAskVarValue(sValRight, xmlRight);
                        switch (xmlRight) {
                            case XMLINT:
                                return XXYYJudge_IntFloat(
                                           FUNC_TYPE&atof,
                                           FUNC_TYPE&atoi,
                                           sVarLeft, sOp, sVarRight);

                            case XMLFLOAT:
                                return XXYYJudge_IntFloat(
                                           FUNC_TYPE&atof,
                                           FUNC_TYPE&atof,
                                           sVarLeft, sOp, sVarRight);
                            case XMLSTRING:
                            case XMLDATE:
                            case XMLBOOL:
				default:
                                return ON_IFERROR;
                        }
                    case Var_Constant_Common:
                        sVarRight = sValRight;
                        if (atof(sValRight.c_str()) - atoi(sValRight.c_str()) > 0)
                            return XXYYJudge_IntFloat(
                                       FUNC_TYPE&atof,
                                       FUNC_TYPE&atof,
                                       sVarLeft, sOp, sVarRight);
                        else
                            return XXYYJudge_IntFloat(
                                       FUNC_TYPE&atof,
                                       FUNC_TYPE&atoi,
                                       sVarLeft, sOp, sVarRight);

                    case Var_Constant_String:
			default:
                        return ON_IFERROR;
                }
            } else {
                //begin:left int
                varRight = JudgeAndGetPureDataOfCVS(
                               sRight, //in
                               sValRight); //out
                switch (varRight) {
                    case Var_Variable:
                        sVarRight = GetAskVarValue(sValRight, xmlRight);
                        switch (xmlRight) {
                            case XMLINT:
                                return XXYYJudge_IntFloat(
                                           FUNC_TYPE&atoi,
                                           FUNC_TYPE&atoi,
                                           sVarLeft, sOp, sVarRight);
                            case XMLFLOAT:
                                return XXYYJudge_IntFloat(
                                           FUNC_TYPE&atoi,
                                           FUNC_TYPE&atof,
                                           sVarLeft, sOp, sVarRight);

                            case XMLSTRING:
                            case XMLDATE:
                            case XMLBOOL:
				default:
                                return ON_IFERROR;
                        }
                    case Var_Constant_Common:
                        sVarRight = sValRight;
                        if (atof(sValRight.c_str()) - atoi(sValRight.c_str()) > 0)
                            return XXYYJudge_IntFloat(
                                       FUNC_TYPE&atoi,
                                       FUNC_TYPE&atof,
                                       sVarLeft, sOp, sVarRight);

                        else
                            return XXYYJudge_IntFloat(
                                       FUNC_TYPE&atoi,
                                       FUNC_TYPE&atoi,
                                       sVarLeft, sOp, sVarRight);

                    case Var_Constant_String:
			default:
                        return ON_IFERROR;
                }
            }

            break;
        case Var_Constant_String:
            sVarLeft = sValLeft;
            {
                varRight = JudgeAndGetPureDataOfCVS(
                               sRight, //in
                               sValRight); //out

                switch (varRight) {
                    case Var_Variable:
                        sVarRight = GetAskVarValue(sValRight, xmlRight);
                        switch (xmlRight) {
                            case XMLINT:
                            case XMLFLOAT:
                            case XMLDATE:
                            case XMLBOOL:
                                return ON_IFERROR;
                            case XMLSTRING:
                                return XXYYJudge_String(
                                           sVarLeft, sOp, sVarRight);
				default:
				return ON_IFERROR;
                        }
                    case Var_Constant_Common:
                        return ON_IFERROR;
                    case Var_Constant_String:
                        sVarRight = sValRight;
                        return XXYYJudge_String(
                                   sVarLeft, sOp, sVarRight);
			default:
			return ON_IFERROR;
                }
            }
            break;
        case Var_Error:
	default:
            return ON_IFERROR;
    }

    return ON_IFERROR;
}

bool CIf::SetSplitter(string splitter) {
    m_nSplitter = splitter;
    return true;
}

bool	CIf::GetSplitter(string& splitter) {
    splitter = m_nSplitter;
    return true;
}

/*数组的变量下标替换*/

bool CIf::GetVarName(string vName, string &rName) {
    string tName(vName);
    int len = tName.length();

    char *p = (char*)vName.c_str();

    bool bStart = false, bEnd = true;

    int iStart=-9, iEnd=-9;
    int i;
    for (i = 0 ;i < len;i++) {
        if (p[i] == '[') {
            bStart = true;
            iStart = i;
        }
        if (p[i] == ']' && bStart == true) {
            iEnd = i;
            bEnd = true;
            break;
        }

    }
    if (!(bStart && bEnd)) //common var
    {
        rName = vName;
        return true;
    }

    //array[@var]

    tName = tName.substr(0, iStart);

    char iName[128];
    memset(iName, 0, sizeof(iName));
    memcpy(iName, &p[iStart + 1], iEnd - iStart - 1 );

    //iName like "@sdkjk..."
    char* ff = (char*)m_nSplitter.c_str();
    char head=0x00;

    bool f = false;
    for (i = 0;i < iEnd - iStart;i++)
        if (iName[i] != ff[0]) {
            f = true;
            head = iName[i];
            break;
        }

    if (f == false)
        return false;


    string aName;
    aName = &iName[i];

    memset(iName, 0, sizeof(iName));
    memcpy(iName, aName.c_str(), aName.length());
    for (i = strlen(iName) - 1;i > 0;i--) {
        if (iName[i] == ff[0])
            iName[i] = 0x00;
        else
            break;
    }
    aName = iName;
    if (head != '@') {
        // array[sdfsf...]
        rName = tName + "[";
        rName = rName + aName;
        rName = rName + "]";
        return true;
    }
    // array[@dsasaf...]
    if (!GetAskVarName(aName))
        return false;

    string sIndex;
    GetAskVarValue(aName, sIndex);

    tName = tName + "[";
    tName = tName + sIndex;
    tName = tName + "]";

    rName = tName;

    return true;
}

/*不严格的日期类型的判断*/

bool CIf::IsDateConst(string in) {
    char* ask = (char*)in.c_str();

//    char a = ask[0];
//    char b = ask[strlen(ask) - 1];

    int p1, p2;
    p1 = in.find_first_of("'");
    p2 = in.find_last_of("'");
    if (p1 != p2 && p1 != -1 && p2 != -1) {
        return false;
    }

    if (ask[0] >= '1' && ask[0] <= '9') {
        if (strlen(ask) == 14) {
            char yyyy[5];
            bool m[5] = {false, false, false, false, false};
            int test;
            //mm
            memset(yyyy, 0, 5);
            memcpy(yyyy, &ask[4], 2);
            test = atoi(yyyy);
            if (test >= 1 && test <= 12)
                m[0] = true;
            //dd
            memset(yyyy, 0, 5);
            memcpy(yyyy, &ask[6], 2);
            test = atoi(yyyy);
            if (test >= 1 && test <= 31)
                m[1] = true;
            //hh
            memset(yyyy, 0, 5);
            memcpy(yyyy, &ask[8], 2);
            test = atoi(yyyy);
            if (test >= 0 && test <= 24)
                m[2] = true;
            //mi
            memset(yyyy, 0, 5);
            memcpy(yyyy, &ask[10], 2);
            test = atoi(yyyy);
            if (test >= 0 && test <= 60)
                m[3] = true;
            //sec
            memset(yyyy, 0, 5);
            memcpy(yyyy, &ask[12], 2);
            test = atoi(yyyy);
            if (test >= 0 && test <= 60)
                m[4] = true;


            if (m[0] == true &&
                    m[1] == true &&
                    m[2] == true &&
                    m[3] == true &&
                    m[4] == true)
                return true;
        }
    }

    return false;
}
