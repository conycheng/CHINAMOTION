/*
 *  Copyright © Northwoods Software Corporation, 1995-2002. All Rights
 *  Reserved.
 *
 *  Restricted Rights: Use, duplication, or disclosure by the U.S.
 *  Government is subject to restrictions as set forth in subparagraph
 *  (c) (1) (ii) of DFARS 252.227-7013, or in FAR 52.227-19, or in FAR
 *  52.227-14 Alt. III, as applicable.
 *
 *  This software is proprietary to and embodies the confidential
 *  technology of Northwoods Software Corporation. Possession, use, or
 *  copying of this software and media is authorized only pursuant to a
 *  valid written license from Northwoods or an authorized sublicensor.
 */

// This module defines the layout classes, CLayout and CLayoutNode

#include "gostdafx.h"
#include "go.h"
#include "golayout.h"
#include "godoc.h"
#include "golink.h"
#include "goport.h"

CGoLayout::CGoLayout()
{
}

CGoLayout::~CGoLayout()
{
    for (POSITION pos = m_LayoutNodes.GetHeadPosition(); pos != NULL; ) {
        CObject* pObj = m_LayoutNodes.GetNext(pos);
        delete pObj;
    }
    for (int i=0; i<m_ColLayout.GetSize(); i++) {
        CObject* pObj = m_ColLayout.GetAt(i);
        delete pObj;
    }
}

