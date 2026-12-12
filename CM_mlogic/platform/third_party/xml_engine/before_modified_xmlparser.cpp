//		短信业务中间件解析业务XML文件模块，创建业务并业务中的各个组成元素
//		Method:
//			CService* LoadService(CServiceManager* pSvcManager, String xmlFile);
//			Bool UnloadService(CServiceManager* pSvcManager,String xmlFile);
//		Creator         : JianDeng                   
//		Last Update     : 07-12-2002                                                                 
//		Modification History                                        
//		Programmer    Date      Amendments                  
//
//                                									
//      Copyright 2002 China-Motion Co,Ltd.All Rights Reserved.     


#include "./xmlparser.h"

#define DEBUG

class StrX
{
public :
    // -----------------------------------------------------------------------
    //  Constructors and Destructor
    // -----------------------------------------------------------------------
    StrX(const XMLCh* const toTranscode)
    {
        // Call the private transcoding method
        fLocalForm = XMLString::transcode(toTranscode);
    }

    ~StrX()
    {
        delete [] fLocalForm;
    }


    // -----------------------------------------------------------------------
    //  Getter methods
    // -----------------------------------------------------------------------
    const char* localForm() const
    {
        return fLocalForm;
    }

private :
    // -----------------------------------------------------------------------
    //  Private data members
    //
    //  fLocalForm
    //      This is the local code page form of the string.
    // -----------------------------------------------------------------------
    char*   fLocalForm;
};

inline ostream& operator<<(ostream& target, const StrX& toDump)
{
    target << toDump.localForm();
    return target;
}

static char*                    gXmlFile               = 0;
static bool                     gDoNamespaces          = false;
static bool                     gDoSchema              = false;
static bool                     gSchemaFullChecking    = false;
static bool                     gDoCreate              = false;
static XMLCh*                   gEncodingName          = 0;
static XMLFormatter::UnRepFlags gUnRepFlags            = XMLFormatter::UnRep_CharRef;
static DOMParser::ValSchemes    gValScheme             = DOMParser::Val_Auto;
//static DOMParser::ValSchemes    gValScheme             = DOMParser::Val_Always;

ostream& operator<<(ostream& target, const DOMString& toWrite);

int IDThrough(DOM_Node toRead,DOM_Element toWrite);
int IDThrough(DOM_Node toRead,DOM_Element toWrite,int mode);
int stepThrough(DOM_Node startNode,CService* pserv);

void createServiceKey(DOM_Node startNode,ServiceKey& psk);
void createServiceKey(DOM_Node startNode,DOMString startNodeName,ServiceKey& psk);
void setupServiceKey(DOM_Node startNode,ServiceKey& psk);

int setupSMPFlow(DOM_Node startNode,CService* pserv);
int createSMP(DOM_Node startNode,CSMP* psmp);
int setupSMEFlow(DOM_Node startNode);
int setupSMEFlow(DOM_Node startNode,int mode);

unsigned int findSMEType(DOMString pNodeName);
unsigned int getSMEType(String labelName);

void interactionBusiness(DOM_Node startNode);
void createSMEFlow(CSMP* psmp);
int createSME(DOM_Node startNode,CSMP* psmp);

SMPID getSMPID(String smpName);
SMEID getSMEID(String s);
EVENT getEventID(String pName,String s);
EVENT getEventID(unsigned int elemType,String s);

int setServiceParam(DOM_Node startNode,CService* pserv);
DOMString getNodeAttribute(DOM_Node node,DOMString attName);
String findStartNodeName(DOM_Node startNode);
DOMString findStartNodeDOMName(DOM_Node startNode);
DOMString getNextNodeName(DOM_Node startNode);

void setRecvMsgFormat(DOM_Node startNode,CRecvMsg* thisrecvmsg);
void showSMEFlow();
void showDOMTree(DOM_Node startNode);
void stepThroughAll(DOM_Node startNode);

int strieql(char *str1,char *str2);
bool equals(String str1,String str2);
char * Int2String(char *sInt,int iVal);
DOMString String2DOMString(const char* str);
bool DOMString2String(DOMString DOMstr,char *s);
bool DOMString2CString(DOMString DOMStr,String& s);
int DOMString2Int(DOMString DOMStr);
void change();
void clear();
void writeToFile(DOM_Document doc);
bool fileExist(String xmlFile);

//Bool LoadService(CServiceManager* pSvcManager, String xmlFile);
CService* LoadService(CServiceManager* pSvcManager, String xmlFile);
Bool UnloadService(CServiceManager* pSvcManager,String xmlFile);
int buildService(CServiceManager* pSM,CService* pserv,char* serviceXML);
int buildService(CServiceManager* pSM,CService* pserv,String xmlFile,int type);

MAP_STR2INT Label2ID,SMPName2ID,Label2SMEType;

SME_LABEL_FLOWITEM label_FlowItem[MAX_SMEFLOW_ITEM];
SMEFLOW_ITEM ID_FlowItem[MAX_SMEFLOW_ITEM];

unsigned int STARTID = 1000;
unsigned int iINDEX = 1;
unsigned int elementLabel = 0;
int jINDEX = 0;
SMPID smpid = 0;
DOM_Document mydoc;
bool hasEntrance = false;
bool multiLayer = false;
//CSysVarHouse* psvh;
SMEID EXITID=888;

// ---------------------------------------------------------------------------
//
//  Usage()
//
// ---------------------------------------------------------------------------
void usage()
{
    cout << "\nUsage: DOMPrint [options] file\n\n"
            "This program invokes the Xerces-C DOM parser and builds the DOM\n"
            "tree. It then traverses the DOM tree and prints the contents \n"
            "of the tree. Options are NOT case sensitive.\n\n"
            "Options:\n"
            "    -e          create entity reference nodes. Default is no expansion.\n"
            "    -u=xxx      Handle unrepresentable chars [fail | rep | ref*]\n"
            "    -v=xxx      Validation scheme [always | never | auto*]\n"
            "    -n          Enable namespace processing. Default is off.\n"
            "    -x=XXX      Use a particular encoding for output. Default is\n"
            "                the same encoding as the input XML file. UTF-8 if\n"
            "                input XML file has not XML declaration.\n"
            "    -?          Show this help (must be the only parameter)\n\n"
            "  * = Default if not provided explicitly\n\n"
            "The parser has intrinsic support for the following encodings:\n"
            "    UTF-8, USASCII, ISO8859-1, UTF-16[BL]E, UCS-4[BL]E,\n"
            "    WINDOWS-1252, IBM1140, IBM037\n"
          <<  endl;
}

// ---------------------------------------------------------------------------
//	 Bool LoadService(ServiceManager* pSvcManager, String xmlFile);
//   Bool UnloadService(ServiceManager* pSvcManager,String xmlFile);
// ---------------------------------------------------------------------------

CService* LoadService(CServiceManager* pSvcManager, String xmlFile)
{
//cout << "LoadService begin ... " << endl;
	if( !fileExist(xmlFile) )	return 0;
	
    CService* pserv = new CService(xmlFile);
    //psvh = new CSysVarHouse();
	if(buildService(pSvcManager,pserv,xmlFile,1)>0)
	{
		//delete psvh;
		delete pserv;
		cout << "LoadService Error..." << endl;
		return 0;
	}
	
	if(pSvcManager->addService(xmlFile,pserv))
	{
		cout << "LoadService OK ..." << endl;
		return pserv;
	}
	else 
	{
		//delete psvh;
		delete pserv;
		cout << "buildService OK while Add Service to ServiceManager Error..." << endl;
		return 0;
	}
}

Bool UnloadService(CServiceManager* pSvcManager,String servName)
{
	if(pSvcManager->delService(servName))	return true;
	else return false;
}

int buildService(CServiceManager* pSM,CService* pserv,String servName,int type)
{
	char* filename = new char[300];
	memset(filename,0,300);
	char* prefix = LOAD_SERVICE_PATH;
	strcat(filename,prefix);

	char* s = new char[256];
	memset(s,0,256);
	for(int i=0;i<256 && i<servName.length();i++)	s[i] = servName[i];
	s[256] = 0;
	strcat(filename,"/");
	strcat(filename,s);

	return buildService(pSM,pserv,filename);
	//return buildService(pSM,pserv,servName.c_str());
}

int buildService(CServiceManager* pSM,CService* pserv,char* serviceXML)
{
    int retval = 0;
    // Initialize the XML4C2 system
    try
    {
        XMLPlatformUtils::Initialize();
    }

    catch(const XMLException& toCatch)
    {
        cerr << "Error during Xerces-c Initialization.\n"
             << "  Exception message:"
             << DOMString(toCatch.getMessage()) << endl;
        return 1;
    }

    /**
    int parmInd;
    for (parmInd = 1; parmInd < argC; parmInd++)
    {
        // Break out on first parm not starting with a dash
        if (argV[parmInd][0] != '-')
            break;

        if (!strncmp(argV[parmInd], "-v=", 3)
        ||  !strncmp(argV[parmInd], "-V=", 3))
        {
            const char* const parm = &argV[parmInd][3];

            if (!strcmp(parm, "never"))
                gValScheme = DOMParser::Val_Never;
            else if (!strcmp(parm, "auto"))
                gValScheme = DOMParser::Val_Auto;
            else if (!strcmp(parm, "always"))
                gValScheme = DOMParser::Val_Always;
            else
            {
                cerr << "Unknown -v= value: " << parm << endl;
                return 2;
            }
        }
         else if (!strcmp(argV[parmInd], "-n")
              ||  !strcmp(argV[parmInd], "-N"))
        {
            gDoNamespaces = true;
        }
         else if (!strcmp(argV[parmInd], "-e")
              ||  !strcmp(argV[parmInd], "-E"))
        {
            gDoCreate = true;
        }
         else if (!strncmp(argV[parmInd], "-x=", 3)
              ||  !strncmp(argV[parmInd], "-X=", 3))
        {
             // Get out the encoding name
             gEncodingName = XMLString::transcode( &(argV[parmInd][3]) );
        }
         else if (!strncmp(argV[parmInd], "-u=", 3)
              ||  !strncmp(argV[parmInd], "-U=", 3))
        {
            const char* const parm = &argV[parmInd][3];

            if (!strcmp(parm, "fail"))
                gUnRepFlags = XMLFormatter::UnRep_Fail;
            else if (!strcmp(parm, "rep"))
                gUnRepFlags = XMLFormatter::UnRep_Replace;
            else if (!strcmp(parm, "ref"))
                gUnRepFlags = XMLFormatter::UnRep_CharRef;
            else
            {
                cerr << "Unknown -u= value: " << parm << endl;
                return 2;
            }
        }
        //  else if (!strcmp(argV[parmInd], "-NoEscape"))
        // {
        //     gDoEscapes = false;
        // }
         else
        {
            cerr << "Unknown option '" << argV[parmInd]
                 << "', ignoring it.\n" << endl;
        }
    }

    //
    //  And now we have to have only one parameter left and it must be
    //  the file name.
    //
    if (parmInd + 1 != argC)
    {
        usage();
        XMLPlatformUtils::Terminate();
        return 1;
    }
    */

	gXmlFile = serviceXML;
	
//	DOMParser::ValSchemes    valScheme = DOMParser::Val_Auto;
//	bool                     doNamespaces    = false;
	DOMParser::ValSchemes    valScheme = DOMParser::Val_Always;
	bool                     doNamespaces    = true;

    DOMParser *myparser = new DOMParser;
    //myparser->setValidationScheme(valScheme);
    //myparser->setDoNamespaces(doNamespaces);
    myparser->setValidationScheme(gValScheme);
    myparser->setDoNamespaces(doNamespaces);
//    cout << "gValScheme = " << gValScheme << " doNamespaces = " << doNamespaces << endl;
    myparser->setValidationScheme(gValScheme);
    myparser->setDoNamespaces(doNamespaces);
    myparser->setDoSchema(gDoSchema);
    myparser->setValidationSchemaFullChecking(gSchemaFullChecking);
    DOMTreeErrorReporter *errReporter = new DOMTreeErrorReporter();
    myparser->setErrorHandler(errReporter);

	unsigned long duration;
	
    bool errorsOccured = false;
    try{
	    unsigned long startMillis = XMLPlatformUtils::getCurrentMillis();
        myparser->parse(gXmlFile);
        unsigned long endMillis = XMLPlatformUtils::getCurrentMillis();
        duration = endMillis - startMillis;
		cout << "parsing " << gXmlFile << " in : " << duration << " ms" << endl;
        int errorCount = myparser->getErrorCount();
        if (errorCount > 0) return 2;
    }
	catch (const XMLException& toCatch)
	{
        cout << "\nError during parsing: '" << gXmlFile << "'\n"
             << "Exception message is:  \n"
             << StrX(toCatch.getMessage()) << "\n" << endl;
        return 2;
    }
	catch (const DOM_DOMException& toCatch)
	{
        cout << "\nError during parsing: '" << gXmlFile << "'\n"
             << "Exception message is:  \n"
             << toCatch.msg.transcode() << "\n" << endl;
        XMLPlatformUtils::Terminate();
        return 3;
    }
	catch (...)
	{
       cout << "\nUnexpected exception during parsing: '" << gXmlFile << "'\n";
        XMLPlatformUtils::Terminate();
        return 4;
    }
	
	/**
	get rootNode
	This method returns the DOM_Document object representing the 
	root of the document tree. This object provides the primary 
	access to the document's data
	*/	
	mydoc = myparser->getDocument();

	clear();
    
    multiLayer = false;
	hasEntrance=false;
	ServiceKey psk;
	interactionBusiness(mydoc);
	/**
	if(multiLayer) cout << "MultiLayer Interaction" << endl;
	else cout << "ONLY YOU " << endl;
	*/
	
	setupServiceKey(mydoc,psk);	
	
	if(!hasEntrance)
	{
		char keyCommand[SM_LENGTH] = "NO SERVICE KEY";
		psk.command = keyCommand;
		psk.seperate = '.';
		psk.paramcounts = 3;
	}
		
	if(pSM->isKeyExist(psk))
	{
		cout << "key is already exists,return ..." << endl;
		return 7;
	}
	else
	{		
		/**
		cout << "*********************************************" << endl;
		ServiceKey ppp = psk;
		cout << "servicekey = " << ppp.command << "!!!" << ppp.seperate << "!!!" << ppp.paramcounts << endl;		
		*/
		
		pserv->setServiceKey(psk);
		/**
		ppp = pserv->getServiceKey();
		cout << "servicekey = " << ppp.command << "!!!" << ppp.seperate << "!!!" << ppp.paramcounts << endl;		
		
		cout << "*********************************************" << endl;
		*/

		//开始遍历新建立的DOM树，创建业务里的各个元素
		smpid = 0;
		if(stepThrough(mydoc,pserv)>0) return 7;
	}

	//FOR TEST,segmentation fault occured
	//cTestMe();
	
	/*
    Delete the parser itself.  Must be done prior to calling Terminate, below.
    */
    delete myparser;
        
    // And call the termination method
    //XMLPlatformUtils::Terminate(); // bug

    /*
      The DOM document and its contents are reference counted, and need
      no explicit deletion.
    */
    return retval;
}

