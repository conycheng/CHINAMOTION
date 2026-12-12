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
#include "../include/Algorithm.h" 

/*************************************************
*  Algorithm运算元素
*************************************************/ 
/*错误信息*/
#define _DEBUG
#undef _DEBUG

#define _DEBUG_STACK
#undef _DEBUG_STACK
#undef MAX_CHAR_LEN
#define MAX_CHAR_LEN 1024

ERR_ALGR CAlgorithm::ErrAlg[] =
    {
        {0, "OK"},
        {1, "Divide Overflow"},
        {9, "Unknown Algrithm Error"},
    };
/*算术操作符及优先级*/
ARGPARSE_OPTS CAlgorithm::op[] = {
                                     { OP_ADD, 1, "+" },
                                     { OP_SUB, 1, "-" },
                                     { OP_MUL, 2, "*" },
                                     { OP_DIV, 2, "/" },
                                     { OP_MOD, 2, "%" },
                                     { OP_COMMA, 0, ";" },
                                     { OP_NULL, OP_NOP, " "},
                                 };
VAR_CAL_TYPE CAlgorithm::varCalTypes[] = {
            {CAL_INT, "integer"},
            {CAL_FLOAT, "float"},
            {CAL_DOUBLE, "double"},
        };


void CAlgorithm::debug()
{
    cout <<"运算SME：CAlgorithm(ID:" << getID() << "" << endl;
    cout <<"\t--运算表达式:" << m_strExpress << endl;
    cout <<"----------" << endl;
}

/*构造函数*/
CAlgorithm::CAlgorithm() {
    m_strExpress = "";
    m_nSplitter = " ";

    m_nResultType = XMLINT;
}
/*构造函数*/
CAlgorithm::CAlgorithm(SMEID smeid, CVarHouse* pVars) : CSME(SME_ALGORITHM, smeid) {
    m_nSplitter = " ";
    m_strExpress = "";
    m_nResultType = XMLINT;
    m_pVars = pVars;
}

/*析构函数*/

CAlgorithm::~CAlgorithm() {
   //LOG("~CAlgorithm()");
}

int CAlgorithm::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[2];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}

/*设置运算表达式*/
void CAlgorithm::setExpress(String strExpress) {
    m_strExpress = strExpress;
}

/*进行运算的方法*/
EVENT CAlgorithm::toDo() {
    string primary_string(m_strExpress);
    EVENT  evt = ReturnValueOfExp(primary_string);
    return evt;
}

/*删除字符串的左边的分割符*/
bool CAlgorithm::OmitSplitter(string& sin) {
    int pos;
    string sSplitter(m_nSplitter);
    pos = sin.find_first_not_of(sSplitter, 0);
    if (pos == -1)
        return false;
    sin = sin.substr(pos, sin.length() - pos);
    pos = sin.find(sSplitter, 0);
    if (pos == -1)
        return true;
    //	sin = sin.substr(0,pos);
    return true;
}
/*把数据压入栈*/
void CAlgorithm::PushValue(STACK_STRING& MyStack, string Value) {
    MyStack.push(Value);
#ifdef _DEBUG_STACK
    printf("<Push>Size=%d:Value=%s\n",
           MyStack.size(), Value.c_str());
#endif
}
/*从栈顶弹出数据*/
void CAlgorithm::PopValue(STACK_STRING& MyStack, string& Value) {
    int size = MyStack.size();
    if (size <= 0) {
#ifdef _DEBUG_STACK
        printf("<Pop>Error:No Element\n");
#endif 
        return ;
    }
    Value = MyStack.top();
    MyStack.pop();
#ifdef _DEBUG_STACK
    printf("<Pop>Size=%d:Value=%s\n",
           MyStack.size(), Value.c_str());
#endif
}
/*得到运算符对应的优先级*/
void CAlgorithm::GetPriority(string& sExp, int& iPriority) {
    for (int i = 0;i < OP_NUM;i++) {
        if (sExp == op[i].op_sign) {
            iPriority = op[i].priority;
            return ;
        }
    }
}
/*得到运算符对应的简记数值*/
void CAlgorithm::GetOp(string& sExp, int& iOp) {
    for (int i = 0;i < OP_NUM;i++) {
        if (sExp == op[i].op_sign) {
            iOp = op[i].op;
            return ;
        }
    }
}

