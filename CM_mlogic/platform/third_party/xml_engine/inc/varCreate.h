#ifndef _VARCREATE_H
#define _VARCREATE_H

#define CREATEERROR  1
#define CREATEOK 0
 
int VariableAdd(string m_strName,string m_strType,string m_strValue);
int VariableGetAndAdd(DOM_Node& mychild);

#endif
