#include "./xmlparser.h"

String g_GW2SMMID_PIPE = GW2SMMID_PIPE;   
String g_SMMID2GW_PIPE = SMMID2GW_PIPE;
String g_LOAD_SERVICE_PATH = LOAD_SERVICE_PATH;
String g_PID_FILE = PID_FILE;
String g_RUNASUSER = RUNASUSER;
String g_SMPLOG_PATH = SMPLOG_PATH;
String g_OMCLOG_FILE = OMCLOG_FILE;
int    g_DEBUG = 1;
int    g_ENLOG = 1;

CService*  g_ServiceCommID[MAX_SERVICE_COUNTS] = { 0 };
bool       g_ServiceError[MAX_SERVICE_COUNTS] = { false };

int main(int argc,char* argv[])
{
	if (argc!=3)	
	{
		cout << "Usage:syntaxCheck LOAD_SERVICE_PATH serviceName.svc\n\n\n";
		return 1;
	}
	
	g_LOAD_SERVICE_PATH = argv[1];
	
	cout << "\n\n\n\n" << endl;

	String servName = argv[2];
	
	CServiceManager* pSM = new CServiceManager();

	LoadService(pSM,servName);
	
	cout << "\n\nsyntax check " << servName << " ok ...!!!\n\n" 		<< endl;

	if(!UnloadService(pSM,servName))
		cout << "unload service Error..." << endl;
	
	delete pSM;
	
	return 0;
}