/*处理二目运算：把结果送入left中*/
EVENT	CAlgorithm::GetValueOfExpression(string& left,
                                       string& right,
                                       string& op) {

    VAR_EXP_TYPE iLeft, iRight;
    int iOp;


    iLeft = atof(left.c_str());
    iRight = atof(right.c_str());

    GetOp(op, iOp);

//#ifdef _DEBUG_EXPRESSION
//    printf("<Expression>        %s %s %s = \n",
//           left.c_str(), op.c_str(), right.c_str());
//#endif
#define MAX_VALUE_LEN 1024

    if (m_nResultType == XMLINT || m_nResultType == XMLFLOAT) {
        switch (iOp) {
            case OP_ADD:
                iLeft += iRight;
                break;
            case OP_SUB:
                iLeft -= iRight;
                break;
            case OP_MUL:
                iLeft *= iRight;
                break;
            case OP_DIV:
                if (iRight == 0)
                    return this->ON_ALGO_DIV_OVERFLOW;
                iLeft /= iRight;
                break;
            case OP_MOD:
                if (iRight == 0)
                    return this->ON_ALGO_DIV_OVERFLOW;
                iLeft /= iRight;
                break;
        }

#ifdef _DEBUG
		printf("<<<<<<<<<<<<<sum is %f\n",iLeft);
#endif
        char* value = new char[1024];
        memset(value, 0, MAX_VALUE_LEN);
        switch (m_nResultType) {
            case XMLINT: {
                    int tmp = (int)iLeft;
                    sprintf(value, "%d", tmp);
                    break;
                }
            case XMLFLOAT:
                sprintf(value, "%f", iLeft);
                break;
            case XMLSTRING:
                break;
	    default:
		delete [] value;
		return this->ON_ALGO_OTHER_ERROR;

        }

        left = value;
        delete [] value;
        return this->ON_ALGO_OK;
    }

    if (m_nResultType == XMLSTRING) {
        if (iOp == OP_ADD) {
            left = left + right;
            return this->ON_ALGO_OK;
        } else
            return this->ON_ALGO_OTHER_ERROR;
    }

    if (m_nResultType == XMLDATE) {
        if (iOp == OP_ADD) {
            //	left = left + right;
            Date DTemp;
            long LTemp;
            if (left.length() == 14) {
                DTemp = (char*)left.c_str();
                LTemp = atol((char*)right.c_str());
            } else if (right.length() == 14) {
                DTemp = (char*)right.c_str();
                LTemp = atol((char*)left.c_str());
            } else
                return this->ON_ALGO_OTHER_ERROR;

            Date ret;
            ret = DTemp + LTemp;

            ret.GetDate(left); //return

            return this->ON_ALGO_OK;
        } else if (iOp == OP_MUL) {
            long RTemp;
            long LTemp;
            if (left.length() != 14 && right.length() != 14) {
                RTemp = atol((char*)right.c_str());
                LTemp = atol((char*)left.c_str());

                char* value = new char[1024];
                memset(value, 0, MAX_VALUE_LEN);

                LTemp *= RTemp;

                sprintf(value, "%ld", LTemp);

                left = value;
                delete [] value;

                return this->ON_ALGO_OK;
            } else
                return this->ON_ALGO_OTHER_ERROR;


        } else if (iOp == OP_ADD) {}
        else
            return this->ON_ALGO_OTHER_ERROR;
    }
    return this->ON_ALGO_OK;
}

/*
 如果新遇到的运算符的优先级不大于前面的运算符优先级，
 则把前边压入栈内的数据计算，并把结果压入数值栈中
*/

EVENT CAlgorithm::CalPrevStack() {
    string sValue2nd, sValue1st;
    string sOp;
    PopValue(m_nStackValue, sValue2nd);
    PopValue(m_nStackValue, sValue1st);
    PopValue(m_nStackOp, sOp);

    EVENT res;
    if ((res = GetValueOfExpression(sValue1st, sValue2nd, sOp))
            != this->ON_ALGO_OK)
        return res;
    PushValue(m_nStackValue, sValue1st);
    return this->ON_ALGO_OK;
}

/*
压入栈的通用函数：
1.如果是数值，则直接压入数据栈
2.如果是运算符，则进行优先级处理
*/

EVENT CAlgorithm::PushStack(bool& bf,
                            string& sExp) {
    int prevPri, curPri;
    int opSize ;
    //int valueSize = m_nStackValue.size();
    string curOp, prevOp;

    if (bf == ISOP) {
        curOp = sExp;
        while (1) //Stack Loop
        {
            GetPriority(curOp, curPri);
            opSize = m_nStackOp.size();
            if (opSize <= 0)
                prevPri = OP_NOP;
            else {
                prevOp = m_nStackOp.top();
                GetPriority(prevOp, prevPri);
            }
            if (curPri > prevPri) {
                PushValue(m_nStackOp, curOp);
                break;
            } else {
                EVENT evt ;
                if ((evt = CalPrevStack()) != this->ON_ALGO_OK)
                    return evt;
            }
        } //End of Stack Loop
    }
    else
        PushValue(m_nStackValue, sExp);

    return this->ON_ALGO_OK;
}

