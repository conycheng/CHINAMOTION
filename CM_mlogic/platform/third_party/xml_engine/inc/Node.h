#ifndef _NODE_h
#define _NODE_h

#include "../include/inc.h"
#include "../include/base.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/SMGPacket.h"
#include "../include/DbgLog.h"
#include "../include/FlowLog.h"
#include "../include/SME.h"

#include "../include/If.h"
#include "../include/RecvMsg.h"
#include "../include/SMESet.h"
#include "../include/SMEFlow.h"
#include "../include/Var.h"
#include "../include/Assign.h"
#include "../include/Algorithm.h"
#include "../include/DS.h"
#include "../include/SQL.h"
#include "../include/Proc.h"
#include "../include/Exit.h"
#include "../include/SendMsg.h"
#include "../include/Log.h"
#include "../include/File.h"
#include "../include/Sleep.h"
#include "../include/DllLib.h"
#include "../include/DllCall.h"
#include "../include/CommBridge.h"
#include <pthread.h>

#include "../include/SMP.h"
#include "../include/SMPSet.h"
#include "../include/SMPFlow.h"
#include "../include/ServiceDesc.h"
#include "../include/Service.h"
#include "../include/ServiceManager.h"
#include "../include/CommMonitor.h"
#include "../include/SMPOnline.h"
#include "../include/ServiceDesc.h"

#include <util/PlatformUtils.hpp>
#include <util/XMLString.hpp>
#include <util/XMLUniDefs.hpp>
#include <framework/XMLFormatter.hpp>
#include <util/TranscodingException.hpp>
#include <dom/DOM_DOMException.hpp>
#include <parsers/DOMParser.hpp>
#include <dom/DOM.hpp>
//#include "DOMTreeErrorReporter.h"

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
	CM_Node(DOM_Node inNode)
	{
		mNode=inNode;
	}

	CM_Node(DOM_Node inNode,unsigned int isvalid)
	{
		validNode = isvalid;
		mNode=inNode;
	}

    ~CM_Node()
    {
    }

	DOMString getNodeName()
	{
		return mNode.getNodeName();
	}

	DOMString getNodeValue()
	{
		return mNode.getNodeValue();
	}

	unsigned int getNodeType()
	{
		return mNode.getNodeType();
	}
	
	DOMString getTextValue()
	{
		DOMString retValue = "";
		DOM_NodeList nst=mNode.getChildNodes();
		for(unsigned int i=0;i<nst.getLength();i++)
		{
			DOM_Node n=nst.item(i);
			//if(n.getNodeType()==n.ELEMENT_NODE && n.getNodeName().equals(tagName))
			if(n.getNodeType() == n.TEXT_NODE)
			{
				retValue = n.getNodeValue();
				if(!retValue.equals(""))
				{
					return retValue;
				}
			}
		}
		//return NULL;
		return retValue;
	}
	
	DOMString getAttributeValue(DOMString attName)
	{
		DOMString retValue = "";
		try{
			DOM_NamedNodeMap startAttr = mNode.getAttributes();
			for (unsigned int i = 0; i < startAttr.getLength(); i++)
			{
				DOM_Node attr = startAttr.item(i);
				if(attr.getNodeName().equals(attName))	return attr.getNodeValue();
			}   
			return retValue;
		}catch(...)
		{
			return retValue;
		}
		return retValue;
	}

	CM_Node getFirstElementChild()
	{
		DOM_NodeList nst=mNode.getChildNodes();
		for(unsigned int i=0;i<nst.getLength();i++)
		{
			DOM_Node n=nst.item(i);
			if(n.getNodeType()==n.ELEMENT_NODE)
			{
				return CM_Node(n,1);
			}
		}
		return CM_Node(mNode,0);
	}

	CM_Node getFirstGrandson()
	{
		CM_Node firstSon = getFirstElementChild();
		return firstSon.getFirstElementChild();
	}

	CM_Node getFirstChildByTagName(DOMString tagName)
	{
		DOM_NodeList nst=mNode.getChildNodes();
		for(unsigned int i=0;i<nst.getLength();i++)
		{
			DOM_Node n=nst.item(i);
			if(n.getNodeType()==n.ELEMENT_NODE && n.getNodeName().equals(tagName))
			{
				return CM_Node(n,1);
			}
		}
		//return NULL;
		return CM_Node(mNode,0);
	}

	void getElementChildren()
	{
		unsigned int j=0;
		DOM_NodeList nst=mNode.getChildNodes();
		for(unsigned int i=0;i<nst.getLength();i++)
		{
			DOM_Node n=nst.item(i);
			if(n.getNodeType()==n.ELEMENT_NODE)
			{
				sons[j] = n;
				j++;
			}
		}
		childNumber = j;
	}

	unsigned int getChildNumber()
	{
		if(childNumber<0) return 0;
		else return childNumber;
	}

	unsigned isValidNode()
	{
		return validNode;
	}

private:
	DOM_Node mNode;
	unsigned int validNode;
	unsigned int childNumber;
public:
	DOM_Node sons[512];
};

#endif

