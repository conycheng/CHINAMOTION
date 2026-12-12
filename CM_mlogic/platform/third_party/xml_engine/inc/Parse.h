#ifndef _PARSER_h
#define _PARSER_h

#define LABELLEN 256
#define iMAXBUF 1024

typedef map<String,unsigned int> MAP_STR2INT;
//typedef map<String,ServiceKey> MAP_XMLNAME2KEY;

typedef struct{
	String elementName;
	unsigned int elementType;
	String priorEntity;
	String onCondition;
	String nextEntity;
}SME_LABEL_FLOWITEM;

#endif