/*弹出栈处理*/

bool CAlgorithm::PopStack() {
    string opsign ;
    PopValue(m_nStackOp, opsign);
    PopValue(m_nStackValue, m_nResult);

    return false;
}

/*得到解析处理标准字串*/

void CAlgorithm::GetParserString(string& primary, string& stdinput) {
    string leftExp;
    string pri(primary);
    long pos;
    int index=-9;
    stdinput = " ";

    while (1) {
        OmitSplitter(pri);
        bool bf = false;
        char* p = (char*)pri.c_str();
        for (pos = 0;pos < pri.length();pos++) {
            for (index = 0;index < OP_NUM - 1;index++) {
                if (p[pos] == op[index].op_sign[0]) {
                    bf = true;
                    break;
                }
            }
            if (bf)
                break;
        }

        if (bf) {
            leftExp = pri.substr(0, pos); //get left value
            OmitSplitter(leftExp); //get pure left value
            //	int mp = leftExp.find_last_of(m_nSplitter);
            //	leftExp.substr(0,mp);
            string sGetValue;
            //VARTYPE
            int var = GetValue(leftExp, sGetValue);

            if (!(var == (int)XMLCONST || var == (int)XMLNULL))
                VarTypeSet(var);


            if (var == XMLCONST) {
                int iResType;
                ExpResultTypeSet(sGetValue, iResType); //set var type
                VarTypeSet(iResType);
            }

            stdinput += sGetValue; //Substitue Var

            stdinput += m_nSplitter;

            stdinput += op[index].op_sign;
            stdinput += m_nSplitter;
        } else {
            string sGetValue;
            //	GetValue(pri,sGetValue);
            //	stdinput += sGetValue;//Substitue Var
            //	ExpResultTypeSet(sGetValue);


            //VARTYPE
            int var = GetValue(pri, sGetValue);

            if (!(var == (int)XMLCONST || var == (int)XMLNULL))
                VarTypeSet(var);


            if (var == XMLCONST) {
                int iResType;
                ExpResultTypeSet(sGetValue, iResType); //set var type
                VarTypeSet(iResType);
            }
            stdinput += sGetValue; //Substitue Var
            stdinput += m_nSplitter;
            break;
        }

        pos ++;
        if (pos < pri.length())
            pri = pri.substr(pos, pri.length());
    }

}

/*
int test_main(int argc, char* argv[])
{
	string primary_string("1+12.45* 2  - 3 * 4 /  1 * 3 - 100.99 + 10000 + 213213");
	ReturnValueOfExp(primary_string);
	return 0;
}
*/

/*
  对字符串的特殊处理 
 */
int CAlgorithm::FindSplitter(string in) {
    string first;
    first = in.substr(0, 1);
    if (first != "'")
        return in.find(m_nSplitter);

    int pos = -9;
    if (in.length() > 1)
        pos = in.find("'", 1);
    pos ++;

    return pos;
}

/*
  计算表达式：结果保存在私有变量中
 */