ostream& operator<< (ostream& target, const DOMString& s)
{
    const unsigned int len = s.length();
    String sout;
    DOMString2CString(s,sout);
    target << sout;
    return target;
}

/**
Add an Identify for each independence element
@param toRead DOM_Node which represented the dom tree need to be parsed
@param toWrite DOM_Element which is the root element of the dom tree
 which will be created after parsing. 
mydoc is needed to create the DOM_Element
*/
int IDThrough(DOM_Node toRead,DOM_Element toWrite)
{	
	try
	{				
		for (DOM_Node mychild = toRead.getFirstChild();
			mychild != 0;
			mychild = mychild.getNextSibling())
		{
	        unsigned int pNodeType = mychild.getNodeType();
	        DOMString  pNodeName = mychild.getNodeName();
			DOM_Element elem ;

			//Copy all values and attrs from mychild into elem
			if (pNodeType == mychild.ELEMENT_NODE) 
			{
				elem = mydoc.createElement(pNodeName);
								
				DOM_NamedNodeMap startAttr = mychild.getAttributes();
				
				//保存当前元素label属性的值
				DOMString labelValue;

				//将原有属性依次添加到新创建的节点，然后添加ID属性			
				for (unsigned int k = 0; k < startAttr.getLength(); k++) 
				{
					DOM_Node attr = startAttr.item(k);

					if(attr.getNodeName().equals("label"))	labelValue = attr.getNodeValue();
					elem.setAttribute(attr.getNodeName(),attr.getNodeValue());
				} 
				
				if(
					pNodeName.equals("if") 	||
					pNodeName.equals("var") ||
					pNodeName.equals("ds") ||	
					pNodeName.equals("file") ||			
					pNodeName.equals("sql") ||				
					pNodeName.equals("procedure") ||
					pNodeName.equals("assign") ||				
					pNodeName.equals("algorithm") ||				
					pNodeName.equals("log") ||				
					pNodeName.equals("sendmsg") ||			
					pNodeName.equals("recvmsg") ||
					pNodeName.equals("dllcall") ||
					pNodeName.equals("sleep")
					)
				{
					//为每个独立元素添加一个itemid属性
					char *sInt = new char[20];
					Int2String(sInt,STARTID);
					elem.setAttribute("itemid",String2DOMString(sInt));
					delete [] sInt;

					//创建label和id的一个对应关系  char*(label) -> int(ID)
					String s;
					DOMString2CString(labelValue,s);
					Label2ID[s]=STARTID;
//cout << s << " --------------------> " << Label2ID[s] << endl;
					Label2SMEType[s]=findSMEType(pNodeName);
//cout << s << "'s SMEType --------------->" << Label2SMEType[s] << endl;
					STARTID++;
				}

				toWrite.appendChild(elem);
			}
			IDThrough(mychild,elem);
		}
	}catch (const DOM_DOMException& e)
	{
		cout << "Exception occured during create Attribute \n   Message: "
			<< DOMString(e.msg) << endl;
	    XMLPlatformUtils::Terminate();
		return 6;
	}
	catch (...)
	{
		cout << "Error occured during Through ID()\n   Message: " << endl;
	    XMLPlatformUtils::Terminate();
		return 7;
	}
	return 0;
	
}

/**
不必为每个元素添加label属性，除了那些需要跟goto元素配合使用的
*/
int IDThrough(DOM_Node toRead,DOM_Element toWrite,int mode)
{
	try
	{				
		for (DOM_Node mychild = toRead.getFirstChild();
			mychild != 0;
			mychild = mychild.getNextSibling())
		{
	        unsigned int pNodeType = mychild.getNodeType();
	        DOMString  pNodeName = mychild.getNodeName();
	        	
	        DOM_Element elem;
			DOMString labelValue;
			int ppp = 0;
			
			//Copy all values and attrs from mychild into elem
			if (pNodeType == mychild.ELEMENT_NODE) 
			{				
				char * labNum = new char[10];
				memset(labNum,0,10);
				char * labelName = new char[30];				
				memset(labelName,0,30);
				Int2String(labNum,STARTID);
				strcat(labelName,"SME_LABEL_");
				strcat(labelName,labNum);

				DOMString addedLabel ;
				
				elem = mydoc.createElement(pNodeName);
													
				DOM_NamedNodeMap startAttr = mychild.getAttributes();
				unsigned int attCount = startAttr.getLength();				

				if(attCount==0)
				{
					addedLabel = String2DOMString(labelName);
					elem.setAttribute("label",addedLabel);
					labelValue = addedLabel;
				}
				else
				{	
					bool hasLabel = false;
								
					for(unsigned int i=0;i<attCount;i++)
					{
						DOM_Node attr = startAttr.item(i);
						if(attr.getNodeName().equals("label"))	
						{
							labelValue = attr.getNodeValue();
							hasLabel = true;
						}
					}
					
					if(!hasLabel){
						addedLabel = String2DOMString(labelName);
						elem.setAttribute("label",labelName);
						labelValue = labelName;
					}
					
					for(unsigned int i=0;i<attCount;i++)
					{
						DOM_Node attr = startAttr.item(i);
						elem.setAttribute(attr.getNodeName(),attr.getNodeValue());
					}
					
					hasLabel = false;
				}
				
				delete [] labNum;
				delete [] labelName;
				
				if(
					pNodeName.equals("if") 	||
					pNodeName.equals("var") ||
					pNodeName.equals("ds") ||	
					pNodeName.equals("file") ||			
					pNodeName.equals("sql") ||				
					pNodeName.equals("procedure") ||
					pNodeName.equals("assign") ||				
					pNodeName.equals("algorithm") ||				
					pNodeName.equals("log") ||				
					pNodeName.equals("sendmsg") ||			
					pNodeName.equals("recvmsg") ||
					pNodeName.equals("dllcall") ||
					pNodeName.equals("sleep")
					)
				{
					//为每个独立元素添加一个itemid属性
					char *sInt = new char[20];
					Int2String(sInt,STARTID);
					elem.setAttribute("itemid",String2DOMString(sInt));
					delete [] sInt;

					//创建label和id的一个对应关系  char*(label) -> int(ID)
					String s;
					DOMString2CString(labelValue,s);
					Label2ID[s]=STARTID;
//cout << pNodeName<< "'s label = " << s << " --------------------> " << Label2ID[s] << endl;
					Label2SMEType[s]=findSMEType(pNodeName);
//cout << s << "'s SMEType --------------->" << Label2SMEType[s] << endl;
					STARTID++;
				}
//				STARTID++;
				toWrite.appendChild(elem);
			}
			IDThrough(mychild,elem,1);
		}
	}catch (const DOM_DOMException& e)
	{
		cout << "Exception occured during create Attribute \n   Message: "
			<< DOMString(e.msg) << endl;
	    XMLPlatformUtils::Terminate();
		return 6;
	}
	catch (...)
	{
		cout << "Error occured during IDThrough()\n   Message: " << endl;
	    XMLPlatformUtils::Terminate();
		return 7;
	}			
	return 0;
}

/**
遍历整个文档
@param startNode is the DOM_Document which represented all the XML file
for each SMP do the following:
1 create SMP
	1.1 create SMP's SMESet
	1.2 create SMP's SMEFlow
	1.3 create SMP's VarHouse
2 create SMPFlow
loop until all SMPs was handled
*/
int stepThrough(DOM_Node startNode,CService* pserv)
{
	for (DOM_Node mychild = startNode.getFirstChild();
		mychild != 0;
		mychild = mychild.getNextSibling())
	{
		unsigned int pNodeType = mychild.getNodeType();
		DOMString  pNodeName = mychild.getNodeName();

		if (pNodeType == mychild.ELEMENT_NODE) 
		{	
			/**
			如果遇到的是description节点，则解释其所有的子节点
			并且把所有的数据读入填写sendMsg时的发送信息格式
			*/
			if(pNodeName.equals("description"))
			{
				if(setServiceParam(mychild,pserv)>0)
				{
					cout << "create MsgFormate error ..." << endl;
					return 7;
				}	
			}
			
			//如果遇到smp节点则创建新的smp，并且添加到SMPSet
			if(pNodeName.equals("smp")) 
			{
				/**
				开始创建SMP，并且添加其下的元素，包括：SMESET,SMEFlow,VarHouse
				CSMP类，一个CSMP拥有一个CSMEManager，一个CSMPVarHouse，和一个CSMEFlow. 
				*/			
				smpid ++;

				DOMString nodename = getNodeAttribute(mychild,"name");
				
				//DOMString isEntrance = getNodeAttribute(mychild,"entrance");
				
				String s;
				DOMString2CString(nodename,s);				
				SMPName2ID[s] = smpid;
//cout << s << "-------------->" << SMPName2ID[s] << endl;				

				//CSMP* psmp = new CSMP((SMPID)smpid);
				CSMP* psmp = pserv->createSMP(smpid);
				psmp->setLoop(true);
				DOMString loop = getNodeAttribute(mychild,"loop");
				if(loop.equals("FALSE")) psmp->setLoop(false);				
				
				if(createSMP(mychild,psmp)>0) return 7;

				CSMPSet* psmpset = pserv->getSMPSet();
				psmpset->addSMP(smpid,psmp);
			    Label2ID.clear();

cout << "##############################################"<<endl;
cout << "##  SMP " << s << " HAS BEEN ADDED  ## " << endl;
cout << "##############################################"<<endl;

			}

			//如果遇到smpRelation则创建SMPFlow中的各个smpFlowItem
			if(pNodeName.equals("smprelation"))
			{
				if(setupSMPFlow(mychild,pserv)>0) return 7;				
			}		
			//遍历整个文档
			stepThrough(mychild,pserv);
		}
	}
	return 0;
}

void stepThroughAll(DOM_Node startNode)
{
	if (startNode.getNodeType() == startNode.ELEMENT_NODE) 
	{   
		DOM_NamedNodeMap startAttr = startNode.getAttributes();
		for (unsigned int i = 0; i < startAttr.getLength(); i++) DOM_Node attr = startAttr.item(i);
	} 
	
	for (DOM_Node child = startNode.getFirstChild(); 
		child != 0;
		child = child.getNextSibling())
	{
		stepThroughAll(child);
	}
}

int setServiceParam(DOM_Node startNode,CService* pserv)
{
	CServiceDesc* pservdesc = pserv->getServiceDesc();
	
	try
	{
		DOM_NodeList nst=startNode.getChildNodes();
		for(unsigned int i=0;i<nst.getLength();i++)
		{
			DOM_Node n=nst.item(i);
			if(n.getNodeType() == n.ELEMENT_NODE)
			{				
				DOMString pNodeName = n.getNodeName();
				DOMString pNodeValue = n.getFirstChild().getNodeValue();
				String s;
				DOMString2CString(pNodeValue,s);
//cout << pNodeName << " = " << s << endl;

				if(pNodeName.equals("Introduction"))
				{
					continue;
				}
				else if(pNodeName.equals("VSP_ID"))
				{				
					pservdesc->setVSP_ID(s);
					continue;
				}
				else if(pNodeName.equals("Service_Id"))
				{
					pservdesc->setService_Id(s);
					continue;
					}
				else if(pNodeName.equals("Fee_User_Type"))
				{
					int fut = atoi(s.c_str());
					pservdesc->setFee_User_Type(fut);
					continue;
				}
				else if(pNodeName.equals("Fee_Type"))
				{
					pservdesc->setFee_Type(s);
					continue;
				}
				else if(pNodeName.equals("Fee_Code"))
				{
					pservdesc->setFee_Code(s);
					continue;
				}
			}			
		}
	}catch(...)
	{
		cout << "Error occured \n   Message: " << endl;
	    XMLPlatformUtils::Terminate();
		return 7;
	}
	
	return 0;
}

