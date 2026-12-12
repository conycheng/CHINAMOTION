// Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
//
// MessageMapSimulation.cpp : Defines the entry point for the console application.
//

#include "stdafx.h"
#include <Iostream.h>
//%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%CALLING DERIVERD CLASS FUNCTION FORM BASE CLASS WITHOUT
//%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%USING VIRTUALITY BEGINS%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
typedef class _mybs
{
	public:
		void (_mybs::*ptr)();
		void foo()
		{
			cout<<"In base foo"<<endl;
			//this->Koo();
			(this->*ptr)();
			

		}
		/*
		void Koo()
		{
			cout<<"In base Koo"<<endl;
		}
		*/

}mybs;
typedef void (_mybs::*ptrdata)();
typedef class _myder:public mybs
{
	public:
		void Koo()
		{
			cout<<"In der Koo"<<endl;
			
		}
		void Zoo()
		{
			ptr=(ptrdata)Koo;
		}

}myder;
//%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%CALLING DERIVERD CLASS FUNCTION FORM BASE CLASS WITHOUT
//%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%USING VIRTUALITY ENDS%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%

//%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%MESSAGE MAP SIMULATION BEGINS%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%

class _baseWnd;
typedef struct _myStruct
{
	int j;
	int k;
	void(_baseWnd::*ptrzoo)(void);
}myStruct;
typedef class _baseWnd
{
	
	public:
		
		virtual void foo()
		{
			//cout<<"In base of foo"<<endl;
			//_baseWnd::Moo();
			_myStruct *ptrM=Moo();
			int index=0;
			
			while(1)
			{
				cout<<ptrM[index].j<<"    "<<ptrM[index].k<<endl;
				
				if(ptrM[index].j!=0 && ptrM[index].k!=0 )
				{
					if(ptrM[index].ptrzoo!=NULL)
					(this->*(ptrM[index].ptrzoo))();
				}

				if(ptrM[index].j==0 && ptrM[index].k==0 )
				{
					
					cout<<"Reached the end"<<endl;
					break;
				}
				
				index++;
			}
			
			
		}
		
		virtual _myStruct* Moo()
		{
			cout<<"In base of Moo"<<endl;
			return NULL;
		}
		//void Labamba()
		//{
		//	cout<<"*************** In baseWnd Labamba ***************"<<endl;
		//}
		void Kzoo()
		{
			cout<<"*************** In baseWnd Kzoo ***************"<<endl;
		}
		

}baseWnd;



typedef void (baseWnd::*ptrdataType)();

# define DECLARE_SAI_MAP()  \
public :\
	static myStruct ss[] ; \
	virtual myStruct* Moo() \
	{ \
		cout<<"In Derv of Moo"<<endl; \
		return &ss[0]; \
	} 


# define BEGIN_SAI_MAP( labalaba) myStruct labalaba::ss[]={ 

//# define ON_SAI_MESSAGE(j,k,Joo) {j,k,(ptrdataType)Joo}, //easier way
//# define ON_SAI_MESSAGE(j,k,aoo) {j,k,(void (baseWnd::*)())&aoo}, //The MFC way
# define ON_SAI_MESSAGE(j,k,aoo) {j,k,(void (baseWnd::*)())aoo}, //The Modified MFC way to accomadate NULL pointers
# define ON_SAI_LABAMBA(j,k) {j,k,(void (baseWnd::*)(void))&Labamba}, //The Modified MFC way to accomadate NULL pointers
//# define ON_SAI_LABAMBA(j,k) {j,k,(ptrdataType)Labamba}, 

# define  END_SAI_MAP() {0,0,NULL} };


typedef class _DervDialog:public baseWnd
{
	
	public:
		//static myStruct ss[];
		/*
		virtual myStruct* Moo()
		{
			cout<<"In Derv of Moo"<<endl;
			return &ss[0];
		}
		*/
		DECLARE_SAI_MAP() 
		
		_DervDialog()
		{
			//myStruct ss[]={ {10,20},{30,40},{50,60},{0,0} }; //won't work here
			/*
			ss[0].j=90;
			ss[0].k=90;

			ss[1].j=40;
			ss[1].k=40;

			ss[2].j=70;
			ss[2].k=70;

			ss[3].j=0;
			ss[3].k=0;
			*/

		}
		/*
		virtual void foo()
		{
			cout<<"In Derv of foo"<<endl;
		}
		*/
	
		void Kzoo()
		{
			cout<<"*************** In derived Kzoo ***************"<<endl;
		}

		void KPoo()
		{
			cout<<"*************** In derived  KPoo ***************"<<endl;
		}

		void Labamba()
		{
			cout<<"*************** In derived Labamba ***************"<<endl;
		
		}
		void Mama()
		{
			cout<<"*************** In derived Mama ***************"<<endl;
		}
	
}DervDialog;

BEGIN_SAI_MAP(DervDialog)
	ON_SAI_MESSAGE(10,20,Kzoo)  
	ON_SAI_MESSAGE(770,130,NULL)
	ON_SAI_MESSAGE(20,30,KPoo)
	ON_SAI_MESSAGE(20,30,Mama)
	ON_SAI_LABAMBA(700007,800008)
END_SAI_MAP()
//%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%MESSAGE MAP SIMULATION ENDS%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%

