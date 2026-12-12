#ifndef _CMNODE_h
#define _CMNODE_h

#include "../../include/inc.h"
#include "../../include/base.h"
#include "../../include/SME.h"
#include "../../include/Date.h"
#include "../../include/utility.h"
#include "../../include/VarHouse.h"

#include "../../include/If.h"
#include "../../include/RecvMsg.h"
#include "../../include/SMESet.h"
#include "../../include/SMEFlow.h"
#include "../../include/Var.h"
#include "../../include/Assign.h"
#include "../../include/Algorithm.h"
#include "../../include/DS.h"
#include "../../include/SQL.h"
#include "../../include/Proc.h"
#include "../../include/SendMsg.h"
#include "../../include/Log.h"

#include "../../include/CommBridge.h"
#include <pthread.h>

#include "../../include/SMP.h"
#include "../../include/SMPSet.h"
#include "../../include/SMPFlow.h"
#include "../../include/Service.h"

#include <util/PlatformUtils.hpp>
#include <util/XMLString.hpp>
#include <util/XMLUniDefs.hpp>
#include <framework/XMLFormatter.hpp>
#include <util/TranscodingException.hpp>
#include <dom/DOM_DOMException.hpp>
#include <parsers/DOMParser.hpp>
#include <dom/DOM.hpp>
#include "DOMTreeErrorReporter.hpp"

/**
CM_Node 封装DOM_Node对象，提供方法访问其子节点
member:
private:
	DOM_Node mNode;		
	unsigned int childNumber;
public:
	DOM_Node sons[512];

methods:
CM_Node(DOM_Node inNode)	构造函数，参数inNode DOM_Node 作为被封装的对象
DOMString getNodeName()		返回节点的名字
DOMString getNodeValue()	返回节点值
unsigned int getNodeType()	返回节点类型
DOMString getAttributeValue(DOMString attName)	返回节点所具属性(attName)的值
CM_Node getFirstElementChild()	返回第一个是Element_Node节点的子节点
CM_Node getFirstGrandson()		返回第一个是Element_Node节点的孙节点
CM_Node getFirstChildByTagName(DOMString tagName)	返回第一个是名字等于tagName且是Element_Node节点的子节点
void getElementChildren()	返回所有是Element_Node节点类型的子节点，结果修改sons成员变量
unsigned int getChildNumber()	返回所有是Element_Node节点类型的子节点的个数
*/
class CM_Node
{
public:
	CM_Node(DOM_Node inNode);
	CM_Node(DOM_Node inNode,unsigned int isvalid);
    ~CM_Node()

public:
	DOMString getNodeName();
	DOMString getNodeValue();
	unsigned int getNodeType()
	DOMString getTextValue()
	DOMString getAttributeValue(DOMString attName)
	CM_Node getFirstElementChild()
	CM_Node getFirstGrandson()
	CM_Node getFirstChildByTagName(DOMString tagName)
	void getElementChildren()
	unsigned int getChildNumber()
	unsigned isValidNode()

private:
	DOM_Node mNode;
	unsigned int validNode;
	unsigned int childNumber;
public:
	DOM_Node sons[512];
};

#endif

