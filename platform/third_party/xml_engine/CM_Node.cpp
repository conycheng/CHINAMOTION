#include "./inc/CM_Node.h"

CM_Node::CM_Node(DOM_Node inNode)
	{
		mNode=inNode;
	}

CM_Node::CM_Node(DOM_Node inNode,unsigned int isvalid)
	{
		validNode = isvalid;
		mNode=inNode;
	}

CM_Node::~CM_Node()
    {
    }

DOMString CM_Node::getNodeName()
	{
		return mNode.getNodeName();
	}

DOMString CM_Node::getNodeValue()
	{
		return mNode.getNodeValue();
	}

unsigned int CM_Node::getNodeType()
	{
		return mNode.getNodeType();
	}
	
DOMString CM_Node::getTextValue()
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

DOMString CM_Node::getAttributeValue(DOMString attName)
	{
		DOMString retValue = "";
		DOM_NamedNodeMap startAttr = mNode.getAttributes();
		for (unsigned int i = 0; i < startAttr.getLength(); i++) 
		{
			DOM_Node attr = startAttr.item(i);
			if(attr.getNodeName().equals(attName)){
				retValue = attr.getNodeValue();
				return retValue;
			}
		}   
		return retValue;
	}

CM_Node CM_Node::getFirstElementChild()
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

CM_Node CM_Node::getFirstGrandson()
	{
		CM_Node firstSon = getFirstElementChild();
		return firstSon.getFirstElementChild();
	}

CM_Node CM_Node::getFirstChildByTagName(DOMString tagName)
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

void CM_Node::getElementChildren()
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

unsigned int CM_Node::getChildNumber()
	{
		if(childNumber<0) return 0;
		else return childNumber;
	}

unsigned CM_Node::isValidNode()
	{
		return validNode;
	}
