/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package menu;

public class MenuBar
{
	static String MainMenu = "00000000";
	static String Node = "99";
   	static String SubLevel="00";
   	
   	public String getMenu(String moduleID, String menuDesc, String menuLink, String menuFrame, String menuPic)
   	{
   		String menuString;

	   	if (moduleID.substring(1,9).equals(MainMenu)) 
	   	{
	   		if (menuLink == null) 
	   		{
	   			menuString = "{" + menuDesc + "," + menuPic + "}";
	   		} else 
	   		{
	   			menuString = "{" + menuDesc + "," + menuLink + "," + menuPic + "}";
	   		}
	   	}else if (moduleID.substring(1,3).equals(Node))
	   	{
	   		menuString = "{" + menuDesc + "," + menuLink + "," + menuFrame + "," + menuPic + "}";
	   	} else if (moduleID.substring(3,5).equals(Node))
	   	{
	   		if (menuLink == null) 
	   		{
	   			menuString = "{|" + menuDesc + ",_,_}";
	   		} else 
	   		{
	   			if (menuFrame == null)
	   			{
	   				menuString = "{|" + menuDesc + "," + menuLink + ",_}";
	   			} else
	   			{
	   				menuString = "{|" + menuDesc + "," + menuLink + "," + menuFrame + "}";
	   			}
	   		}
	      	} else if (moduleID.substring(3,5).equals(SubLevel))
	   	{	
	   		menuString = "{|" + menuDesc + "}"; 	
	   	} else if (moduleID.substring(5,7).equals(Node))
	   	{
	   		if (menuLink == null) 
	   		{
	   			menuString = "{||" + menuDesc + ",_,_}";
	   		} else 
	   		{
	   			if (menuFrame == null)
	   			{
	   				menuString = "{||" + menuDesc + "," + menuLink + ",_}";
	   			} else
	   			{
	   				menuString = "{||" + menuDesc + "," + menuLink + "," + menuFrame + "}";
	   			}
	   		}
	      	} else if (moduleID.substring(5,7).equals(SubLevel))
	   	{	
	   		menuString = "{||" + menuDesc + "}"; 	
	   	} else if (moduleID.substring(7,9).equals(Node))
	   	{
	   		if (menuLink == null) 
	   		{
	   			menuString = "{|||" + menuDesc + ",_,_}";
	   		} else 
	   		{
	   			if (menuFrame == null)
	   			{
	   				menuString = "{|||" + menuDesc + "," + menuLink + ",_}";
	   			} else
	   			{
	   				menuString = "{|||" + menuDesc + "," + menuLink + "," + menuFrame + "}";
	   			}
	   		}
	      	} else if (moduleID.substring(7,9).equals(SubLevel))
	   	{	
	   		menuString = "{|||" + menuDesc + "}"; 	
	   	} else 
	   	{
	   		if (menuLink == null) 
	   		{
	   			menuString = "{||||" + menuDesc + ",_,_}";
	   		} else 
	   		{ 
	   			if (menuFrame == null)
	   			{
	   				menuString = "{||||" + menuDesc + "," + menuLink + ",_}";
	   			} else
	   			{
	   				menuString = "{||||" + menuDesc + "," + menuLink + "," + menuFrame + "}";
	   			}
	   		}
	   	}	   	
   		return menuString;
   	
   	}
}