int setupSMEFlow(DOM_Node startNode)
{
	try{
		/**
		所有的兄弟节点之间应该包含有一个默认的"onOK"的关系
		priorSMEID   onOK    nextSMEID
		element_1      
		element_2
		element_3
		...
		element_1 (onOK) element_2 (onOK) element_3...
		*/
		if(startNode.getNodeName().equals("DOCROOT"))
		{
			DOM_NodeList children = startNode.getChildNodes();
			unsigned int counts = children.getLength();
			if(counts == 0){
				return 0;
			}else if(counts == 1){
				DOM_Node elem = startNode.getFirstChild();
				String s;
				DOMString elemName = elem.getNodeName();
				DOMString2CString(elemName,s);
				label_FlowItem[iINDEX].elementName = s;
								
				DOMString priorLabel = getNodeAttribute(elem,"label");
				DOMString2CString(priorLabel,s);
				label_FlowItem[iINDEX].priorEntity = s;
				
				label_FlowItem[iINDEX].elementType = getSMEType(s);

				label_FlowItem[iINDEX].onCondition = "onOK";
				label_FlowItem[iINDEX].nextEntity = "EXIT";
				iINDEX ++;
			}else{
				for(unsigned int i=0;i<counts-1;i++)
				{
					DOM_Node elem = children.item(i);
			
					DOMString elementName = elem.getNodeName();
					/**
					*/					
					if (
						elementName.equals("if") 	||
						elementName.equals("var") ||
						elementName.equals("ds") ||
						elementName.equals("file") ||			
						elementName.equals("sql") ||
						elementName.equals("assign") ||				
						elementName.equals("algorithm") ||				
						elementName.equals("log") ||				
						elementName.equals("sendmsg") ||			
						elementName.equals("sleep") ||
						elementName.equals("exit") ||
						elementName.equals("goto")
						)

					{
						String s;
						DOMString2CString(elementName,s);
						label_FlowItem[iINDEX].elementName = s;
						
						DOMString priorLabel = getNodeAttribute(elem,"label");
						DOMString2CString(priorLabel,s);
						label_FlowItem[iINDEX].priorEntity = s;

						label_FlowItem[iINDEX].elementType = getSMEType(s);
						
						label_FlowItem[iINDEX].onCondition = "onOK";
						
						DOM_Node nextNode = elem.getNextSibling();
						DOMString nextLabel = getNodeAttribute(nextNode,"label");
						DOMString2CString(nextLabel,s);
						label_FlowItem[iINDEX].nextEntity = s;
							
						iINDEX ++;
		
						if(i==counts-2){
							String s;
							DOM_Node lastNode = elem.getNextSibling();
							DOMString elemName = lastNode.getNodeName();
							DOMString2CString(elemName,s);
							label_FlowItem[iINDEX].elementName=s;
														
							DOMString lastLabel = getNodeAttribute(lastNode,"label");				
							DOMString2CString(lastLabel,s);
							label_FlowItem[iINDEX].priorEntity = s;	

							label_FlowItem[iINDEX].elementType = getSMEType(s);

							label_FlowItem[iINDEX].onCondition = "onOK";
							label_FlowItem[iINDEX].nextEntity = "EXIT";
							iINDEX ++;
						}//end if 
					}//end if
				}//end for
			}//end if
		}//end for

		for(DOM_Node child = startNode.getFirstChild();
			child != 0;
			child = child.getNextSibling()
			)
		{
			DOMString pNodeName = child.getNodeName();
			if  (
				pNodeName.equals("if") 	||
				pNodeName.equals("var") ||
				pNodeName.equals("ds") ||
				pNodeName.equals("file") ||			
				pNodeName.equals("sql") ||
				pNodeName.equals("assign") ||				
				pNodeName.equals("algorithm") ||				
				pNodeName.equals("log") ||				
				pNodeName.equals("sendmsg") ||			
				pNodeName.equals("sleep") ||
				pNodeName.equals("exit") ||
				pNodeName.equals("goto")
				)
			{
				/**
				<if>							//child
					<onTrue>					//eventNode
						<elem1/>					//afterEventOccured
					</onTrue>
					<onFalse>
						<elem2/>
					</onFalse>
					<onError>
						<elem3/>
					</onError>
				</if>
				if   onTrue(0)   elem1
				if   onFalse(1)  elem2
				if   onError(2)  elem3 
				*/
				DOM_NodeList events = child.getChildNodes();
				unsigned int eventsCount = events.getLength();         //多少个出口
				
				String sname;
				DOMString2CString(pNodeName,sname);

				DOMString priorLabel = getNodeAttribute(child,"label");
				String spLabel;
				DOMString2CString(priorLabel,spLabel);
				
				for(unsigned int i=0;i<eventsCount;i++)
				{
					DOM_Node eventNode = events.item(i);

					DOM_Node afterEventOccured = eventNode.getFirstChild();
					
					if(afterEventOccured!=0)
					{
						label_FlowItem[iINDEX].elementName = sname;		

						label_FlowItem[iINDEX].priorEntity = spLabel;
						
						label_FlowItem[iINDEX].elementType = getSMEType(spLabel);
						//事件出口
						DOMString eventName = eventNode.getNodeName();
						String s;
						DOMString2CString(eventName,s);
						label_FlowItem[iINDEX].onCondition = s;
													
						DOMString nextLabel = getNodeAttribute(afterEventOccured,"label");
						DOMString2CString(nextLabel,s);
						label_FlowItem[iINDEX].nextEntity = s;
		
						iINDEX ++;
					}
				}
			}else if(pNodeName.equals("procedure"))
			{
				/**
		    	<procedure label="proc_001" use="db1" name="proc1" active="TRUE">
		    		<param name="AAA" type="Input" value="AAA"/>
		    		<param name="BBB" type="Output" value="BBB"/>
		    		<param name="CCC" type="InputOutput" value="CCC"/>
		    		<onDBError>
		    			<log label="log_proc_0001" msg="DBError"/>
		    			<exit/>
		    		</onDBError>
		    		<onError>
		    			<log label="log_porc_0001" msg="Error"/>
		    			<exit/>
		    		</onError>
		    	</procedure>			
		    	
		    	procedure onDBError log
		    	procedure onError   log
				*/
				DOM_NodeList events = child.getChildNodes();
				unsigned int eventsCount = events.getLength();         //多少个出口
				
				String sname;
				DOMString2CString(pNodeName,sname);

				DOMString priorLabel = getNodeAttribute(child,"label");
				String spLabel;
				DOMString2CString(priorLabel,spLabel);
				
				for(unsigned int i=0;i<eventsCount;i++)
				{
					DOM_Node eventNode = events.item(i);

					if( !(eventNode.getNodeName().equals("param")) )
					{						
						DOM_Node afterEventOccured = eventNode.getFirstChild();
						if(afterEventOccured!=0)
						{
							label_FlowItem[iINDEX].elementName = sname;			

							label_FlowItem[iINDEX].priorEntity = spLabel;
							
							label_FlowItem[iINDEX].elementType = getSMEType(spLabel);
							//事件出口
							String s;
							DOMString eventName = eventNode.getNodeName();
							DOMString2CString(eventName,s);
							label_FlowItem[iINDEX].onCondition = s;
								
							DOMString nextLabel = getNodeAttribute(afterEventOccured,"label");
							DOMString2CString(nextLabel,s);
							label_FlowItem[iINDEX].nextEntity = s;
			
							iINDEX ++;
						}
					}
				}
			}else if(pNodeName.equals("recvmsg"))
			{
				/**
		    	<recvmsg label="RECV_01">            		
		        	<command name="cal" separator="*"/>
		            <inputparam name="type" type="INT"/>
		            <inputparam name="end" type="INT"/>
		            <onError>
		            	<log label="log111"/>
		            </onError>
		        </recvmsg>
		        recvmsg onError log
				*/
				DOM_NodeList events = child.getChildNodes();
				unsigned int eventsCount = events.getLength();         //多少个出口
				
				String sname;
				DOMString2CString(pNodeName,sname);

				DOMString priorLabel = getNodeAttribute(child,"label");
				String spLabel;
				DOMString2CString(priorLabel,spLabel);
				
				for(unsigned int i=0;i<eventsCount;i++)
				{
					DOM_Node eventNode = events.item(i);
					DOMString eventName = eventNode.getNodeName();
					if( ! ( (eventName.equals("command")) ||
							(eventName.equals("inputparam"))
						  )	)
					{
						DOM_Node afterEventOccured = eventNode.getFirstChild();
						
						if(afterEventOccured!=0)
						{
							label_FlowItem[iINDEX].elementName = sname;

							label_FlowItem[iINDEX].priorEntity = spLabel;
							
							label_FlowItem[iINDEX].elementType = getSMEType(spLabel);
	
							//事件出口
							DOMString eventName = eventNode.getNodeName();
							String s;
							DOMString2CString(eventName,s);
							label_FlowItem[iINDEX].onCondition = s;
								
							DOMString nextLabel = getNodeAttribute(afterEventOccured,"label");
							DOMString2CString(nextLabel,s);
							label_FlowItem[iINDEX].nextEntity = s;
			
							iINDEX ++;
						}
					}
				}
			}else if(
				//当前Node是分支
				pNodeName.equals("onTrue") ||				
				pNodeName.equals("onFalse") ||				
				pNodeName.equals("onDBError") ||				
				pNodeName.equals("onNOData") ||
				pNodeName.equals("onError")				
				)
			{
				DOM_NodeList children = child.getChildNodes();
				unsigned int counts = children.getLength();
				if(counts>0)
				{				
					for(unsigned int i=0;i<counts-1;i++)
					{
						DOM_Node elem = children.item(i);
						DOMString elementName = elem.getNodeName();
						String s;
						DOMString2CString(elementName,s);
						label_FlowItem[iINDEX].elementName = s;
						
						DOMString priorLabel = getNodeAttribute(elem,"label");
						DOMString2CString(priorLabel,s);
						label_FlowItem[iINDEX].priorEntity = s;
						
						label_FlowItem[iINDEX].elementType = getSMEType(s);

						label_FlowItem[iINDEX].onCondition = "onOK";
						
						DOM_Node nextNode = elem.getNextSibling();
						DOMString nextLabel = getNodeAttribute(nextNode,"label");
						DOMString2CString(nextLabel,s);
						label_FlowItem[iINDEX].nextEntity = s;
							
						iINDEX ++;
					}
				}
			}
			setupSMEFlow(child);
		}
	}catch(...){
		cout << "Error occured \n   Message: " << endl;
	    XMLPlatformUtils::Terminate();
		return 7;
	}
	return 0;
}

