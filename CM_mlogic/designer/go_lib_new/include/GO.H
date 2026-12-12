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

// go.h : common header file for the GO++ classes

#ifndef _GO_H_
#define _GO_H_

// Version number

// GO++ Version 3.1
#define _GO_VER 0x0310

// the sides of a port...

enum PortSides {
        PSNone=1, 
        PSTop, 
        PSRight, 
        PSBottom, 
        PSLeft, 
        GO_PortSides_Last};

// Handle stuff 

enum Handles {
        NoHandle,   
        TopLeft, 
        TopMiddle, 
        TopRight, 
        SideRight, 
        BottomRight,
        BottomMiddle, 
        BottomLeft, 
        SideLeft,
        GO_Handles_Last};

// Text Alignment

enum TextAlign {
        TextTopLeft=1, 
        TextTopMiddle, 
        TextTopRight,
        GO_TextAlign_Last};

// For UpdateAllViews Flag...

enum UpdateAllFlags {
        Update_Object=1,
        Refresh_Display,
        Update_Selection,
        Update_Serialize_Hook,
        Update_Delete,
        Update_ClearSelectionHandles,
        Update_RestoreSelectionHandles,
        Update_New_Document_Size,
        Update_Window,
        GO_Update_Last};                          

// Windows Stock objects 0-19 (0-STOCK_LAST)
// Go Stock Objects: GO_STOCK_LAST-255

#define GO_STOCK_LAST 23

const int GoNoStock = GO_STOCK_LAST+1;

// Drawing area parameters...

// minimum size of an object in 0.1 mm (LOMETRIC)
#define MIN_OBJECT_ON_RESIZE 60

#endif // _GO_H_