EVENT CAlgorithm::ReturnValueOfExp(string primary_string) {
    string comma(";");

    string instr;

//zst	
	int pp;
	pp = primary_string.find("=");
	string result = primary_string.substr(0,pp);
	if(primary_string.length() <= pp + 1)
		return ON_ALGO_OTHER_ERROR;// false;
	
	primary_string = primary_string.substr(pp + 1,primary_string.length() - pp -1);
#ifdef _DEBUG
	cout <<"sadasdjhsajklfdhjkds"<< primary_string<< endl;
	cout <<"sadasdjhsajklfdhjkds"<< result << endl;
	cout <<"sadasdjhsajklfdhjkds"<< primary_string << endl;
#endif
//zst


    GetParserString(primary_string, instr);
    instr += m_nSplitter;
    instr += comma;
    instr += m_nSplitter;

    string leftExp, rightExp;
    STACK_STRING m_nStackValue;
    STACK_STRING m_nStackOp;

#ifdef _DEBUG
    printf("%s\n", primary_string.c_str());
    printf("%s\n", instr.c_str());
#endif

    int pos;
    while (1) {
        OmitSplitter(instr); //delete splitter
        //	pos = instr.find(m_nSplitter);//
        pos = FindSplitter(instr);
        if (pos == -1)
            break;

        leftExp = instr.substr(0, pos); //get left value

        OmitSplitter(leftExp); //get pure left value
        if (leftExp == "")
            break;

        int p1, p2;
        p1 = leftExp.find_first_of("'");
        p2 = leftExp.find_last_of("'");
        if (p1 != p2 && p1 != -1 && p2 != -1) {
            p1 ++;
            p2 --;
            leftExp = leftExp.substr(p1, leftExp.length() - p1);
            leftExp = leftExp.substr(0, p2);
        }

        bool bf = !ISOP;
        for (int index = 0;index < OP_NUM;index++) {
            if (leftExp == op[index].op_sign) {
                bf = ISOP;
                break;
            }
        }
        {
            EVENT evt;
            if ((evt = PushStack(bf, leftExp)) != this->ON_ALGO_OK)
                return evt;
        }
        pos ++;
        instr = instr.substr(pos, instr.length() - pos); //get right value
    }

    PopStack();

//zst

	this->OmitSplitter(result);
	int p3 = result.find_last_not_of(this->m_nSplitter);
	result = result.substr(0,p3 + 1);


	VARTYPE xml;//,xml1;

	if(result.at(0) == '@')
	{
		if(result.length() - 1 >=0)
			result = result.substr(1,result.length() -1);
		else
			return ON_ALGO_OTHER_ERROR;//false;
	}

	VARTYPE varType;

	if(!m_pVars->isExist(result,varType))
		return ON_ALGO_OTHER_ERROR;// false;
	

	xml = this->GetResultType();

	switch(xml)
	{
	case XMLINT:
		{
			int ii;
			GetResult(ii);
			if(!this->m_pVars->setVar(result,&ii))
				return ON_ALGO_OTHER_ERROR;
			break;
		}
	case XMLFLOAT:
		{
			float ii;
			GetResult(ii);
			if(!this->m_pVars->setVar(result,&ii))
				return ON_ALGO_OTHER_ERROR;
			break;
		}
	case XMLSTRING:
		{
			string ii;
			GetResult(ii);
			if(!this->m_pVars->setVar(result,&ii))
				return ON_ALGO_OTHER_ERROR;
			break;
		}
	case XMLDATE:
		{
			CDate ii;
			GetResult(ii);
			if(!this->m_pVars->setVar(result,&ii))
				return ON_ALGO_OTHER_ERROR;
			break;
		}
	default:
		return ON_ALGO_OTHER_ERROR;
	}
//zst
    return this->ON_ALGO_OK;
}
/*
  进行变量替换， 返回表达式的具体数值 
 */

int CAlgorithm::GetValue(string passin, string& getout) {

    string leftsign = passin.substr(0, 1);
    string rightsign = passin.substr(passin.length() - 1 , 1);

    int p1, p2;
    p1 = passin.find_first_of("'");
    p2 = passin.find_last_of("'");
    if (p1 != p2 && p1 != -1 && p2 != -1) {
        getout = passin;
        return XMLSTRING;
    }

    int pp = passin.find_first_of(" ");
    string inp = passin.substr(0, pp);

    if (leftsign != "@") {
        p1 = passin.find_first_of("[");
        p2 = passin.find_last_of("]");
        if (p1 != p2 && p1 != -1 && p2 != -1) {
            inp = "@" + passin;
            leftsign = "@";
        }
    }


    if (leftsign == "@") { //find & substitute var
        //	string sTest = passin.substr(1,passin.length() - 1);
        string vName;
        GetVarName(inp, vName);
        string sTest(vName);
        sTest = sTest.substr(1, sTest.length() - 1);


        VARTYPE xmlType ;
        m_pVars->isExist(sTest, xmlType);

        //设置变量类型
        //	m_nResultType = xmlType;
        switch (xmlType) {
            case XMLINT: {
                    char* cTemp = new char[MAX_CHAR_LEN];
                    memset(cTemp, 0, MAX_CHAR_LEN);
                    int rtn;
                    m_pVars->getVar(sTest, rtn);
                    sprintf(cTemp, "%d", rtn);
                    getout = cTemp;
                    delete [] cTemp;
                }
                return XMLINT;
	case XMLSTRING:
	{
		m_pVars->getVar(sTest,getout);
		getout = "'" + getout + "'";
	}
		return XMLSTRING;
            case	XMLFLOAT: {
                    char* cTemp = new char[MAX_CHAR_LEN];
                    memset(cTemp, 0, MAX_CHAR_LEN);
                    float rtn;
                    m_pVars->getVar(sTest, rtn);
                    sprintf(cTemp, "%f", rtn);
                    getout = cTemp;
                    delete [] cTemp;
                }
                return XMLFLOAT;
            case	XMLDATE: {
                    CDate rtn;
                    char dat[15];
                    memset(dat, 0, 15);
                    m_pVars->getVar(sTest, rtn);
                    rtn.GetDate(dat);
                    getout = dat;
                }
                return XMLDATE;
            default:
                return XMLNULL;
        }
    }
    getout = passin;
    return XMLCONST;
}