/**
为一个SMP中所有的独立元素创建SMEFlow
(1)如果是operation节点，则找出其所有的子节点，顺序加入flowItem
   其下各个节点之间的关系默认为是"onOK"
(2)如果不是，那么肯定是operation的子孙节点，依次取下一层
   的所有节点看是否是独立元素，如果是独立元素，则读入其
   子节点作为输入参数，每个子节点的第一个子节点则作为该
   输入参数下该节点的后继节点加入到FlowItem
(3)如果不是独立元素，则肯定是分支，顺序把所有的子节点全部列出
   其下各个节点之间的关系默认为是"onOK"
(4)如果元素是recvmsg或者procedure则需要把其中不是表示执行顺序
   的部分剥离开来，包括recvmsg的command和inputparam部分以及
   procedure的param部分
*/
int setupSMEFlow(DOM_Node startNode,int mode)
{
	try{
		/**
		所有的兄弟节点之间应该包含有一个默认的"onOK"的关系
		priorSMEID   onOK    nextSMEID
		element_1      
		element_2
		element_3
		...
		element_1 (onOK) element_2 (onOK) element_3...
		*/
		if(startNode.getNodeName().equals("DOCROOT"))
		{
			DOM_NodeList children = startNode.getChildNodes();
			unsigned int counts = children.getLength();
			DOM_Node lastNode = startNode.getLastChild();
			
			if(counts == 0){
				return 0;
			}else if(counts == 1){
				DOM_Node elem = startNode.getFirstChild();
				String s;
				DOMString elemName = elem.getNodeName();
				DOMString2CString(elemName,s);
				label_FlowItem[iINDEX].elementName = s;
				
				DOMString priorLabel = getNodeAttribute(elem,"label");
				DOMString2CString(priorLabel,s);
				label_FlowItem[iINDEX].priorEntity = s;
				
				label_FlowItem[iINDEX].onCondition = "onOK";
				label_FlowItem[iINDEX].nextEntity = "EXIT";
				iINDEX ++;
			}
			else{
				for(unsigned int i=0;i<counts-1;i++)
				{
					DOM_Node elem = children.item(i);
			
					DOMString elementName = elem.getNodeName();
					String s;
					DOMString2CString(elementName,s);
					label_FlowItem[iINDEX].elementName = s;
					
					DOMString priorLabel = getNodeAttribute(elem,"label");
					DOMString2CString(priorLabel,s);
					label_FlowItem[iINDEX].priorEntity = s;
					
					label_FlowItem[iINDEX].elementType = getSMEType(s);
					
					label_FlowItem[iINDEX].onCondition = "onOK";
					
					DOM_Node nextNode = elem.getNextSibling();
					DOMString nextLabel = getNodeAttribute(nextNode,"label");
					DOMString2CString(nextLabel,s);
					label_FlowItem[iINDEX].nextEntity = s;
						
					iINDEX ++;
					
					if(i==counts-2){
						String s;
						DOM_Node lastNode = elem.getNextSibling();
						DOMString elemName = lastNode.getNodeName();
						if(elemName.equals("goto")){
						}else{	
							DOMString2CString(elemName,s);
							label_FlowItem[iINDEX].elementName=s;
							
							DOMString lastLabel = getNodeAttribute(lastNode,"label");				
							DOMString2CString(lastLabel,s);
							label_FlowItem[iINDEX].priorEntity = s;	
	
							label_FlowItem[iINDEX].elementType = getSMEType(s);
							
							label_FlowItem[iINDEX].onCondition = "onOK";
							label_FlowItem[iINDEX].nextEntity = "EXIT";
							iINDEX ++;
						}
					}
				}
			}
		}

		for(DOM_Node child = startNode.getFirstChild();
			child != 0;
			child = child.getNextSibling()
			)
		{
			DOMString pNodeName = child.getNodeName();
			if  (
				pNodeName.equals("if") 	||
				pNodeName.equals("var") ||
				pNodeName.equals("ds") ||
				pNodeName.equals("file") ||			
				pNodeName.equals("sql") ||
				pNodeName.equals("assign") ||				
				pNodeName.equals("algorithm") ||				
				pNodeName.equals("log") ||				
				pNodeName.equals("sendmsg") ||			
				pNodeName.equals("exit") ||
				pNodeName.equals("sleep") ||
				pNodeName.equals("goto")
				)
			{
				/**
				<if>							//child
					<onTrue>					//eventNode
						<elem1/>					//afterEventOccured
					</onTrue>
					<onFalse>
						<elem2/>
					</onFalse>
					<onError>
						<elem3/>
					</onError>
				</if>
				if   onTrue   elem1
				if   onFalse  elem2
				if   onError  elem3 
				*/
				DOM_NodeList events = child.getChildNodes();
				unsigned int eventsCount = events.getLength();         //多少个出口
				
				String sname;
				DOMString2CString(pNodeName,sname);

				DOMString priorLabel = getNodeAttribute(child,"label");
				String spLabel;
				DOMString2CString(priorLabel,spLabel);
				
				for(unsigned int i=0;i<eventsCount;i++)
				{
					DOM_Node eventNode = events.item(i);

					DOM_Node afterEventOccured = eventNode.getFirstChild();
					
					if(afterEventOccured!=0)
					{
						label_FlowItem[iINDEX].elementName = sname;		
						label_FlowItem[iINDEX].priorEntity = spLabel;
						
						label_FlowItem[iINDEX].elementType = getSMEType(spLabel);
						//事件出口
						DOMString eventName = eventNode.getNodeName();
						String s;
						DOMString2CString(eventName,s);
						label_FlowItem[iINDEX].onCondition = s;
							
						DOMString nextLabel = getNodeAttribute(afterEventOccured,"label");
						DOMString2CString(nextLabel,s);
						label_FlowItem[iINDEX].nextEntity = s;
		
						iINDEX ++;
					}
				}
			}
			else if(pNodeName.equals("procedure"))
			{
				/**
		    	<procedure label="proc_001" use="db1" name="proc1" active="TRUE">
		    		<param name="AAA" type="Input" value="AAA"/>
		    		<param name="BBB" type="Output" value="BBB"/>
		    		<param name="CCC" type="InputOutput" value="CCC"/>
		    		<onDBError>
		    			<log label="log_proc_0001" msg="DBError"/>
		    			<exit/>
		    		</onDBError>
		    		<onError>
		    			<log label="log_porc_0001" msg="Error"/>
		    			<exit/>
		    		</onError>
		    	</procedure>			
		    	
		    	procedure onDBError log
		    	procedure onError   log
				*/
				DOM_NodeList events = child.getChildNodes();
				unsigned int eventsCount = events.getLength();         //多少个出口
				
				String sname;
				DOMString2CString(pNodeName,sname);

				DOMString priorLabel = getNodeAttribute(child,"label");
				String spLabel;
				DOMString2CString(priorLabel,spLabel);
				
				for(unsigned int i=0;i<eventsCount;i++)
				{
					DOM_Node eventNode = events.item(i);

					if( !(eventNode.getNodeName().equals("param")) )
					{						
						DOM_Node afterEventOccured = eventNode.getFirstChild();
						if(afterEventOccured!=0)
						{
							label_FlowItem[iINDEX].elementName = sname;			
							label_FlowItem[iINDEX].priorEntity = spLabel;
							
							label_FlowItem[iINDEX].elementType = getSMEType(spLabel);
							//事件出口
							String s;
							DOMString eventName = eventNode.getNodeName();
							DOMString2CString(eventName,s);
							label_FlowItem[iINDEX].onCondition = s;
								
							DOMString nextLabel = getNodeAttribute(afterEventOccured,"label");
							DOMString2CString(nextLabel,s);
							label_FlowItem[iINDEX].nextEntity = s;
			
							iINDEX ++;
						}
					}
				}
			}else if(pNodeName.equals("recvmsg"))
			{
				/**
		    	<recvmsg label="RECV_01">            		
		        	<command name="cal" separator="*"/>
		            <inputparam name="type" type="INT"/>
		            <inputparam name="end" type="INT"/>
		            <onError>
		            	<log label="log111"/>
		            </onError>
		        </recvmsg>
		        recvmsg onError log
				*/
				DOM_NodeList events = child.getChildNodes();
				unsigned int eventsCount = events.getLength();         //多少个出口
				
				String sname;
				DOMString2CString(pNodeName,sname);

				DOMString priorLabel = getNodeAttribute(child,"label");
				String spLabel;
				DOMString2CString(priorLabel,spLabel);
				
				for(unsigned int i=0;i<eventsCount;i++)
				{
					DOM_Node eventNode = events.item(i);
					DOMString eventName = eventNode.getNodeName();
					if( ! ( (eventName.equals("command")) ||
							(eventName.equals("inputparam"))
						  )	)
					{
						DOM_Node afterEventOccured = eventNode.getFirstChild();
						
						if(afterEventOccured!=0)
						{
							label_FlowItem[iINDEX].elementName = sname;
							label_FlowItem[iINDEX].priorEntity = spLabel;
							
							label_FlowItem[iINDEX].elementType = getSMEType(spLabel);
							//事件出口
							DOMString eventName = eventNode.getNodeName();
							String s;
							DOMString2CString(eventName,s);
							label_FlowItem[iINDEX].onCondition = s;
								
							DOMString nextLabel = getNodeAttribute(afterEventOccured,"label");
							DOMString2CString(nextLabel,s);
							label_FlowItem[iINDEX].nextEntity = s;
			
							iINDEX ++;
						}
					}
				}
			}
			else if(pNodeName.equals("dllcall"))
			{
				/**
				增加DLL支持，通过调用DLL函数扩充系统的能力。
				<dllcall function="int2string" library="/usr/lib/libutil.so">
					<param name="a" type="INT" type="IN" value="123"/>
					<param name="b" type="STRING" type="OUT" value="@result" />
					<onOK>
					
					</onOK>
					<onError>
					
					</onError>
				</dllcall>
				*/
				DOM_NodeList events = child.getChildNodes();
				unsigned int eventsCount = events.getLength();
				
				String sname;
				DOMString2CString(pNodeName,sname);

				DOMString priorLabel = getNodeAttribute(child,"label");
				String spLabel;
				DOMString2CString(priorLabel,spLabel);
				
				for(unsigned int i=0;i<eventsCount;i++)
				{
					DOM_Node eventNode = events.item(i);

					if( !(eventNode.getNodeName().equals("param")) )
					{						
						DOM_Node afterEventOccured = eventNode.getFirstChild();
						if(afterEventOccured!=0)
						{
							label_FlowItem[iINDEX].elementName = sname;			
							label_FlowItem[iINDEX].priorEntity = spLabel;
							
							label_FlowItem[iINDEX].elementType = getSMEType(spLabel);
							//事件出口
							String s;
							DOMString eventName = eventNode.getNodeName();
							DOMString2CString(eventName,s);
							label_FlowItem[iINDEX].onCondition = s;
								
							DOMString nextLabel = getNodeAttribute(afterEventOccured,"label");
							DOMString2CString(nextLabel,s);
							label_FlowItem[iINDEX].nextEntity = s;
			
							iINDEX ++;
						}
					}
				}
			}
			else if(pNodeName.equals("onError"))
			{
				if(child.getParentNode().getNodeName().equals("if"))
				{
					DOM_NodeList children = child.getChildNodes();
					unsigned int counts = children.getLength();
					if(counts==1)
					{
						DOM_Node elem = children.item(0);
						if(elem.getNodeName().equals("goto") || elem.getNodeName().equals("if"))
						{
							
						}else{
							DOMString nextNodeLabel = getNextNodeName(elem);
							
							DOMString elementName = elem.getNodeName();
							String s;
							DOMString2CString(elementName,s);
							label_FlowItem[iINDEX].elementName = s;
							
							DOMString priorLabel = getNodeAttribute(elem,"label");
							DOMString2CString(priorLabel,s);
							label_FlowItem[iINDEX].priorEntity = s;
							
							label_FlowItem[iINDEX].elementType = getSMEType(s);
		
							label_FlowItem[iINDEX].onCondition = "onOK";
							
							DOMString2CString(nextNodeLabel,s);
							label_FlowItem[iINDEX].nextEntity = s;
														
							iINDEX ++;
						}
					}
					else if(counts==2)
					{
						DOM_Node elem = children.item(0);
				
						{							
							DOMString elementName = elem.getNodeName();
							String s;
							DOMString2CString(elementName,s);
							label_FlowItem[iINDEX].elementName = s;
							
							DOMString priorLabel = getNodeAttribute(elem,"label");
							DOMString2CString(priorLabel,s);
							label_FlowItem[iINDEX].priorEntity = s;
							
							label_FlowItem[iINDEX].elementType = getSMEType(s);
		
							label_FlowItem[iINDEX].onCondition = "onOK";
							
							DOM_Node nextNode = elem.getNextSibling();
							DOMString nextLabel = getNodeAttribute(nextNode,"label");
							DOMString2CString(nextLabel,s);
							label_FlowItem[iINDEX].nextEntity = s;
														
							iINDEX ++;
							if(nextNode.getNodeName().equals("goto")) break;
							
							DOMString nextNodeLabel = getNextNodeName(nextNode);
							String snext;
							DOMString2CString(nextNodeLabel,snext);
							label_FlowItem[iINDEX].priorEntity = s;
							label_FlowItem[iINDEX].elementType = getSMEType(s);
							label_FlowItem[iINDEX].onCondition = "onOK";
							label_FlowItem[iINDEX].nextEntity  = snext;
												
							iINDEX ++;
						}
					}
					else if(counts>2)
					{				
						for(unsigned int i=0;i<counts-1;i++)
						{
							DOM_Node elem = children.item(i);
					
							if(elem.getNodeName().equals("goto") || elem.getNodeName().equals("if"))
							{}else{
								DOMString elementName = elem.getNodeName();
								String s;
								DOMString2CString(elementName,s);
								label_FlowItem[iINDEX].elementName = s;
								
								DOMString priorLabel = getNodeAttribute(elem,"label");
								DOMString2CString(priorLabel,s);
								label_FlowItem[iINDEX].priorEntity = s;
								
								label_FlowItem[iINDEX].elementType = getSMEType(s);
		
								label_FlowItem[iINDEX].onCondition = "onOK";
								
								DOM_Node nextNode = elem.getNextSibling();
								DOMString nextLabel = getNodeAttribute(nextNode,"label");
								DOMString2CString(nextLabel,s);
								label_FlowItem[iINDEX].nextEntity = s;
		
								iINDEX ++;
								if(nextNode.getNodeName().equals("goto")) break;
								
								if(i==counts-2)
								{
									String snext;
									DOMString nextNodeLabel = getNextNodeName(nextNode);
									DOMString2CString(nextNodeLabel,snext);
									
									label_FlowItem[iINDEX].priorEntity = s;
									label_FlowItem[iINDEX].elementType = getSMEType(s);
									label_FlowItem[iINDEX].onCondition = "onOK";
									label_FlowItem[iINDEX].nextEntity  = snext;
														
									iINDEX ++;
								}							
							}
						}
					}
				}else{
					DOM_NodeList children = child.getChildNodes();
					unsigned int counts = children.getLength();
	
					if(counts>0)
					{				
						for(unsigned int i=0;i<counts-1;i++)
						{
							DOM_Node elem = children.item(i);
					
							DOMString elementName = elem.getNodeName();
							String s;
							DOMString2CString(elementName,s);
							label_FlowItem[iINDEX].elementName = s;
							
							DOMString priorLabel = getNodeAttribute(elem,"label");
							DOMString2CString(priorLabel,s);
							label_FlowItem[iINDEX].priorEntity = s;
							
							label_FlowItem[iINDEX].elementType = getSMEType(s);
	
							label_FlowItem[iINDEX].onCondition = "onOK";
							
							DOM_Node nextNode = elem.getNextSibling();
							DOMString nextLabel = getNodeAttribute(nextNode,"label");
							DOMString2CString(nextLabel,s);
							label_FlowItem[iINDEX].nextEntity = s;
								
							iINDEX ++;
						}
					}
				}
			}						
			else if(pNodeName.equals("onTrue") || pNodeName.equals("onFalse"))
			{
				DOM_NodeList children = child.getChildNodes();
				unsigned int counts = children.getLength();
				
				if(counts==1)
				{
					DOM_Node elem = children.item(0);
					if(elem.getNodeName().equals("goto") || elem.getNodeName().equals("if"))
					{
						
					}else{
						DOMString nextNodeLabel = getNextNodeName(elem);
						
						DOMString elementName = elem.getNodeName();
						String s;
						DOMString2CString(elementName,s);
						label_FlowItem[iINDEX].elementName = s;
						
						DOMString priorLabel = getNodeAttribute(elem,"label");
						DOMString2CString(priorLabel,s);
						label_FlowItem[iINDEX].priorEntity = s;
						
						label_FlowItem[iINDEX].elementType = getSMEType(s);
	
						label_FlowItem[iINDEX].onCondition = "onOK";
						
						DOMString2CString(nextNodeLabel,s);
						label_FlowItem[iINDEX].nextEntity = s;
													
						iINDEX ++;
					}
				}
				else if(counts==2)
				{
					DOM_Node elem = children.item(0);
			
					if(elem.getNodeName().equals("goto") || elem.getNodeName().equals("if"))
					{
					}else{
						DOMString elementName = elem.getNodeName();
						String s;
						DOMString2CString(elementName,s);
						label_FlowItem[iINDEX].elementName = s;
						
						DOMString priorLabel = getNodeAttribute(elem,"label");
						DOMString2CString(priorLabel,s);
						label_FlowItem[iINDEX].priorEntity = s;
						
						label_FlowItem[iINDEX].elementType = getSMEType(s);
	
						label_FlowItem[iINDEX].onCondition = "onOK";
						
						DOM_Node nextNode = elem.getNextSibling();
						DOMString nextLabel = getNodeAttribute(nextNode,"label");
						DOMString2CString(nextLabel,s);
						label_FlowItem[iINDEX].nextEntity = s;
													
						iINDEX ++;
						if(nextNode.getNodeName().equals("goto")) break;
						
						DOMString nextNodeLabel = getNextNodeName(nextNode);
						String snext;
						DOMString2CString(nextNodeLabel,snext);
						label_FlowItem[iINDEX].priorEntity = s;
						label_FlowItem[iINDEX].elementType = getSMEType(s);
						label_FlowItem[iINDEX].onCondition = "onOK";
						label_FlowItem[iINDEX].nextEntity  = snext;
											
						iINDEX ++;
					}
				}
				else if(counts>2)
				{				
					for(unsigned int i=0;i<counts-1;i++)
					{
						DOM_Node elem = children.item(i);
						
						if(elem.getNodeName().equals("goto") || elem.getNodeName().equals("if"))
						{}else{
							DOMString elementName = elem.getNodeName();
							String s;
							DOMString2CString(elementName,s);
							label_FlowItem[iINDEX].elementName = s;
							
							DOMString priorLabel = getNodeAttribute(elem,"label");
							DOMString2CString(priorLabel,s);
							label_FlowItem[iINDEX].priorEntity = s;
							
							label_FlowItem[iINDEX].elementType = getSMEType(s);
	
							label_FlowItem[iINDEX].onCondition = "onOK";
							
							DOM_Node nextNode = elem.getNextSibling();
							DOMString nextLabel = getNodeAttribute(nextNode,"label");
							DOMString2CString(nextLabel,s);
							label_FlowItem[iINDEX].nextEntity = s;
	
							iINDEX ++;
							
							if(nextNode.getNodeName().equals("goto")) break;
							
							if(i==counts-2)
							{
								String snext;
								DOMString nextNodeLabel = getNextNodeName(nextNode);
								DOMString2CString(nextNodeLabel,snext);
								
								label_FlowItem[iINDEX].priorEntity = s;
								label_FlowItem[iINDEX].elementType = getSMEType(s);
								label_FlowItem[iINDEX].onCondition = "onOK";
								label_FlowItem[iINDEX].nextEntity  = snext;
													
								iINDEX ++;
							}							
						}
					}
				}
			}
			else if(pNodeName.equals("onDBError") || pNodeName.equals("onNOData"))
			{
				DOM_NodeList children = child.getChildNodes();
				unsigned int counts = children.getLength();

				if(counts>0)
				{				
					for(unsigned int i=0;i<counts-1;i++)
					{
						DOM_Node elem = children.item(i);
				
						DOMString elementName = elem.getNodeName();
						String s;
						DOMString2CString(elementName,s);
						label_FlowItem[iINDEX].elementName = s;
						
						DOMString priorLabel = getNodeAttribute(elem,"label");
						DOMString2CString(priorLabel,s);
						label_FlowItem[iINDEX].priorEntity = s;
						
						label_FlowItem[iINDEX].elementType = getSMEType(s);

						label_FlowItem[iINDEX].onCondition = "onOK";
						
						DOM_Node nextNode = elem.getNextSibling();
						DOMString nextLabel = getNodeAttribute(nextNode,"label");
						DOMString2CString(nextLabel,s);
						label_FlowItem[iINDEX].nextEntity = s;
							
						iINDEX ++;
					}
				}
			}
			setupSMEFlow(child,1);
		}
	}catch(...){
		cout << "Error occured \n   Message: " << endl;
	    XMLPlatformUtils::Terminate();
		return 7;
	}
	return 0;
}