// Gets a pointer to a layout node from the array.
CGoLayoutNode* CGoLayout::GetRowCol(int nRow, int nCol)
{
    CObArray* pRowLayout = (CObArray*)m_ColLayout[nCol];
    CGoLayoutNode* pLayoutNode = (CGoLayoutNode*)(pRowLayout->GetAt(nRow));
    if (pLayoutNode != NULL)
        ASSERT(pLayoutNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
    return pLayoutNode;
}

// Sets a pointer to a layout node in the array.
void CGoLayout::SetRowCol(int nRow, int nCol, CGoLayoutNode* pNode)
{
    ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
    CObArray* pRowLayout = (CObArray*)m_ColLayout[nCol];
    pRowLayout->SetAt(nRow, pNode);
    pNode->SetRow(nRow);
    pNode->SetCol(nCol);
    m_nNodesToLayout--;
}

// Find the first blank row in a given column
int CGoLayout::FindNextBlankRow(int nCol)
{
    for (int nRow=0; nRow<m_LayoutNodes.GetCount(); nRow++) {
        if (GetRowCol(nRow, nCol) == NULL)
            return nRow;
    }
    return -1;  // Error if we reach here
}

// Layout all the toplevel nodes in the specified GoDocument.
// This is the main method for performing automatic layout
void CGoLayout::LayoutDiagram(CGoDocument* pGoDoc,
                                    int nDirection,
                                    int nNodeHeight,
                                    int nNodeWidth,
                                    int nSpacePrcnt,
                                    BOOL bBalanceLayout,
                                    BOOL bResizeNodes,
                                    int nHorizOffset,
                                    int nVertOffset)
{
    // Create a CGoLayoutNode for each toplevel Go object
    // Start by deleting any existing Layout nodes
    for (POSITION pos = m_LayoutNodes.GetHeadPosition(); pos != NULL; ) {
        CObject* pObj = m_LayoutNodes.GetNext(pos);
        delete pObj;
    }
    // Now create new CGoLayoutNodes
    for (pos = pGoDoc->GetFirstObjectPos(); pos != NULL; ) {
        CGoObject* pGoObj = pGoDoc->GetNextObject(pos);
        if (pGoObj->GetParent() == NULL) {
            // This is a toplevel object
            if ((!pGoObj->IsNoLayout()) &&
                (!pGoObj->IsKindOf(RUNTIME_CLASS(CGoLink))) &&
                (!pGoObj->IsKindOf(RUNTIME_CLASS(CGoPort)))) {
                CGoLayoutNode* pLayoutNode = new CGoLayoutNode(pGoObj, this);
                m_LayoutNodes.AddTail(pLayoutNode);
            }
        }
    }

    // Initialize layout table with proper number of rows and columns
    // Start by deleting previous table
    for (int i=0; i<m_ColLayout.GetSize(); i++) {
        CObList* pRowLayout = (CObList*)m_ColLayout[i];
        ASSERT(pRowLayout->IsKindOf(RUNTIME_CLASS(CObList)));
        delete pRowLayout;
    }
    // Now initialize layout table
    int nToplevelCount = m_LayoutNodes.GetCount();
    for (i=0; i<nToplevelCount; i++) {
        m_ColLayout.SetAtGrow(i, new CObArray());
        for (int j=0; j<nToplevelCount; j++) {
            ((CObArray*)(m_ColLayout[i]))->SetAtGrow(j, NULL);
        }
    }

    // Link together all CGoLayoutNodes
    // Start by finding all links and updating the nodes they connect
    for (pos = pGoDoc->GetFirstObjectPos(); pos != NULL; ) {
        CGoObject* pGoObj = pGoDoc->GetNextObject(pos);
        if (pGoObj->IsKindOf(RUNTIME_CLASS(CGoLink))) {
            CGoLink* pLink = (CGoLink*)pGoObj;
            CGoPort* pPort1 = pLink->GetFromPort();
            CGoPort* pPort2 = pLink->GetToPort();
            // Allow user to override FromNode() and ToNode()
            CGoLayoutNode* pFromNode = FromNode(pPort1, pPort2);
            CGoLayoutNode* pToNode = ToNode(pPort1, pPort2);
            CGoPort* pFromPort = NULL;
            if ((pFromNode != NULL) && (pToNode != NULL)) {
                if (pPort1->GetParent() == pFromNode->GetGoObject())
                    pFromPort = pPort1;
                else
                    pFromPort = pPort2;
                pFromNode->AddChild(pToNode, pFromPort, nDirection);
                pToNode->AddParent(pFromNode);
            }
        }
    }

    // Count ultimate predecessors
    for (pos = m_LayoutNodes.GetHeadPosition(); pos != NULL; ) {
        // Clear the "visited" flag
        for (POSITION pos2 = m_LayoutNodes.GetHeadPosition(); pos2 != NULL; ) {
            CGoLayoutNode* pLayoutNode = (CGoLayoutNode*)m_LayoutNodes.GetNext(pos2);
            ASSERT(pLayoutNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
            pLayoutNode->SetVisited(FALSE);
        }
        CGoLayoutNode* pStartNode = (CGoLayoutNode*)m_LayoutNodes.GetNext(pos);
        pStartNode->CountPredecessors();
    }

    // Find node with minimum ultimate predecessors and do initial layout
    int nCurrentMaxRow = 0;
    m_nNodesToLayout = m_LayoutNodes.GetCount();
    while (m_nNodesToLayout != 0) {
        // Find node with minimum number of predecessors and lay it out
        int nCurrentMin = -1;
        CGoLayoutNode* pStartNode = NULL;
        for (pos = m_LayoutNodes.GetHeadPosition(); pos != NULL; ) {
            CGoLayoutNode* pNode = (CGoLayoutNode*)(m_LayoutNodes.GetNext(pos));
            ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
            // Make sure it's not already layed out
            if ((pNode->GetRow() == -1) && (pNode->GetCol() == -1))
                // Find the node with the least number of predecessors
                if ((nCurrentMin == -1) || (pNode->GetPredecessors() < nCurrentMin)) {
                    pStartNode = pNode;
                    nCurrentMin = pStartNode->GetPredecessors();
            }
        }
        SetRowCol(FindNextBlankRow(0), 0, pStartNode);
        pStartNode->SimpleLayout(1);
        // Balance the spacing of the nodes in each row
            nCurrentMaxRow = pStartNode->AssignRow(nCurrentMaxRow);
    }


    // Finally, place the nodes
    int nXNodeSpace = nNodeWidth * nSpacePrcnt/100;
    int nYNodeSpace = nNodeHeight * nSpacePrcnt/100;
    for (pos = m_LayoutNodes.GetHeadPosition(); pos != NULL; ) {
        CGoLayoutNode* pNode = (CGoLayoutNode*)(m_LayoutNodes.GetNext(pos));
        ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
        CGoObject* pGoObject = pNode->GetGoObject();
        int nRowsPerNode = 1;
        if (bBalanceLayout)
            nRowsPerNode = 2;
        int nXPos;
        int nYPos;
        if (nDirection == LAYOUT_HORIZ) {
            nXPos = nXNodeSpace + (nXNodeSpace + nNodeWidth) * pNode->GetCol();
            nYPos = -nYNodeSpace - (nYNodeSpace + nNodeHeight) * pNode->GetRow()/nRowsPerNode;
        }
        else {
            nXPos = nXNodeSpace + (nXNodeSpace + nNodeWidth) * pNode->GetRow()/nRowsPerNode;
            nYPos = -nYNodeSpace - (nYNodeSpace + nNodeHeight) * pNode->GetCol();
        }
        pGoObject->SetLocation(nHorizOffset + nXPos, nVertOffset + nYPos);
        if (bResizeNodes) {
            pGoObject->SetSize(nNodeWidth, nNodeHeight);
        }
    }
}

IMPLEMENT_DYNAMIC(CGoLayoutNode, CObject)

CGoLayoutNode::CGoLayoutNode(CGoObject* pGoObj, CGoLayout* pLayout)
{
    m_pGoObject = pGoObj;
    m_pLayout = pLayout;
    m_nCol = -1;
    m_nRow = -1;
    m_nUltimatePredecessors = -1;
    m_bVisited = FALSE;
    m_bVisited2 = FALSE;
}

int CGoLayoutNode::AssignRow(int nCurrentMax)
{
    // Leave a breadcrumb to indicate we've been here
    SetVisited2(TRUE);

    // Position your kids
    CGoLayoutNode* pNode = NULL;
    CGoLayoutNode* pFirstKid = NULL;
    CGoLayoutNode* pLastKid = NULL;
    for (POSITION pos = m_Children.GetHeadPosition(); pos != NULL; ) {
        pNode = (CGoLayoutNode*)m_Children.GetNext(pos);
        if (pNode->GetVisited2())
            continue;
        if (pNode->GetCol() != GetCol() + 1)
            continue;
        if (pFirstKid == NULL)
            pFirstKid = pNode;
        ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
        nCurrentMax = pNode->AssignRow(nCurrentMax);
    }
    pLastKid = pNode;

    // If pFirstKid is still NULL, we have no kids we haven't previously visited
    // so position yourself at row nCurrentMax and leave
    if (pFirstKid==NULL) {
        SetRow(nCurrentMax);
        return (nCurrentMax + 2);
    }
        
    // Position yourself in the middle of your kids
    int nNewRow = (pLastKid->GetRow() + pFirstKid->GetRow()) / 2;
    SetRow(nNewRow);

    return nCurrentMax;
}

void CGoLayoutNode::SimpleLayout(int nCol)
{
    // Place your children (if not already placed).-- do this first to assure breadth first placement
    // Recurse on any child you placed
    CObList RecurseList;
    for (POSITION pos = m_Children.GetHeadPosition(); pos != NULL; ) {
        CGoLayoutNode* pNode = (CGoLayoutNode*)m_Children.GetNext(pos);
        ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
        if ((pNode->GetRow() == -1) && (pNode->GetCol() == -1)) {
            GetLayout()->SetRowCol(GetLayout()->FindNextBlankRow(nCol), nCol, pNode);
            RecurseList.AddTail(pNode);
        }
    }

    // Now recurse on each of the children we placed
    for (pos = RecurseList.GetHeadPosition(); pos != NULL; ) {
        CGoLayoutNode* pNode = (CGoLayoutNode*)m_Children.GetNext(pos);
        ASSERT(pNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
        pNode->SimpleLayout(nCol + 1);
    }
}

void CGoLayoutNode::CountPredecessors()
{
    if (GetVisited())
        return;
    SetVisited(TRUE);
    m_nUltimatePredecessors++;
    for (POSITION pos = m_Children.GetHeadPosition(); pos != NULL; ) {
        CGoLayoutNode* pLayoutNode = (CGoLayoutNode*)m_Children.GetNext(pos);
        ASSERT(pLayoutNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
        pLayoutNode->CountPredecessors();
    }
}

// Add child to child list, sorted by port position so that links don't cross to
// imediate children.
void CGoLayoutNode::AddChild(CGoLayoutNode* pNode, CGoPort* pPort, int nDirection)
{
    POSITION pos1 = m_Children.GetHeadPosition();
    POSITION pos2 = m_ChildPorts.GetHeadPosition();
    while ((pos1 != NULL) && (pos2 != NULL)) {
        POSITION CurrentPos1 = pos1;
        POSITION CurrentPos2 = pos2;
        CGoLayoutNode* pLayoutNode = (CGoLayoutNode*)m_Children.GetNext(pos1);
        ASSERT(pLayoutNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
        CGoPort* pGoPort = (CGoPort*)m_ChildPorts.GetNext(pos2);
        ASSERT(pGoPort->IsKindOf(RUNTIME_CLASS(CGoPort)));
        BOOL bInsertBefore = FALSE;
        if ((nDirection == LAYOUT_HORIZ) && (pPort->GetLocation().y > pGoPort->GetLocation().y))
            bInsertBefore = TRUE;
        if ((nDirection == LAYOUT_VERT) && (pPort->GetLocation().x < pGoPort->GetLocation().x))
            bInsertBefore = TRUE;
        if (bInsertBefore) {
            m_Children.InsertBefore(CurrentPos1, pNode);
            m_ChildPorts.InsertBefore(CurrentPos2, pPort);
            return;
        }
    }
    m_Children.AddTail(pNode);
    m_ChildPorts.AddTail(pPort);
}

void CGoLayoutNode::AddParent(CGoLayoutNode* pNode)
{
    m_Parents.AddTail(pNode);
}

// Given two ports connected by a link, return the node which is to be
// considered the "from" node in a "to-from" relationship.
// User may wish to override this method
CGoLayoutNode* CGoLayout::FromNode(CGoPort* pPort1, CGoPort* pPort2)
{
    CGoObject* pParent = m_pGoDoc->FromPort(pPort1, pPort2)->GetParent();
    if (pParent != NULL)
        for (POSITION pos = m_LayoutNodes.GetHeadPosition(); pos != NULL; ) {
        CGoLayoutNode* pLayoutNode = (CGoLayoutNode*)(m_LayoutNodes.GetNext(pos));
        ASSERT(pLayoutNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
        if (pLayoutNode->GetGoObject() == pParent)
            return pLayoutNode;
        }
    return NULL;
}

// Given two ports connected by a link, return the node which is to be
// considered the "to" node in a "to-from" relationship.
// User may wish to override this method
CGoLayoutNode* CGoLayout::ToNode(CGoPort* pPort1, CGoPort* pPort2)
{
    CGoObject* pParent = m_pGoDoc->ToPort(pPort1, pPort2)->GetParent();
    if (pParent != NULL)
        for (POSITION pos = m_LayoutNodes.GetHeadPosition(); pos != NULL; ) {
        CGoLayoutNode* pLayoutNode = (CGoLayoutNode*)(m_LayoutNodes.GetNext(pos));
        ASSERT(pLayoutNode->IsKindOf(RUNTIME_CLASS(CGoLayoutNode)));
        if (pLayoutNode->GetGoObject() == pParent)
            return pLayoutNode;
        }
    return NULL;
}