/*
  表达式的数据类型的强制转换
 */

bool CAlgorithm::ExpResultTypeSet(string& in, int& iResType) {
    char* ask = (char*)in.c_str();

    //char a = ask[0];
    //char b = ask[strlen(ask) - 1];

    int p1, p2;
    p1 = in.find_first_of("'");
    p2 = in.find_last_of("'");
    if (p1 != p2 && p1 != -1 && p2 != -1) {
        //		string hh;
        //		hh = in.substr(p1 + 1,in.length() - p1 );
        //		hh = hh.substr(0,p2 - 1);
        //		in = hh;
        m_nResultType = XMLSTRING;
        return true;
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
                m_nResultType = XMLDATE;
            return true;
        }
    }

    float f1 = atof(in.c_str());
    int i1 = atoi(in.c_str());
    if (f1 - i1 != 0.) {
        if (m_nResultType == XMLINT)
            iResType = XMLFLOAT;
        if (m_nResultType == XMLFLOAT)
            iResType = XMLFLOAT;
        return true;
    }

    iResType = XMLINT;

    return true;
}

/*
  对数组类型数据的特殊处理，把数组中下标为变量的元素进行变量替换
 */

bool CAlgorithm::GetVarName(string vName, string &rName) {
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

/*
  在变量仓库中查询是否存在该变量
 */

bool CAlgorithm::GetAskVarName(String sAskVarName) {
    string sTest(sAskVarName);
    if (sTest.length() >= 1)
        sTest = sTest.substr(1, sTest.length() - 1);
    else
        sTest = sTest;

    VARTYPE varType;

    if (m_pVars->isExist(sTest, varType))
        return true;
    else
        return false;
}

/*
  从变量仓库中取出变量，转换成字符串格式作为数据交换的中间层返回结果
 */
bool CAlgorithm::GetAskVarValue(string sAskVarName, string& sReturn) {

//#define MAX_CHAR_LEN 128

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
                //		sReturn = sReturn + "-";


                memset(cTemp, 0, MAX_CHAR_LEN);
                memcpy(cTemp, &pDate[4], 2);
                sReturn = sReturn + cTemp ; //+ "-";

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

/*根据当前变量以及前面的信息来确定表达式的类型*/
void CAlgorithm::VarTypeSet(int varType) {
    switch ((VARTYPE)varType) {
        case XMLINT:
            break;
        case XMLFLOAT:
            m_nResultType = XMLFLOAT;
            break;
        case XMLSTRING:
            m_nResultType = XMLSTRING;
            break;
        case XMLDATE:
            m_nResultType = XMLDATE;
            break;
	default:
	    m_nResultType = XMLINT;
	    break;
    }
}

/*设置分割符（过时）*/
bool CAlgorithm::SetSplitter(string splitter) {
    m_nSplitter = splitter;
    return true;
}

/*取出分割符（过时）*/
bool CAlgorithm::GetSplitter(string& splitter) {
    splitter = m_nSplitter;
    return true;
}

/*设置变量仓库*/
void CAlgorithm::SetVarHouse(CVarHouse* pVars) {
    m_pVars = pVars;
}

/*得到变量仓库*/
CVarHouse *CAlgorithm::GetVarHouse() {
    return m_pVars;
}

/*取得运算结果的类型*/

VARTYPE CAlgorithm::GetResultType() {
    return m_nResultType;
}

/*得到字符串类型的运算结果*/
bool CAlgorithm::GetResult(string& sResult) {
    sResult = m_nResult;
    return true;
}

/*得到整数类型的运算结果*/
bool CAlgorithm::GetResult(int& sResult) {
    sResult = atoi(m_nResult.c_str());
    return true;
}

/*得到浮点数类型的 运算结果*/

bool CAlgorithm::GetResult(float & sResult) {
    sResult = atof(m_nResult.c_str());
    return true;
}
/*
得到 日期类型的运算结果
*/
bool CAlgorithm::GetResult(CDate &sResult) {
    sResult = CDate((char*)m_nResult.c_str());
    return true;
}