DOMString getNextNodeName(DOM_Node startNode)
{
	DOM_Node tempNode,parentSibling,parentNode,grandSibling;
	grandSibling = startNode.getParentNode().getParentNode().getNextSibling();
	if(grandSibling!=0)	return getNodeAttribute(grandSibling,"label");
	else{
		parentNode = startNode.getParentNode();
		do{
			if(	parentNode.getNodeName().equals("onTrue") ||
				parentNode.getNodeName().equals("onFalse") ||
				parentNode.getNodeName().equals("onError")
			)
			{
				parentNode = parentNode.getParentNode();
			}else{
				if(parentNode.getNodeName().equals("DOCROOT")) return "EXIT";
				parentSibling = parentNode.getNextSibling();
				if(parentSibling!=0) return getNodeAttribute(parentSibling,"label");
				else parentNode = parentNode.getParentNode();
			}
		}while(1);		
	}
}

void clear()
{
    for(unsigned int l=0;l<iINDEX;l++){
		label_FlowItem[l].priorEntity = "";
		label_FlowItem[l].onCondition = "";
		label_FlowItem[l].nextEntity = "";
	}
	iINDEX = 1;
}

void showSMEFlow()
{
//	cout << "\n\nelementName\telementType\tpriorEntity\tonCondition\tnextEntity\n" << endl;
	cout << "\n\nelementType\tpriorEntity\tonCondition\tnextEntity\n" << endl;
    for(unsigned int l=0;l<iINDEX;l++){
	//	cout <<label_FlowItem[l].elementName << "\t" 
		cout<< label_FlowItem[l].elementType << "\t" << label_FlowItem[l].priorEntity << "(" 
			<< getSMEID(label_FlowItem[l].priorEntity) << ")\t" 
			<< label_FlowItem[l].onCondition << "("
			<< getEventID(label_FlowItem[l].elementType,label_FlowItem[l].onCondition) << ")\t" 
			<< label_FlowItem[l].nextEntity << "("
			<< getSMEID(label_FlowItem[l].nextEntity) << ")" << endl;
	}
}

void writeToFile(DOM_Document doc)
{
	try{
		/**
		fstream file;
		file.open("e:\\test\\testPPP.xml",ios::out);
		file << doc;
		file << flush;
		*/
	}	
    catch(const XMLException& toCatch)
    {
        cout << "Error during Xerces-c Initialization.\n"
             << "  Exception message:"
             << DOMString(toCatch.getMessage()) << endl;
	}
}

/**
如果节点类型是TEXT_NODE,那么其值的获取是按照子节点访问的方式来获得的，而不是节点属性
*/
void getTextValue(DOM_Node mNode)
{
//	cout << "current TEXT_NODE = " << mNode.getNodeName() << " value = " << mNode.getNodeValue() << endl;
	DOMString retValue = "";
	DOM_NodeList nst=mNode.getChildNodes();
	for(unsigned int i=0;i<nst.getLength();i++)
	{
		DOM_Node n=nst.item(i);
		if(n.getNodeType() == n.TEXT_NODE)
		{
			retValue = n.getNodeValue();
//			cout << retValue << endl;
			if(retValue.equals("")) continue;
			//else retValue.println();
			else cout << n.getNodeName() << "'s value = " << retValue << endl;
		}
	}
}

/**
show all Element_Node's name and attribute name and value
@param startNode DOM_Node 
*/
void showDOMTree(DOM_Node startNode)
{
	for (DOM_Node mychild = startNode.getFirstChild();mychild != 0;mychild = mychild.getNextSibling())
	{
		unsigned int pNodeType = mychild.getNodeType();
		DOMString  pNodeName = mychild.getNodeName();
//		DOMString  pNodeValue = mychild.getNodeValue();


		if (pNodeType == mychild.TEXT_NODE)
		{
			/**
			DOM_Node pNode = mychild.getParentNode();
			getTextValue(pNode);
			*/
		}
		if (pNodeType == mychild.ELEMENT_NODE) 
		{	
			cout << "### " << pNodeName << "\t" << pNodeType << " ### " <<endl;
			DOM_NamedNodeMap startAttr = mychild.getAttributes();
			for (unsigned int i = 0; i < startAttr.getLength(); i++) 
			{
				DOM_Node attr = startAttr.item(i);
				DOMString sNodeName = attr.getNodeName();
				DOMString sNodeValue = attr.getNodeValue();
				cout << "Attribute: " << sNodeName << " = " << sNodeValue << endl;
			}  
			cout << "########################\n" << endl;
		}
		showDOMTree(mychild);		
	}
}

SMPID getSMPID(String smpName)
{
    MAP_STR2INT::iterator itr;
	itr = SMPName2ID.find(smpName);
	if( itr!=SMPName2ID.end() )
	{
		return (*itr).second;
	}else{
		return 0;
	}
}

/**
SMP已经创建成功，修改其成员变量
*/
int createSMP(DOM_Node startNode,CSMP* psmp)
{
	/**
	以mydoc树上的smp元素为单位，为其中的独立元素添加ID属性,
	ID号从1000开始，如果添加ID失败则返回,程序不能正常执行
	添加成功后则对新生成的具有ID属性的DOMTree进行操作。
	*/
	DOM_Element smpRoot;
	try{    	
		smpRoot = mydoc.createElement("DOCROOT");
	}
	catch (const DOM_DOMException& e)
	{
		cout << "An error occured during create the RootElement \n   Message: "
			<< DOMString(e.msg) << endl;
	    XMLPlatformUtils::Terminate();
		return 7;
	}
	catch (...)
	{
		cout << "\nUnexpected exception during create the RootElement \n ";
		XMLPlatformUtils::Terminate();
		return 4;
    }

	//为每个smp建立一个DOMTree
	//if(IDThrough(startNode,smpRoot)>0)
	if(IDThrough(startNode,smpRoot,1)>0)
	{
		XMLPlatformUtils::Terminate();
		return 7;
	}

	//showDOMTree(smpRoot);
	
	/**
	创建SMESet
	*/
	if(createSME(smpRoot,psmp)>0) return 7;
	else{
		//为每个smp创建一个出口元素
		CSME* tempexit = psmp->createSME(SME_EXIT,EXITID);
		CExit* pexit = 	dynamic_cast<CExit*>(tempexit);
		CSMESet* psmes = psmp->getSMESet();
		psmes->addSME(EXITID,pexit);
	}
		
	//创建SMEFlow,每个SMP的元素都是从1000开始编号
	iINDEX = 1;
	STARTID = 1000;
	//if(setupSMEFlow(smpRoot)>0) return 7;
	if(setupSMEFlow(smpRoot,1)>0) return 7;
	else createSMEFlow(psmp);

	return 0;
}