void boo(int ptr[])
{
	cout<<"sizeof(arr) in boo = "<<sizeof(ptr)<<endl;
	for(int j=0;j<=5;j++)
		cout<<ptr[j]<<endl;
}

int main(int argc, char* argv[])
{
	
	//baseWnd bb;
	DervDialog dd;
	baseWnd *ptr=&dd;
	ptr->foo();
	
	//int arr[3]={1,2,3};
	//cout<<"sizeof(arr) = "<<sizeof(arr)<<endl;
	//boo(arr);

	//myder dd;
	//dd.Zoo();
	//dd.foo();

	return 0;
}
/*
A message map simulation program
Well a lot has been already said about message map and how the handler you wrote in your 
derived Wnd class gets called. Here I present a simulation on how to understand it from
a c++ view point. What C++ code it takes to achieve this is presented below. Ofcourse
I present only the bare bones.

Point to keep in mind is MFC avoids virtual functions (so will I)for calling handlers, that 
way a lot of memory in terms of vTable pointers is saved, you need to have a few virtual 
functions though. 

Let us take the example of a dialog, a dialog class is derived form CWnd which inturn is
derived from CCmdTarget, the main guy who runs through the message map and invokes the 
handler in many cases. To simulate it the derived class will be represented by DervDialog 
and the represenataion of CCmdTarget will be baseWnd. To the DervDialog class you do exactly 
what you do to handle a message for this you will call a function foo() in the baseWnd 
class which runs through the message map and calls each handler one by one.Does it not 
simulate how the message first comes to the WndProc (foo() in our case) and routes to the 
CCmdtarget (baseWnd in our case) which runs through the message map structure and calls the 
handler which is in the derived class (DervDialog in our case).There the messages are 
automatically trapped by the Wndproc , here you simulate it by invoking the foo() function.
Let us go one by one.
First I take a structure myStruct (simulating the AFX_MSGMAP_ENTRY structure in MFC), one of 
its members is a pointer to a member function of the baseWnd. Then I write DECLARE_SAI_MAP(),  
in DECLARE_SAI_MAP()  I sneak in a virtual function namely virtual myStruct* Moo() 
which I also define in my baseWnd class(look into the source code of DECLARE_MESSAGE_MAP()
MFC also senaks in a virtual funtion it does many more things than this, I avoid all that for
sake of simplicity) what is the duty of Moo() I will explain it a little later.
Next to the second macro BEGIN_SAI_MAP(..). This guy declares an array of the type myStruct
namely ss , opens the bracket as though it wants to populate it but stops right there, 
who will populate the array? That is the job of the ON_SAI_MESSAGE(...) macro, this one's 
a bit tricky. if you write like this, ON_SAI_MESSAGE(10,12,roo), then what happens is 10 and 
12 go into the myStruct's j and k respectively and the roo will be typecasted as though it is a 
pointer to the base class baseWnd member function. roo() will actually be a member function 
of the derived class DervDialog, but then what will be roo? it is preciesly the handler that 
you will write in the DervDialog class. ON_SAI_MESSAGE simulates a typical ON_COMMAND(..) 
macro. Supposing you write ON_SAI_LABAMBA(700007,800008) then the integers get stored in 
myStruct as explained above, a third predefined function Labamba in the DervDialog will be 
typecasted to a member function of the base class baseWnd. Now who will write Labamba()? 
you will, in the DervDialog , this is a simulation of a typical ON_WM_PAINT(), which does 
not have a handler that is passed in to the macro. 

Finally to the third macro  END_SAI_MAP() this one just closes the bracket of the ss array 
telling that populating the array is over.

In main I write 
	DervDialog dd;
	baseWnd *ptr=&dd;
	ptr->foo();

Let us see what happens when I call foo(). foo makes a call to Moo() remember it was sneaked
in as a virtual function in the derived class DervDialog. So that implementation, the 
DervDialog implementation of Moo is called . This Moo returns the starting address of the 
ss array (_myStruct *ptrM=Moo() ) that was cerimoniously populated by the  
BEGIN_SAI_MAP(DervDialog),	ON_SAI_MESSAGE(10,20,Kzoo) ,ON_SAI_MESSAGE(770,130,NULL),	
END_SAI_MAP().
The returned address is stored in the ptrM pointer . A while loop comes into play and
runs through the array of structures till it sees a j and k varables of the myStruct
to be zero and zero. This is just a stopping condition, MFC checks for a all-NULL situation. 
An intimidating c++ sytanx like this, (this->*(ptrM[index].ptrzoo))() comes to our aid that 
calls the handler in DervDialog one by one.
To experiment, add your own member function to the DervDialog and jut in a 
ON_SAI_MESSAGE(170,720,yourfunction)  between the BEGIN_SAI_MAP(DervDialog) and END_SAI_MAP()
and get it called by the base class baseWnd.
One point to remember is the so called handler function you write in the DervDialog must have
a preasigned prototype.
I hope now the bare bones of the message map's inner workings get simulated succesfully, 
Infact by using the same technique you can wire up a window/dialog to a WndProc, maybe I
will present that simulation as a continuation of this article.
However Paul Dilascia does the wiring up by using virtual functions in his legendry 
Windows++ architecture see http://www.dilascia.com/wpp.htm 
*/
