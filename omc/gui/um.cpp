/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "um.h"
#include <iostream>
#include <sys/types.h>
#include <sys/dir.h>
#include <dirent.h>
#include <string>
/*
bool getfiles(string dirname,string &fList)
{
 fList = "";

 int num_entries, i;
 struct dirent *dp;
 struct DIR* dirp;
 int len;
 dirp = opendir(dirname.c_str());
 if(dirp == NULL)
 {
	cout << "Dir read wrong!" << endl;
	return false;
 }
 while	((dp = readdir(dirp)) != NULL) 
 {
	 len = strlen(dp->d_name);
	 if(!strncmp(&dp->d_name[len-4],".svc",4))
         {
              fList = fList + dp->d_name;
              fList = fList + "/|";
         }
	//free(dp);
 }	  
 closedir(dirp);
 return true;


}
*/

bool loadUsers(string& userlist)
{
	TiXmlDocument doc( "passwd" );
	bool loadOkay = doc.LoadFile();

	if ( !loadOkay )
	{
//		printf( "Could not load test file 'passwd'. Error='%s'. Exiting.\n", doc.ErrorDesc().c_str() );
		exit( 1 );
	}

	TiXmlNode* node = 0;
	TiXmlElement* todoElement = 0;
  	TiXmlElement* itemElement = 0;


  	node = doc.FirstChild( "users" );
  	assert( node );
  	todoElement = node->ToElement();
  	assert( todoElement  );

 
	node = todoElement->FirstChildElement();
  	assert( node );

  	itemElement = node->ToElement();
	userlist = "";

  	while(1)
  	{
		assert( itemElement  );
    		string value = itemElement->Value();

		if(value == "user")
    		{
			string 
			//char* 
			name = itemElement->Attribute("name");
      			string 
			//char* 
			pass = itemElement->Attribute("pass");
			
			userlist = userlist + name;
			userlist = userlist + "*/|";
			userlist = userlist + pass;
			userlist = userlist + "*/|";
			cout	<< name << " " 
			<< pass << " "<< endl;
	    	}

    		itemElement = itemElement->NextSiblingElement();
    		if(itemElement == 0)
			break;
	}

        return true;
}
/*
void main()
{
//	add("asdasd","asdasdas");
//	add("asas","123423432");
	add("1","2");
	del("1");
}
*/
bool add(string name,string passwd)
{
	TiXmlDocument doc( "passwd" );
	bool loadOkay = doc.LoadFile();

	if ( !loadOkay )
	{
//		printf( "Could not load test file 'passwd'. Error='%s'. Exiting.\n", doc.ErrorDesc().c_str() );
		exit( 1 );
	}

	TiXmlNode* node = 0;
	TiXmlElement* todoElement = 0;
  TiXmlElement* itemElement = 0;



	TiXmlElement attendee1( "user" );
	attendee1.SetAttribute( "name", name.c_str() );
	attendee1.SetAttribute( "pass", passwd.c_str() );
	node = doc.FirstChild( "users" );
	node->InsertEndChild(attendee1);
	cout << " get name : " << name   << endl;
	cout << " get pass : " << passwd << endl;
	doc.SaveFile("passwd");
  
  return true;
}


bool upd(string name,string passwd)
{
	TiXmlDocument doc( "passwd" );
	bool loadOkay = doc.LoadFile();

	if ( !loadOkay )
	{
//		printf( "Could not load test file 'passwd'. Error='%s'. Exiting.\n", doc.ErrorDesc().c_str() );
		exit( 1 );
	}

	TiXmlNode* node = 0;
	TiXmlElement* todoElement = 0;
  TiXmlElement* itemElement = 0;


  node = doc.FirstChild( "users" );
  assert( node );
  todoElement = node->ToElement();
  assert( todoElement  );

 
	node = todoElement->FirstChildElement();
  assert( node );

  itemElement = node->ToElement();

  while(1)
  {
		assert( itemElement  );

    string value = itemElement->Value();

		if(value == "user")
    {
			string lname = itemElement->Attribute("name");
      			string lpass = itemElement->Attribute("pass");

			if(lname == name)
			{
				itemElement->SetAttribute("pass",passwd.c_str());
			
				cout	<< name << " " 
						<< passwd << " "<< endl;
				break;
			}
    }

    itemElement = itemElement->NextSiblingElement();
    if(itemElement == 0)
			break;
	}

	doc.SaveFile("passwd");
  
  return true;
}


bool del(string name)
{
	TiXmlDocument doc( "passwd" );
	bool loadOkay = doc.LoadFile();

	if ( !loadOkay )
	{
//		printf( "Could not load test file 'passwd'. Error='%s'. Exiting.\n", "sss");//doc.ErrorDesc().c_str() );
		exit( 1 );
	}

	TiXmlNode* node = 0;
	TiXmlElement* todoElement = 0;
  TiXmlElement* itemElement = 0;


  node = doc.FirstChild( "users" );
  assert( node );
  todoElement = node->ToElement();
  assert( todoElement  );

  node = todoElement->FirstChildElement();
  assert( node );

  itemElement = node->ToElement();

  while(1)
  {
	assert( itemElement  );

    	string value = itemElement->Value();

	if(value == "user")
    	{
		string lname = itemElement->Attribute("name");
      		string lpass = itemElement->Attribute("pass");
		cout << "Loop " << lname << endl;
		if(lname == name)
		{
			cout	<< lname << " " 
			<< lpass << " "<< " deleted!" << endl;

			node = doc.FirstChild( "users" );
			assert( node );
  
			node->RemoveChild(itemElement);
			break;
		}	
    	}

    	itemElement = itemElement->NextSiblingElement();
    	if(itemElement == 0)
		break;
  }

  doc.SaveFile("passwd");
  
  return true;
}