/**
创建SMPFlow,根据SMPRelation中描述的节点之间的关系
用SMPFlowItem表示，name->ID的对应关系在哈希表中获得
@param startNode DOM_Node
<psmp name = "111">
    <follow name = "111" receivemsg = "1"/>
    <follow name = "222" receivemsg = "2"/>
    <follow name = "333" receivemsg = "3"/>
</psmp>

typedef struct{
        SMPID   cursmpid;
        char    msg[SM_LENGTH];
        SMPID   nextsmpid;
}

  0          ""    smp_a      <-----BEGIN.  
  smp_a     "xx"   smp_b
  smp_b     "xx"   smp_c
  smp_c      ""    0          <-----END.

*/
int setupSMPFlow(DOM_Node startNode,CService* pserv)
{
	//String startSMPName = findStartNodeName(startNode.getParentNode());
	int flowIndex = 0;

	try{
		CSMPFlow* psmpFlow = pserv->getSMPFlow();
		//创建入口,startNode=smprelation
		String startSMPName = findStartNodeName(startNode);
		SMPFLOW_ITEM* startItem = new SMPFLOW_ITEM();
		memset(startItem,0x00,sizeof(SMPFLOW_ITEM));
		startItem->cursmpid = 0;
		startItem->msg[0] = '\0';
		startItem->nextsmpid = getSMPID(startSMPName);
		psmpFlow->addItem(flowIndex,startItem);
		flowIndex ++;
		
cout << "\n\n####  THE SMP RELATION IS  ###" << endl;
cout << "cursmpid\tmsg\tnextsmpid " << endl;	
		
cout << startItem->cursmpid << "\t" << startItem->msg << "\t" << startItem->nextsmpid << endl;
		DOMString cursmp,nextsmp,recvmsg;
		
		// startNode = smpRelation
		DOM_NodeList smpRela = startNode.getChildNodes();
		unsigned int smpCounts = smpRela.getLength();
		
		for(unsigned int i=0;i<smpCounts;i++)
		{
			//以下处理每个表示smp关系的节点
			if(smpRela.item(i).getNodeType() == startNode.ELEMENT_NODE)
			{
				//获得smp节点的名字
				DOM_Node psmpnode = smpRela.item(i);
				DOM_NamedNodeMap smpAttr = psmpnode.getAttributes();
				
				if(getNodeAttribute(psmpnode,"flag").equals("END"))
				{
					DOMString endsmp = getNodeAttribute(psmpnode,"name");
					String s;
					DOMString2CString(endsmp,s);
					SMPFLOW_ITEM* endItem = new SMPFLOW_ITEM();
					memset(endItem,0x00,sizeof(SMPFLOW_ITEM));
					endItem->cursmpid = getSMPID(s);
					endItem->msg[0] = '\0';
					endItem->nextsmpid = 0;
					psmpFlow->addItem(flowIndex,endItem);							
cout << endItem->cursmpid << "\t" << endItem->msg << "\t" << endItem->nextsmpid << endl;
					flowIndex ++;		
				}
				
				/**
				for(unsigned int j=0;j<smpAttr.getLength();j++)
				{
					if((smpAttr.item(j).getNodeName()).equals("name")) cursmp = smpAttr.item(j).getNodeValue();
				}
				*/
				cursmp = getNodeAttribute(psmpnode,"name");
				
				//获得跟一个smp相关的所有follow项
				DOM_NodeList followNodeList = psmpnode.getChildNodes();
				unsigned int followCounts = followNodeList.getLength();
		
				for(unsigned int l=0;l<followCounts;l++)
				{
					DOM_Node followNode = followNodeList.item(l);
					if(followNode.getNodeType()==followNode.ELEMENT_NODE)
					{
						//DOM_NamedNodeMap smpFlowAttr = followNode.getAttributes();
						
						nextsmp = getNodeAttribute(followNode,"name");
						recvmsg = getNodeAttribute(followNode,"receivemsg");
						
						/**
						for (unsigned int k = 0; k < smpFlowAttr.getLength(); k++) 
						{
							DOM_Node attr = smpFlowAttr.item(k);
							DOMString name = attr.getNodeName();
							DOMString value = attr.getNodeValue();
			
							//handle name and value here
							if(name.equals("name"))	nextsmp = value;							
							if(name.equals("receivemsg")) recvmsg = value;
						}//end for
						*/
			
						SMPFLOW_ITEM* pItem = new SMPFLOW_ITEM();
						memset(pItem,0x00,sizeof(SMPFLOW_ITEM));
						String s;
						DOMString2CString(cursmp,s);
						//item1--获得SMP的ID
						pItem->cursmpid = getSMPID(s);
			
						char msg[SM_LENGTH];
						memset(msg,0,SM_LENGTH);
						DOMString2String(recvmsg,msg);
						
						//item2--receivemsg
						pItem->msg = msg;
						
						//item3--nextsmp
						DOMString2CString(nextsmp,s);
						pItem->nextsmpid = getSMPID(s);
		
cout << pItem->cursmpid << "\t" << pItem->msg << "\t" << pItem->nextsmpid << endl;
		
						psmpFlow->addItem(flowIndex,pItem);
		
						flowIndex ++;
					}//end if
				}//end for
			}//end if
		}//end for
cout << "################################" << endl;
	}catch(...)
	{
		cout << "Error occured \n   Message: " << endl;
	    XMLPlatformUtils::Terminate();
		return 7;
	}
cout << flowIndex << " smpflow item's has been added " << endl;
	return 0;
}

String findStartNodeName(DOM_Node startNode)
{
	DOM_NodeList dnl = startNode.getChildNodes();
	unsigned int counts = dnl.getLength();
	
	for(unsigned int i=0;i<counts;i++)
	{
		DOM_Node smpnode = dnl.item(i);
		DOMString  pNodeName = smpnode.getNodeName();

		if(pNodeName.equals("psmp"))
		{	
			DOMString isEntrance = getNodeAttribute(smpnode,"flag");
			if(isEntrance.equals("START"))
			{
				String s;
				DOMString entranceSMPName = getNodeAttribute(smpnode,"name");
				DOMString2CString(entranceSMPName,s);
				return s;
			}//end if
		}//end if
	}//end for
}

DOMString findStartNodeDOMName(DOM_Node startNode)
{
	DOM_NodeList dnl = startNode.getChildNodes();
	unsigned int counts = dnl.getLength();
	
	for(unsigned int i=0;i<counts;i++)
	{
		DOM_Node smpnode = dnl.item(i);
		DOMString  pNodeName = smpnode.getNodeName();

		if(pNodeName.equals("psmp"))
		{	
			DOMString isEntrance = getNodeAttribute(smpnode,"flag");
			if(isEntrance.equals("START"))
			{
				DOMString entranceSMPName = getNodeAttribute(smpnode,"name");
				return entranceSMPName;
			}//end if
		}//end if
	}//end for
}

/**
get the value of the specified AttributeName
@param node DOM_Node appointed the node
@param attName DOMString attached with what attribute we want to get
@return DOMString 
*/
DOMString getNodeAttribute(DOM_Node node,DOMString attName)
{
	DOMString retValue = "";	
	try {	
		DOM_NamedNodeMap startAttr = node.getAttributes();

		//如果是exit元素，返回"EXIT"表示退出
		DOMString name = node.getNodeName();
		if(name.equals("exit"))	 return "EXIT";
		if(name.equals("smpexit")) return "SMPEXIT";
	
		//否则返回节点具有的属性值
		for (unsigned int i = 0; i < startAttr.getLength(); i++) 
		{
			DOM_Node attr = startAttr.item(i);
			if(attr.getNodeName().equals(attName))	return attr.getNodeValue();
		}
	}catch(...){
		cout << "Exception" << endl;
		return retValue;
	}	
	return retValue;
}

