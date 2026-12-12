#include "macro.h"
#include "type.h"
void info1(char *str,int len)
{
	int i=0,j=0;
	for (;i<len;i++){
		if (i%16==0)
			printf("\n");
		printf("%u ",*((unsigned char *)(str+i)));
	}
	if (i%16==0)
		printf("\n");
}
ATTRIBUTE_T get_attribute_pair(char **attribute,int *len)
{
	char *p=*attribute;
	int i=0;
	ATTRIBUTE_T attr={0,};
	//printf("&&%x,ADDRESS:%p\n",&*attribute,*attribute);
	//info1(*attribute,*len);
	if (*len==0){
		attr.type=0;
		attr.length=2;
		attr.value[0]=0;
		return attr;
	}
	if (!len||!*attribute)
		goto Err;
	if (*len>1){
		attr.type=(unsigned char)*p++;
		attr.length=(unsigned char)*p++;
		if (attr.length<=(unsigned char)*len){
			for (;i<attr.length-2;i++){
				attr.value[i]=*p++;
			}
			*len=(unsigned char)*len-attr.length;
			//printf("Attr:%p,P:%p\n",*attribute,p);
			*attribute=p;//attribute+attr.length;
			//printf("Attr:%p,P:%p\n",*attribute,p);
		}
		else
			goto Err;
	}
	else {
		goto Err;
	}
	/*switch(attr.type){
		case 1:
			printf("USER-%s\n",attr.value);
			break;
		case 2:
			printf("PWD-%s\n",attr.value);
			break;
		default:
			printf("DEFAULT\n");
			break;
	}*/
	return attr;
Err:
	*len=-1;
	attr.type=80;
	attr.length=2;
	strcpy(attr.value,"ERROR");
	return attr;	
}
