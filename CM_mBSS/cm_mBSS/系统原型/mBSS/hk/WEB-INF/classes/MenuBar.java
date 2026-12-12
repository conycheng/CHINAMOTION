/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
public class MenuBar 
{
	static String PrimMenu = "00000000";
   	static String SubMenuNode = "99";
   	static String SubMenuLevel1="00";
   	
   	public MenuBar(){}
	
	public String getMenu(String moduleID, String menuDesc, String menuLink, String menuFrame)
   	{
   		String menuString;

	   	if (moduleID.substring(1,9).equals(PrimMenu)) 
	   	{
	   		menuString = "{" + menuDesc + ", " + menuLink + "}";
	   	} else if (moduleID.substring(1,3).equals(SubMenuNode))
	   	{
	     		menuString = "{|" + menuDesc + ", " + menuLink + "}";
	   	} else if (moduleID.substring(1,3).equals(SubMenuLevel1))
	   	{
	     		menuString = "{|" + menuDesc + "}";   	
	   	} else if (moduleID.substring(3,5).equals(SubMenuNode))
	   	{
	     		menuString = "{||" + menuDesc + "}";   	
	   	} else if (moduleID.substring(3,5).equals(SubMenuLevel1))
	   	{
	     		menuString = "{||" + menuDesc + "}";   		   	
	   	} else if (moduleID.substring(5,7).equals(SubMenuNode))
	   	{
	     		menuString = "{|||" + menuDesc + "}";   	
	   	} else if (moduleID.substring(5,7).equals(SubMenuLevel1))
	   	{
	     		menuString = "{|||" + menuDesc + "}";   		   	
	   	} else 
	   	{
	   		menuString = "{||||" + menuDesc + "," + menuLink + "}";
	   	}
   		return menuString;
   	
   	}
}