/**
创建SME,设置属性
@7param startNode DOM_Node ,element_node used to new objects
@param psmp CSMP* 
*/
int createSME(DOM_Node startNode,CSMP* psmp)
{
	//得到已经创建的smp中的SMESet的指针
	CSMESet* psmes = psmp->getSMESet();
	
	try{
		for(DOM_Node mychild = startNode.getFirstChild();
			mychild!=0;
			mychild = mychild.getNextSibling())
		{
			unsigned int pNodeType = mychild.getNodeType();
			DOMString  pNodeName = mychild.getNodeName();
			DOMString smeid = getNodeAttribute(mychild,"itemid");
//			DOMString smelabel = getNodeAttribute(mychild,"label");
			//处理ID			
			String s;
			DOMString2CString(smeid,s);
			int sid = atoi(s.c_str());
			
//####################################
			if(pNodeName.equals("if"))
			{									
				CSME* tempif = psmp->createSME(SME_IF,sid);
				CIf* thisif = dynamic_cast<CIf*>(tempif);
				
				DOMString condition = getNodeAttribute(mychild,"condition");	
				String s;
				DOMString2CString(condition,s);
				//setCondition(String condition);
				thisif->setCondition(s);
								
				//thisif->debug();
				psmes->addSME((SMEID)sid,thisif);				
			
			}
			else if(pNodeName.equals("var"))
			{
				//创建var元素
				//CVar* thisvar = new CVar(sid,pVars);
				CSME* tempvar = psmp->createSME(SME_VAR,sid);
				CVar* thisvar = dynamic_cast<CVar*>(tempvar);
				

				//setExpress(String name, String strType, String strValue)
				DOMString varname = getNodeAttribute(mychild,"name");	
				DOMString vartype = getNodeAttribute(mychild,"type");	
				DOMString varvalue = getNodeAttribute(mychild,"value");	
				
				String s1,s2,s3;				
				DOMString2CString(varname,s1);
				DOMString2CString(vartype,s2);
				DOMString2CString(varvalue,s3);
				
				thisvar->setExpress(s1,s2,s3);

				//thisvar->debug();
				psmes->addSME((SMEID)sid,thisvar);				
			}
			else if(pNodeName.equals("ds"))
			{
				//CDS* thisds = new CDS(sid,pVars);
				CSME* tempds = psmp->createSME(SME_DS,sid);
				CDS* thisds = dynamic_cast<CDS*>(tempds);

				//DOMString dstype = getNodeAttribute(mychild,"type");	
				String s;

				//数据源类型			
				//if(dstype.equals("database"))			//如果是数据库
				/**
				void setUser(String strUser);
				void setPass(String strPass);
				void setDB(String strDB);
				void setHost(String strHost);
				void setPort(UINT   nPort);
				*/
				//设置用户名
				DOMString usr = getNodeAttribute(mychild,"usr");
				DOMString2CString(usr,s);
				thisds->setUser(s);
										
				//设置密码
				DOMString passwd = getNodeAttribute(mychild,"passwd");
				DOMString2CString(passwd,s);
				thisds->setPass(s);

				//设置连接串
				DOMString connectstr = getNodeAttribute(mychild,"connectstr");
				DOMString2CString(connectstr,s);
				
				//数据库名称
				DOMString db = getNodeAttribute(mychild,"dbname");
				DOMString2CString(db,s);
				thisds->setDB(s);
				
				//主机名
				DOMString host = getNodeAttribute(mychild,"host");
				DOMString2CString(host,s);
				thisds->setHost(s);
				
				//端口
				DOMString port = getNodeAttribute(mychild,"port");
				DOMString2CString(port,s);
				thisds->setPort(atoi(s.c_str()));
				
				/**
				else if(dstype.equals("manual"))
				{
					//如果是手工输入
				}
				*/
				//thisds->debug();	
				psmes->addSME((SMEID)sid,thisds);
			}
			else if(pNodeName.equals("file"))
			{
				//CFile* thisfile = new CFile(sid,pVars);
				CSME* tempfile = psmp->createSME(SME_FILE,sid);
				CFile* thisfile = dynamic_cast<CFile*>(tempfile);
				
				DOMString filename = getNodeAttribute(mychild,"filename");
				DOMString to = getNodeAttribute(mychild,"to");
				DOMString encode = getNodeAttribute(mychild,"encode");
				/**
				void   setFileName(String& filename);
				void   setToVarName(String& varname);
				void   setDecode(String& code);
				*/
				String s;
				DOMString2CString(filename,s);
				thisfile->setFileName(s);
								
				DOMString2CString(to,s);
				thisfile->setToVarName(s);
				
				DOMString2CString(encode,s);
				thisfile->setEncode(s);
				
				//thisfile->debug();					
				psmes->addSME((SMEID)sid,thisfile);
			}
			else if(pNodeName.equals("sql"))
			{
				//CSQL* thissql = new CSQL(sid,pVars);
				CSME*  tempsql = psmp->createSME(SME_SQL,sid);
				CSQL* thissql = dynamic_cast<CSQL*>(tempsql);

				DOMString useds = getNodeAttribute(mychild,"use");
				DOMString sqlstr = getNodeAttribute(mychild,"execsql");
				
				/**
				void setSQL(String &strSQL);   
				void BindDS(CDS *pDS){ m_pDS = pDS; }
				*/
				String s;
				DOMString2CString(useds,s);
				SMEID dsID = getSMEID(s);
				PCSME pSme;
				if(psmp->getSMESet()->getSME(dsID,pSme))
					thissql->BindDS((CDS*)pSme);
								
				DOMString2CString(sqlstr,s);
				thissql->setSQL(s);
	
				//thissql->debug();	
				psmes->addSME((SMEID)sid,thissql);
			}
			else if(pNodeName.equals("procedure"))
			{
				//bugs here
				//CProc* thisproc = new CProc(sid,pVars);
				/**
				CSME*  tempproc = psmp->createSME(SME_PROC,sid);
				CProc* thisproc = dynamic_cast<CProc*>(tempproc);
				<params paramname="" paramtype="" value="" valuetype="">
				ParamName	String Array		参数名称
				ParamType	String Array	Input(0)、Output(1)、InputOutput(2)	参数类型
				Value		String Array		参数值
				ValueType	String Array	Null、String、Date 、Number、Boolean 参数值类型
	
				void CProc::BindDS(CDS *pDS) //step 1				
				void CProc::setProcName(String strProcName) //step 2				
				void CProc::setParam(int index,int inORout,String paramvalue) //step 3...n
				*/
				/**
				CM_Node* cm_Node = new CM_Node(mychild);
				DOMString useds = cm_Node->getAttributeValue("use");
				DOMString procname = cm_Node->getAttributeValue("name");
				DOMString active = cm_Node->getAttributeValue("active");
									
				String s;
								
				//step 1
				DOMString2CString(procname,s);
				thisproc->setProcName(s);
	
				//step 2				
				DOMString2CString(useds,s);
				SMEID dsID = getSMEID(s);
				PCSME pSme;
				if(psmp->getSMESet()->getSME(dsID,pSme))
					thisproc->BindDS((CDS*)pSme);
	
				for(int i=0;i<cm_Node->getChildNumber()-1;i++){
//					DOMString paramName = getNodeAttribute(cm_Node->sons[i],"paramname");
					DOMString paramType = getNodeAttribute(cm_Node->sons[i],"paramtype");
					DOMString paramValue = getNodeAttribute(cm_Node->sons[i],"value");
					
					//只允许字符串，或者带@的字符串变量
					String s;
					DOMString2CString(paramValue,s);
					
					int inORout;
					if(paramType.equals("Input")){
						inORout = 0;						
					}else if(paramType.equals("Output")){
						inORout = 1;
					}else if(paramType.equals("InputOutput")){
						inORout = 2;
					}
					//step 3
					thisproc->setParam(i,inORout,s);
				}
				
				delete cm_Node;
				thisproc->debug();	
				psmes->addSME((SMEID)sid,thisproc);
				*/
				CSME*  tempproc = psmp->createSME(SME_PROC,sid);
				CProc* thisproc = dynamic_cast<CProc*>(tempproc);
				
				DOMString useds = getNodeAttribute(mychild,"use");
				DOMString procname = getNodeAttribute(mychild,"name");
				DOMString active = getNodeAttribute(mychild,"active");
									
				String s;
								
				//step 1
				DOMString2CString(procname,s);
				thisproc->setProcName(s);
	
				//step 2				
				DOMString2CString(useds,s);
				SMEID dsID = getSMEID(s);
				PCSME pSme;
				if(psmp->getSMESet()->getSME(dsID,pSme))
					thisproc->BindDS((CDS*)pSme);
	
				DOM_NodeList paramlist = mychild.getChildNodes();
				unsigned int counts = paramlist.getLength();
				//step 3				
				int paramCounts = 0;
								
				for(unsigned int i=0;i<counts;i++)
				{
					DOM_Node paramNode = paramlist.item(i);
					if(paramNode.getNodeName().equals("param"))
					{
						paramCounts ++;
						DOMString paramName = getNodeAttribute(paramNode,"name");
						DOMString paramType = getNodeAttribute(paramNode,"type");
						DOMString paramValue = getNodeAttribute(paramNode,"value");
						
						//只允许字符串，或者带@的字符串变量
						String s;
						DOMString2CString(paramValue,s);
						
						int inORout;
						if(paramType.equals("INPUT")){
							inORout = 1;						
						}else if(paramType.equals("OUTPUT")){
							inORout = 0;
						}else if(paramType.equals("INPUTOUTPUT")){
							inORout = 2;
						}

cout << i << "  " << paramType << "  " << s << endl;
						//step 4
						thisproc->setParam(i,inORout,s);
					}
				}

cout << "paramcount = " << paramCounts << endl;
				thisproc->setParamCounts(paramCounts);
				
				//thisproc->debug();	
				psmes->addSME((SMEID)sid,thisproc);
			}
			else if(pNodeName.equals("assign"))
			{					
				//CAssign* thisassign = new CAssign(sid,pVars);
				CSME* tempass = psmp->createSME(SME_ASSIGN,sid);
				CAssign* thisassign = dynamic_cast<CAssign*>(tempass);				
				
				DOMString name = getNodeAttribute(mychild,"name");
				DOMString value = getNodeAttribute(mychild,"value");

				String s1,s2;				
				DOMString2CString(name,s1);
				DOMString2CString(value,s2);		
				thisassign->setExpress(s1,s2);
				
				//thisassign->debug();
				
				psmes->addSME((SMEID)sid,thisassign);			
			}else if(pNodeName.equals("algorithm"))
			{	
				//CAlgorithm* thisalgorithm = new CAlgorithm();
				CSME* tempalg = psmp->createSME(SME_ALGORITHM,sid);
				CAlgorithm* thisalgorithm = dynamic_cast<CAlgorithm*>(tempalg);

				String s;
				DOMString express = getNodeAttribute(mychild,"express");
				DOMString2CString(express,s);
				thisalgorithm->setExpress(s);
				
				//thisalgorithm->debug();
				psmes->addSME((SMEID)sid,thisalgorithm);
			}
			else if(pNodeName.equals("log"))
			{	
				CSME* templog = psmp->createSME(SME_LOG,sid);
				CLog* thislog = dynamic_cast<CLog*>(templog);

				DOMString msg = getNodeAttribute(mychild,"msg");
				String s;
				DOMString2CString(msg,s);
				thislog->SetLogFileName(SMPLOG_PATH);
				thislog->logString(s);
				
				//thislog->debug();
				psmes->addSME((SMEID)sid,thislog);
			}
			else if(pNodeName.equals("recvmsg"))
			{		
				CSME* temprecvmsg = psmp->createSME(SME_RECVMSG,sid);
				CRecvMsg* thisrecvmsg = dynamic_cast<CRecvMsg*>(temprecvmsg);
				
   				setRecvMsgFormat(mychild,thisrecvmsg);
   				
   				//thisrecvmsg->debug();
				psmes->addSME((SMEID)sid,thisrecvmsg);
			}
			else if(pNodeName.equals("dllcall"))
			{
				/**
				<dllcall function="int2string" library="/usr/lib/libutil.so">
					<param name="a" type="INT" valuetype="IN" value="123"/>
					<param name="b" type="STRING" valuetype="OUT" value="@result" />
					<onOK>
					
					</onOK>
					<onError>
					
					</onError>
				</dllcall>
				*/
				cout << "##########    DLLCALL   ######################" << endl;	
				/**
				void setParamCounts(int nParamCounts);    //step 1
				void setFuncName(String strFuncName);     //step 2
				void setLibName(String strLibName);       //step 3
				void setParam(int index,int inORout,String paramtype,String paramvalue); //step 4...n
				*/
				CSME*  tmpdllcall = psmp->createSME(SME_DLLCALL,sid);
				CDllCall* thisdllcall = dynamic_cast<CDllCall*>(tmpdllcall);
				
				DOMString functionName = getNodeAttribute(mychild,"function");
				DOMString libraryName = getNodeAttribute(mychild,"library");
									
				String s;
								
				//step 2				
				DOMString2CString(functionName,s);
				thisdllcall->setFuncName(s);

				//step 3
				DOMString2CString(libraryName,s);
				thisdllcall->setLibName(s);	
	
				DOM_NodeList paramlist = mychild.getChildNodes();
				unsigned int counts = paramlist.getLength();

				//step 4				
				int paramCounts = 0;
								
				for(unsigned int i=0;i<counts;i++)
				{
					DOM_Node paramNode = paramlist.item(i);
					if(paramNode.getNodeName().equals("param"))
					{
						paramCounts ++;
						DOMString paramName = getNodeAttribute(paramNode,"name");
						DOMString paramType = getNodeAttribute(paramNode,"type");
						DOMString paramValue = getNodeAttribute(paramNode,"value");
						DOMString valueType = getNodeAttribute(paramNode,"valuetype");
						
						String stype,svalue;
						DOMString2CString(paramType,stype);
						DOMString2CString(paramValue,svalue);
						
						int inORout;
						if(valueType.equals("INPUT")){
							inORout = 1;						
						}else if(valueType.equals("OUTPUT")){
							inORout = 0;
						}

						thisdllcall->setParam(i,inORout,stype,svalue);
					}
				}

				//step 1
				thisdllcall->setParamCounts(paramCounts);
				
				thisdllcall->debug();	
				
				psmes->addSME((SMEID)sid,thisdllcall);
			}else if(pNodeName.equals("sendmsg"))
			{	
				CSME* tempsendmsg = psmp->createSME(SME_SENDMSG,sid);
				CSendMsg* thissendmsg = dynamic_cast<CSendMsg*>(tempsendmsg);

				/**
				void setContent(String &strContent); 
				void setDecode(String &strPreCode); 
				void setToMobile(String &strToMobile); 
				*/
				DOMString content = getNodeAttribute(mychild,"content");
				String s;
				DOMString2CString(content,s);
				thissendmsg->setContent(s);
				
				DOMString sendto = getNodeAttribute(mychild,"sendto");
				DOMString2CString(sendto,s);
				thissendmsg->setToMobile(s);

				DOMString decode = getNodeAttribute(mychild,"decode");
				DOMString2CString(decode,s);
				thissendmsg->setDecode(s);
				
				//thissendmsg->debug();
				psmes->addSME((SMEID)sid,thissendmsg);
			}
			else if(pNodeName.equals("sleep"))
			{	
				CSME* tempsleep = psmp->createSME(SME_SLEEP,sid);
				CSleep* thissleep = dynamic_cast<CSleep*>(tempsleep);

				DOMString period = getNodeAttribute(mychild,"period");
				char * s = new char[20];
				memset(s,0,20);
				DOMString2String(period,s);

				unsigned long sptime = atol(s);
				thissleep->setSleepTime(sptime);

				delete [] s;

				psmes->addSME((SMEID)sid,thissleep);
			}

//####################################			
			createSME(mychild,psmp);				
		}//end for
	}catch(...)
	{
		cout << "Error occured \n   Message: " << endl;
	    XMLPlatformUtils::Terminate();
		return 7;
	}
	return 0;
}

/*
createSMEFlow，将元素Label描述的SME之间的执行关系
转换成为用SMEFlowItem表示的结构，相应的元素ID从
Label->ID的对应关系获得

START   onOK    C_DS
C_DS    onOK    CRECVMSG_1
CRECVMSG_1      onOK    CIF_1
CIF_1   onOK    CSQL_1
CSQL_1  onOK    EXIT
C_DS    onError C_LOG_1
C_LOG_1 onOK    EXIT

typedef struct{
  	SMEID   cursmeid;
  	EVENT   event;
  	SMEID   nextsmeid;
}SMEFLOW_ITEM;
*/
void createSMEFlow(CSMP* psmp)
{
	if(iINDEX==1) return;
	
	//第一个记录作为SMP内流程开始的入口
	label_FlowItem[0].elementName = "START";
	label_FlowItem[0].priorEntity = "START" ;
	label_FlowItem[0].onCondition = "onOK";
	label_FlowItem[0].nextEntity = label_FlowItem[1].priorEntity;

	showSMEFlow();
	int j=0;
	CSMEFlow* psmeFlow = psmp->getSMEFlow();
	for(int i=0;i<=iINDEX;i++)
	{	
		if(i<iINDEX)		
		{
			if(label_FlowItem[i].priorEntity!="" || label_FlowItem[i].onCondition!="" || label_FlowItem[i].nextEntity != "")
			{
				SMEFLOW_ITEM* pitem = new SMEFLOW_ITEM();
				pitem->cursmeid = getSMEID(label_FlowItem[i].priorEntity);
				//pitem->event	= getEventID(label_FlowItem[i].elementName,label_FlowItem[i].onCondition);
				pitem->event	= getEventID(label_FlowItem[i].elementType,label_FlowItem[i].onCondition);
				pitem->nextsmeid = getSMEID(label_FlowItem[i].nextEntity);
				
				psmeFlow->addItem(j,pitem);
//cout << pitem->cursmeid << "\t" << pitem->event << "\t" << pitem->nextsmeid << endl;
				j++;
			}
		}else{
			SMEFLOW_ITEM* pitem = new SMEFLOW_ITEM();
			pitem->cursmeid = EXITID;
			pitem->event  	= 0;
			pitem->nextsmeid = 0;
			psmeFlow->addItem(j,pitem);
//cout << pitem->cursmeid << "\t" << pitem->event << "\t" << pitem->nextsmeid << endl;
		}
	}
}

