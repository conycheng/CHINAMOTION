struct	nas_head_t 
{
	unsigned char begin[2];
	unsigned short length;
	unsigned short id;
	unsigned char operation;
	unsigned char encode;
	//unsigned char end[2];
};
typedef struct nas_head_t NAS_HEAD_T; 
struct attribute_t
{
	unsigned char	type;
	unsigned char	length;
	unsigned char	value[255];
};
typedef struct attribute_t ATTRIBUTE_T;
