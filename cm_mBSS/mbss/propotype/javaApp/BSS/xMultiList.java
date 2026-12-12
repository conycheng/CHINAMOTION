/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package symantec.itools.awt;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Scrollbar;
import java.awt.Panel;
import java.awt.Color;
import java.awt.Image;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.Event;
import java.awt.BorderLayout;
import java.awt.Rectangle;
import java.awt.Container;
import java.util.BitSet;
import java.util.Vector;

// ===================================================================================
// = Component Notes
// ===================================================================================

// This is a class extended from the symantec.itools.awt.MultiList and added
// a constructor for creating a multilist that by default does not do column searching.
//

/**
 * Multi-column listbox component.
 * Use to create a box that displays a matrix of items that the user can
 * select. The user cannot type or edit a selection in a list box.
 * <p>
 * The user can resize a column at run-time by dragging the column boundary
 * to a new position.
 * <p>
 * @version 1.01, Feb 3, 1997
 * @author Symantec
 */


public class xMultiList extends MultiList
{
    boolean sortheading = false;

    /**
     * Default constructor for MultiList.
     */
    public xMultiList()
    {
        this(0, false, Color.white, false);
    }

    /**
     * Constructs a new MultiList with the specified number of columns.
     * @param cols the number of columns
     */
    public xMultiList(int cols)
    {
        this(cols, false, Color.white, false);
    }

    /**
     * Constructs a new MultiList with the spcified number of columns
     * and whether multiple row selection allowed.
     * @param cols the number of columns
     * @param multi true for multiple row selection, false otherwise
     */
    public xMultiList(int cols, boolean multi)
    {
        this(cols, multi, Color.white, false);
    }

    public xMultiList(int cols, boolean multi, Color bg)
    {
        this(cols, multi, bg, false);
    }
    /**
     * Constructs a new MultiList with the spcified number of columns,
     * whether multiple row selection allowed, and background color.
     * @param cols the number of columns
     * @param multi true for multiple row selection, false otherwise
     * @param bg the background color
     */
    public xMultiList(int cols, boolean multi, Color bg, boolean sorthd)
    {
        createColumns(cols);
        multiSelect = multi;

        sortheading = sorthd;

        setLayout(null);
        Font defaultFont = new Font("Helvetica", Font.PLAIN, 12);
        setHeadingFont(defaultFont);
        setCellFont(defaultFont);
        setBackground(colorBg = bg);
        sbV = new Scrollbar(Scrollbar.VERTICAL);
        sbV.hide();
        add(sbV);
        sbH = new Scrollbar(Scrollbar.HORIZONTAL);
        sbH.hide();
        add(sbH);
    }

    public void sortHeading(boolean dosort) {    /* controls whether heading sorting is allowed */
        sortheading = dosort;
    }
    
    /**
     * Processes MOUSE_DOWN events.
     * This is a standard Java AWT method which gets called by the AWT
     * method handleEvent() in response to receiving a MOUSE_DOWN
     * event. These events occur when the mouse button is pressed while
     * inside this component.
     *
     * @param e the event
     * @param x the component-relative horizontal coordinate of the mouse
     * @param y the component-relative vertical coordinate of the mouse
     *
     * @return always true since the event was handled
     *
     * @see #mouseUp
     * @see #handleEvent
     */
    public boolean mouseDown(Event e, int x, int y)
    {
        if (y < headingHeight)
        {
            // It's a click on the heading area:
            // is it close enough to be a column size drag?
            for (int i=1; i<splitters.length; i++)
            {
                if ((x < Math.min(splitters[i]-sbHPosition + clickMargin, size().width-sbVWidth)) &&
                    (x > splitters[i]-sbHPosition - clickMargin))
                {
                    dragColumn = i;
                    isDragging = true;
                    mouseDrag(e, x, y); //draw drag line immediately
                    return true;
                }
            }

            if (sortheading) {
                // check for sort button push
                for (int i = 0; i < headings.length; i++)
                {
                    //int max = i == headings.length - 1 ? size().width : splitters[i+1]-sbHPosition;

                    if ((x > splitters[i]-sbHPosition) && (x < splitters[i+1]-sbHPosition))
                    {
                       colClick = i;
                       drawHeading(true);
                       repaint();
                       return true;
                    }
                }
            }

            return true;
        }

        //else it's a click in the row area
        if (x > width)
        {
            //woops, might have hit the scrollbar
            return false;
        }

        int oldRowSelect = selectedRow;  //save off the old selection

        // set new row selection
        changeSelection(((int) (y - headingHeight - 4)/cellHeight)+topRow, e.modifiers);

        // detect a double click
        if ((selectedRow == oldRowSelect) || (oldRowSelect < 0))
        { // if clicked on same row track time elapsed since last mouseDown
            long clickSpeed = e.when - clickTime;

            if (clickSpeed < CLICKTHRESHOLD)
            {
                //action event
                postEvent(Event.ACTION_EVENT, selectedRow);
            }
        }

        clickTime  = e.when;

        if (e.modifiers == Event.META_MASK)
        {
            //right mouse click
        }

        return false;
    }
}