/**
根据Label和ID的对应关系返回元素的ID
(1)正常执行到程序出口"EXIT",返回888
(2)如果出口是下一个SME，则返回该SME的ID号
*/
SMEID getSMEID(String labelName)
{
	if(labelName=="START"){
		return 0;
	}else if(labelName=="EXIT"){
		return EXITID;
	}else{
	    MAP_STR2INT::iterator itr;
		itr = Label2ID.find(labelName);
		if( itr!=Label2ID.end() )	return (*itr).second;
		else return 999999;
	}
}

/**
独立元素类型
*/
unsigned int findSMEType(DOMString pNodeName)
{
	if(pNodeName.equals("if")) return SME_IF;
	else if(pNodeName.equals("var")) return SME_VAR;
	else if(pNodeName.equals("ds")) return SME_DS;
	else if(pNodeName.equals("file")) return SME_FILE;
	else if(pNodeName.equals("sql")) return SME_SQL;
	else if(pNodeName.equals("procedure")) return SME_PROC;
	else if(pNodeName.equals("assign")) return SME_ASSIGN;
	else if(pNodeName.equals("algorithm")) return SME_ALGORITHM;
	else if(pNodeName.equals("log")) return SME_LOG;
	else if(pNodeName.equals("sendmsg")) return SME_SENDMSG;
	else if(pNodeName.equals("recvmsg")) return SME_RECVMSG;
	else if(pNodeName.equals("exit")) return SME_EXIT;
	else if(pNodeName.equals("sleep")) return SME_SLEEP;
	else if(pNodeName.equals("dllcall")) return SME_DLLCALL;
}

/**
根据元素的标签返回该元素的类型，
Label2SMEType的对应关系在IDThrough
的遍历过程中建立。
*/
unsigned int getSMEType(String labelName)
{
    MAP_STR2INT::iterator itr;
	itr = Label2SMEType.find(labelName);
	if( itr!=Label2SMEType.end() )
	{
		return (*itr).second;
	}else{
		return 0;
	}
}

/**
根据元素类型获得出口值
根据SME.getEventList()返回对象执行todo方法的出口
根据出口标记比较smpxml中各个元素的对应出口得到
相应的返回值
if有onTrue和onFalse两个出口，则返回if的这两个出口值
if---onTrue   0
if---onFalse  1
if---onError  2
如果从程序里面读出来有另外的出口则返回99
*/
EVENT getEventID(unsigned int elemType,String branchName)
{
	if(elemType == 0)
	{
		return 0;
	}
	else if(elemType == SME_IF)
	{
		SMEEVT_ITEM evtlist[MAX_SMEEVT_COUNTS];
		int counts = CIf::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab))	return evtlist[i].event;
		}
		return 99;
	}else if(elemType == SME_VAR){
		SMEEVT_ITEM evtlist[MAX_SMEEVT_COUNTS];
		int counts = CVar::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else if(elemType == SME_ASSIGN){
		SMEEVT_ITEM  evtlist[MAX_SMEEVT_COUNTS];
		int counts = CAssign::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else if(elemType ==  SME_ALGORITHM){
		SMEEVT_ITEM  evtlist[MAX_SMEEVT_COUNTS];
		int counts = CAlgorithm::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else if(elemType ==  SME_DS){
		SMEEVT_ITEM  evtlist[MAX_SMEEVT_COUNTS];
		int counts = CDS::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else if(elemType ==  SME_SQL){
		SMEEVT_ITEM  evtlist[MAX_SMEEVT_COUNTS];
		int counts = CSQL::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else if(elemType ==  SME_PROC){
		SMEEVT_ITEM  evtlist[MAX_SMEEVT_COUNTS];
		int counts = CProc::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
    }else if(elemType ==  SME_FILE){
		SMEEVT_ITEM evtlist[MAX_SMEEVT_COUNTS];
		int counts = CFile::getEvtList(evtlist);
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else if(elemType ==  SME_RECVMSG){
		SMEEVT_ITEM  evtlist[MAX_SMEEVT_COUNTS];
		int counts = CRecvMsg::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else if(elemType ==  SME_SENDMSG){
		SMEEVT_ITEM  evtlist[MAX_SMEEVT_COUNTS];
		int counts = CSendMsg::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else if(elemType ==  SME_LOG){
		SMEEVT_ITEM  evtlist[MAX_SMEEVT_COUNTS];
		int counts = CLog::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else if(elemType ==  SME_EXIT){
		SMEEVT_ITEM  evtlist[MAX_SMEEVT_COUNTS];
		int counts = CExit::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else if(elemType ==  SME_SLEEP){
		SMEEVT_ITEM  evtlist[MAX_SMEEVT_COUNTS];
		int counts = CSleep::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else if(elemType ==  SME_DLLCALL){
		SMEEVT_ITEM  evtlist[MAX_SMEEVT_COUNTS];
		int counts = CDllCall::getEvtList(evtlist);
		
		for(int i=0; i< counts; i++){
			if((branchName==evtlist[i].xmllab)) return evtlist[i].event;
		}
		return 99;
	}else{
		cout << "elemType = " << elemType << "\t" << "branchName = " << branchName << endl;
		return 98;		//不可知的元素类型
	}
}

void interactionBusiness(DOM_Node startNode)
{	
	for (DOM_Node mychild = startNode.getFirstChild();
		mychild != 0;
		mychild = mychild.getNextSibling()
		)
	{
		if(mychild.getNodeName().equals("smprelation")) multiLayer = true;
		interactionBusiness(mychild);
	}
}

void setupServiceKey(DOM_Node startNode,ServiceKey& psk)
{
	//startNode = mydoc
	for (DOM_Node mychild = startNode.getFirstChild();
		mychild != 0;
		mychild = mychild.getNextSibling()
		)
	{
		if(multiLayer)
		{
			//先找到入口smp的名字
			if(mychild.getNodeName().equals("smprelation"))
			{
				DOMString startNodeName = findStartNodeDOMName(mychild);
				DOM_Node parentNode = mychild.getParentNode();
				createServiceKey(parentNode,startNodeName,psk);
				return ;
			}
		}else{
			createServiceKey(startNode,psk);
			return;
		}
		setupServiceKey(mychild,psk);
	}
}

/**
创建ServiceKey,如果有key的话
*/
void createServiceKey(DOM_Node startNode,ServiceKey& psk)
{
	int count = 0;
	ServiceKey localpsk;
	for (DOM_Node mychild = startNode.getFirstChild();
		mychild != 0;
		mychild = mychild.getNextSibling())
	{
		unsigned int pNodeType = mychild.getNodeType();
		DOMString  pNodeName = mychild.getNodeName();

		if(pNodeType==mychild.ELEMENT_NODE)
		{
			if(pNodeName.equals("recvmsg"))
			{	
				DOM_NodeList keys = mychild.getChildNodes();		
				for(unsigned int i=0;i<keys.getLength();i++)
				{
					DOM_Node keyNode = keys.item(i);				
					unsigned int nodeType = keyNode.getNodeType();
					DOMString nodeName = keyNode.getNodeName();
					
					if(nodeType == keyNode.ELEMENT_NODE)
					{
						if(nodeName.equals("command"))
						{
							DOMString command = getNodeAttribute(keyNode,"name");
							char * s = new char[SM_LENGTH];
							memset(s,0,SM_LENGTH);
							DOMString2String(command,s);
							for(int i=0;i<SM_LENGTH;i++){
								localpsk.command[i] = s[i];
							}
							
							DOMString separator = getNodeAttribute(keyNode,"separator");
							if(separator.equals("")) 
							{
								localpsk.seperate=' ';
							}else{								
								memset(s,0,SM_LENGTH);
								DOMString2String(separator,s);
								localpsk.seperate = s[0];
							}
							delete [] s;
						}else if(nodeName.equals("inputparam")){
							count ++;
						}
					}
				}
				//如果没有输入参数则可以不管分隔符是什么，设置‘*’为缺省值
				if(count==0){
					localpsk.seperate='*';
				}
				localpsk.paramcounts = count;
				psk = localpsk;
				hasEntrance = true;
				return;
			}
		}
		createServiceKey(mychild,psk);
	}
}

void createServiceKey(DOM_Node startNode,DOMString nodeName,ServiceKey& psk)
{
	//多重交互的业务
	DOM_NodeList dnl = startNode.getChildNodes();
	unsigned int smpCounts = dnl.getLength();
	for (unsigned int i=0;i<smpCounts;i++)
	{
		DOM_Node smpNode = dnl.item(i);
		DOMString  pNodeName = smpNode.getNodeName();
		
		if(pNodeName.equals("smp")){
			DOMString smpNodeName = getNodeAttribute(smpNode,"name");
			if(smpNodeName.equals(nodeName))
			{
				createServiceKey(smpNode,psk);
				return;
			}
		}
	}
}

/**
处理输入数据
命令  <command name="" separator=""/>
参数  <inputparam name="" type="" value=""/>
void setMsgFormat(String strCmd,char chSeperate,UINT nParamCounts);
void setParam(int index,String strParamName, String strParamType);
*/
void setRecvMsgFormat(DOM_Node startNode,CRecvMsg* thisrecvmsg)
{
	int count = 0;
	DOM_NodeList inputs = startNode.getChildNodes();
	for(unsigned int i=0;i<inputs.getLength();i++)
	{
		DOM_Node paramNode = inputs.item(i);
		if(paramNode.getNodeType() == paramNode.ELEMENT_NODE)
		{
			if(paramNode.getNodeName().equals("inputparam"))
			{
				DOMString rname = getNodeAttribute(paramNode,"name");
				DOMString rtype = getNodeAttribute(paramNode,"type");
				String s1,s2;
				DOMString2CString(rname,s1);	
				DOMString2CString(rtype,s2);	
							
				thisrecvmsg->setParam(count,s1,s2);
				count ++;
			}
		}
	}

	String ss="";
	char c=' ';	
	for(unsigned int i=0;i<inputs.getLength();i++)
	{
		DOM_Node paramNode = inputs.item(i);
		if(paramNode.getNodeName().equals("command"))
		{				
			DOMString separator = getNodeAttribute(paramNode,"separator");
			if(separator.equals(""))
			{	
				c = ' ';
			}else{
				DOMString2CString(separator,ss);
				c = ss[0];
			}
		
			DOMString command = getNodeAttribute(paramNode,"name");
			DOMString2CString(command,ss);
			thisrecvmsg->setMsgFormat(ss,c,count);
		}
		break;
	}
	return;
}

int strieql(char *str1,char *str2)
{
    while((toupper(*str1)==toupper(*str2)) &&(*str1)){
        str1++;
        str2++;
    }
    return ((*str1==0) && (*str2==0));
}

bool equals(String str1,String str2)
{
	const int len1 = str1.length();
	const int len2 = str2.length();
	if(len1!=len2) return false;
		
	char *s1 = new char[len1];
	char *s2 = new char[len2];

	memset(s1,0,len1);
	for(int i=0;i<len1;i++)	s1[i] = str1[i];
	s1[len1] = 0;
	memset(s2,0,len2);
	for(int i=0;i<len2;i++)	s2[i] = str2[i];
	s2[len2] = 0;

	if(strieql(s1,s2)>0)
	{
		delete [] s1;
		delete [] s2;
		return true;
	}else{
		delete [] s1;
		delete [] s2;
		return false;
	}
}

//将整数转成字符串
char *Int2String(char *sInt,int iVal)
{
    sprintf(sInt,"%d",iVal);
    return sInt;
}

DOMString String2DOMString(const char* str)
{
	return DOMString::DOMString(str);
}

bool DOMString2String(DOMString DOMStr,char *s)
{
	for(unsigned int i=0;i<DOMStr.length();i++){
		s[i] = (char)DOMStr.charAt(i);
	}
	return true;
}

bool DOMString2CString(DOMString DOMStr,String& s)
{
	s = "";
	for(unsigned int i=0;i<DOMStr.length();i++){
		char c = (char)DOMStr.charAt(i);
		s += c;
	}
	return true;
}

int String2Int(const char *s)
{
	return atoi(s);
}

int DOMString2Int(DOMString DOMStr)
{
	char sInt[20];
	DOMString2String(DOMStr,sInt);
	return atoi(sInt);
}

bool fileExist(String xmlFile)
{
	char* filename = new char[300];
	memset(filename,0,300);
	char* prefix = LOAD_SERVICE_PATH;
	strcat(filename,prefix);

	char* s = new char[256];
	memset(s,0,256);
	for(int i=0;i<256 && i<xmlFile.length();i++)	s[i] = xmlFile[i];
	s[256] = 0;
	strcat(filename,"/");
	strcat(filename,s);
	
	/**
	String defaultPath = LOAD_SERVICE_PATH;	
	String filename = "";
	strcat(filename.c_str(),defaultPath.c_str());
	strcat(filename.c_str(),"/");
	strcat(filename.c_str(),xmlFile.c_str());
	*/

	FILE *in;
	if ((in=fopen(filename,"r"))==NULL){
		cout << filename << " not exists " << endl;
		delete [] filename;
		delete [] s;
		return false;
	}
	else
	{
		delete [] filename;
		delete [] s;
		return true;
	}
}
