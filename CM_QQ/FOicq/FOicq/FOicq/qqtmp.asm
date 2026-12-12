BITS 32
EXTERN memset
EXTERN malloc
EXTERN memcpy
EXTERN ntohl
EXTERN htonl
EXTERN htons
GLOBAL sub_49EDCF
GLOBAL sub_4A8309
GLOBAL sub_49EFA0
GLOBAL sub_49FE4A

SECTION .data
dword_570D08    dd    0 ;CDocument*
aCobject:        db 'CObject',0
off_527B20:     dd aCobject
                                  
                db    4 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db 0FFh ;  
                db 0FFh ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  


off_519168:      dd sub_4E61DF
                ;dd offset sub_40735B
                dd 0
                ;dd offset nullsub_24
                dd    0  ;
                db    0 ;  
                db    0 ;  
                db    0 ;  
                db    0 ;  
dword_562EF0:    dd 562F04h
dword_562EEC:    dd 4E4C66h
byte_56168C:     db 80h
unk_56168D:      db    0 ;               ; DATA XREF: sub_4A81EE+34o
                 db    0 ;  
                 db    0 ;  
unk_570D94:      db      0afh,41h,37h,4bh,30h,0fbh,39h,0ach,7bh,24h,0c7h,6eh,0f3h,9dh,61h,22h
SECTION .text


rand2:
                mov     eax,0deadh
                retn


HTONL:
		push	dword [esp+4]
		call	htonl
		add	esp,4
		retn	 4

NTOHL:
		push	dword [esp+4]
		call	ntohl
		add	esp,4
		retn	4

HTONS:
		push	dword [esp+4]
		call	htons
		add	esp,4
		retn 	4


sub_4A7917:

%define var_8     -8
%define var_4     -4
%define arg_0      8
%define arg_4     0Ch
%define arg_8     10h

                push    ebp
                mov     ebp, esp
                push    ecx
                push    ecx
                mov     ecx, [ebp+arg_0]
                push    esi
                push    edi
                mov     eax, [ecx]
                mov     edi, [ecx+4]
                mov     esi, [ecx+8]
                mov     edx, [ecx+0Ch]
                mov     [ebp+arg_0], eax
                mov     eax, [ebp+arg_8]
                sub     eax, 40h
                mov     [ebp+var_4], edi
                js      near loc_4A81EA
                add     eax, 40h
                push    ebx
                shr     eax, 6
                mov     [ebp+var_8], eax
                mov     eax, [ebp+arg_4]

loc_4A794B:                             ; CODE XREF: sub_4A7917+8CCj
                mov     ebx, edx
                xor     ebx, esi
                and     ebx, edi
                mov     edi, [ebp+arg_0]
                xor     ebx, edx
                add     ebx, [eax]
                lea     edi, [edi+ebx-28955B88h]
                mov     ebx, edi
                shr     ebx, 19h
                shl     edi, 7
                or      ebx, edi
                mov     edi, esi
                add     ebx, [ebp+var_4]
                xor     edi, [ebp+var_4]
                and     edi, ebx
                mov     [ebp+arg_0], ebx
                xor     edi, esi
                add     edi, [eax+4]
                lea     edx, [edx+edi-173848AAh]
                mov     edi, edx
                shr     edi, 14h
                shl     edx, 0Ch
                or      edi, edx
                mov     edx, [ebp+var_4]
                add     edi, ebx
                xor     edx, ebx
                and     edx, edi
                xor     edx, [ebp+var_4]
                add     edx, [eax+8]
                lea     esi, [esi+edx+242070DBh]
                mov     edx, esi
                shr     edx, 0Fh
                shl     esi, 11h
                or      edx, esi
                mov     esi, edi
                xor     esi, ebx
                add     edx, edi
                and     esi, edx
                xor     esi, ebx
                mov     ebx, [ebp+var_4]
                add     esi, [eax+0Ch]
                lea     esi, [ebx+esi-3E423112h]
                mov     ebx, esi
                shl     ebx, 16h
                shr     esi, 0Ah
                or      ebx, esi
                mov     esi, edi
                add     ebx, edx
                xor     esi, edx
                and     esi, ebx
                mov     [ebp+var_4], ebx
                mov     ebx, [ebp+arg_0]
                xor     esi, edi
                add     esi, [eax+10h]
                lea     esi, [ebx+esi-0A83F051h]
                mov     ebx, esi
                shr     ebx, 19h
                shl     esi, 7
                or      ebx, esi
                mov     esi, edx
                add     ebx, [ebp+var_4]
                xor     esi, [ebp+var_4]
                and     esi, ebx
                mov     [ebp+arg_0], ebx
                xor     esi, edx
                add     esi, [eax+14h]
                lea     edi, [edi+esi+4787C62Ah]
                mov     esi, edi
                shr     esi, 14h
                shl     edi, 0Ch
                or      esi, edi
                mov     edi, [ebp+var_4]
                add     esi, ebx
                xor     edi, ebx
                and     edi, esi
                xor     edi, [ebp+var_4]
                add     edi, [eax+18h]
                lea     edx, [edx+edi-57CFB9EDh]
                mov     edi, edx
                shr     edi, 0Fh
                shl     edx, 11h
                or      edi, edx
                mov     edx, esi
                add     edi, esi
                xor     edx, ebx
                and     edx, edi
                xor     edx, ebx
                mov     ebx, [ebp+var_4]
                add     edx, [eax+1Ch]
                lea     edx, [ebx+edx-2B96AFFh]
                mov     ebx, edx
                shl     ebx, 16h
                shr     edx, 0Ah
                or      ebx, edx
                mov     edx, esi
                add     ebx, edi
                xor     edx, edi
                and     edx, ebx
                mov     [ebp+var_4], ebx
                mov     ebx, [ebp+arg_0]
                xor     edx, esi
                add     edx, [eax+20h]
                lea     edx, [ebx+edx+698098D8h]
                mov     ebx, edx
                shr     ebx, 19h
                shl     edx, 7
                or      ebx, edx
                mov     edx, edi
                add     ebx, [ebp+var_4]
                xor     edx, [ebp+var_4]
                and     edx, ebx
                mov     [ebp+arg_0], ebx
                xor     edx, edi
                add     edx, [eax+24h]
                lea     esi, [esi+edx-74BB0851h]
                mov     edx, esi
                shr     edx, 14h
                shl     esi, 0Ch
                or      edx, esi
                mov     esi, [ebp+var_4]
                add     edx, ebx
                xor     esi, ebx
                and     esi, edx
                xor     esi, [ebp+var_4]
                add     esi, [eax+28h]
                lea     edi, [edi+esi-0A44Fh]
                mov     esi, edi
                shr     esi, 0Fh
                shl     edi, 11h
                or      esi, edi
                mov     edi, edx
                add     esi, edx
                xor     edi, ebx
                and     edi, esi
                xor     edi, ebx
                mov     ebx, [ebp+var_4]
                add     edi, [eax+2Ch]
                lea     ebx, [ebx+edi-76A32842h]
                mov     edi, ebx
                shl     edi, 16h
                shr     ebx, 0Ah
                or      edi, ebx
                mov     ebx, edx
                add     edi, esi
                xor     ebx, esi
                and     ebx, edi
                mov     [ebp+var_4], edi
                mov     edi, [ebp+arg_0]
                xor     ebx, edx
                add     ebx, [eax+30h]
                lea     edi, [edi+ebx+6B901122h]
                mov     ebx, edi
                shr     ebx, 19h
                shl     edi, 7
                or      ebx, edi
                mov     edi, esi
                add     ebx, [ebp+var_4]
                xor     edi, [ebp+var_4]
                and     edi, ebx
                mov     [ebp+arg_0], ebx
                xor     edi, esi
                add     edi, [eax+34h]
                lea     edx, [edx+edi-2678E6Dh]
                mov     edi, edx
                shr     edi, 14h
                shl     edx, 0Ch
                or      edi, edx
                mov     edx, [ebp+var_4]
                add     edi, ebx
                xor     edx, ebx
                and     edx, edi
                mov     [ebp+arg_8], edi
                xor     edx, [ebp+var_4]
                add     edx, [eax+38h]
                lea     esi, [esi+edx-5986BC72h]
                mov     edx, esi
                shr     edx, 0Fh
                shl     esi, 11h
                or      edx, esi
                mov     esi, edi
                add     edx, edi
                xor     esi, ebx
                and     esi, edx
                xor     esi, ebx
                mov     ebx, [ebp+var_4]
                add     esi, [eax+3Ch]
                lea     ebx, [ebx+esi+49B40821h]
                mov     esi, ebx
                shl     esi, 16h
                shr     ebx, 0Ah
                or      esi, ebx
                mov     ebx, edx
                add     esi, edx
                xor     ebx, esi
                and     ebx, edi
                mov     edi, [ebp+arg_0]
                xor     ebx, edx
                add     ebx, [eax+4]
                lea     ebx, [edi+ebx-9E1DA9Eh]
                mov     edi, ebx
                shr     edi, 1Bh
                shl     ebx, 5
                or      edi, ebx
                mov     ebx, esi
                add     edi, esi
                xor     ebx, edi
                mov     [ebp+arg_0], edi
                mov     edi, [ebp+arg_8]
                and     ebx, edx
                xor     ebx, esi
                add     ebx, [eax+18h]
                lea     ebx, [edi+ebx-3FBF4CC0h]
                mov     edi, ebx
                shr     edi, 17h
                shl     ebx, 9
                or      edi, ebx
                add     edi, [ebp+arg_0]
                mov     [ebp+arg_8], edi
                xor     edi, [ebp+arg_0]
                and     edi, esi
                xor     edi, [ebp+arg_0]
                add     edi, [eax+2Ch]
                lea     edx, [edx+edi+265E5A51h]
                mov     edi, edx
                shr     edi, 12h
                shl     edx, 0Eh
                or      edi, edx
                mov     edx, [ebp+arg_8]
                add     edi, [ebp+arg_8]
                xor     edx, edi
                and     edx, [ebp+arg_0]
                xor     edx, [ebp+arg_8]
                add     edx, [eax]
                lea     esi, [esi+edx-16493856h]
                mov     edx, esi
                shl     edx, 14h
                shr     esi, 0Ch
                or      edx, esi
                mov     esi, edi
                add     edx, edi
                xor     esi, edx
                and     esi, [ebp+arg_8]
                xor     esi, edi
                add     esi, [eax+14h]
                mov     ebx, [ebp+arg_0]
                lea     ebx, [ebx+esi-29D0EFA3h]
                mov     esi, ebx
                shr     esi, 1Bh
                shl     ebx, 5
                or      esi, ebx
                mov     ebx, edx
                add     esi, edx
                xor     ebx, esi
                mov     [ebp+arg_0], esi
                mov     esi, [ebp+arg_8]
                and     ebx, edi
                xor     ebx, edx
                add     ebx, [eax+28h]
                lea     ebx, [esi+ebx+2441453h]
                mov     esi, ebx
                shr     esi, 17h
                shl     ebx, 9
                or      esi, ebx
                mov     ebx, [ebp+arg_0]
                add     esi, [ebp+arg_0]
                mov     [ebp+arg_8], esi
                xor     esi, [ebp+arg_0]
                and     esi, edx
                xor     esi, [ebp+arg_0]
                add     esi, [eax+3Ch]
                lea     edi, [edi+esi-275E197Fh]
                mov     esi, edi
                shr     esi, 12h
                shl     edi, 0Eh
                or      esi, edi
                mov     edi, [ebp+arg_8]
                add     esi, [ebp+arg_8]
                xor     edi, esi
                and     edi, [ebp+arg_0]
                xor     edi, [ebp+arg_8]
                add     edi, [eax+10h]
                lea     edx, [edx+edi-182C0438h]
                mov     edi, edx
                shl     edi, 14h
                shr     edx, 0Ch
                or      edi, edx
                mov     edx, esi
                add     edi, esi
                xor     edx, edi
                and     edx, [ebp+arg_8]
                xor     edx, esi
                add     edx, [eax+24h]
                lea     ebx, [ebx+edx+21E1CDE6h]
                mov     edx, ebx
                shr     edx, 1Bh
                shl     ebx, 5
                or      edx, ebx
                mov     ebx, edi
                add     edx, edi
                xor     ebx, edx
                mov     [ebp+arg_0], edx
                mov     edx, [ebp+arg_8]
                and     ebx, esi
                xor     ebx, edi
                add     ebx, [eax+38h]
                lea     ebx, [edx+ebx-3CC8F82Ah]
                mov     edx, ebx
                shr     edx, 17h
                shl     ebx, 9
                or      edx, ebx
                add     edx, [ebp+arg_0]
                mov     [ebp+arg_8], edx
                xor     edx, [ebp+arg_0]
                and     edx, edi
                xor     edx, [ebp+arg_0]
                add     edx, [eax+0Ch]
                lea     esi, [esi+edx-0B2AF279h]
                mov     edx, esi
                shr     edx, 12h
                shl     esi, 0Eh
                or      edx, esi
                mov     esi, [ebp+arg_8]
                add     edx, [ebp+arg_8]
                xor     esi, edx
                and     esi, [ebp+arg_0]
                mov     ebx, [ebp+arg_0]
                xor     esi, [ebp+arg_8]
                add     esi, [eax+20h]
                lea     edi, [edi+esi+455A14EDh]
                mov     esi, edi
                shr     edi, 0Ch
                shl     esi, 14h
                or      esi, edi
                mov     edi, edx
                add     esi, edx
                xor     edi, esi
                and     edi, [ebp+arg_8]
                xor     edi, edx
                add     edi, [eax+34h]
                lea     ebx, [ebx+edi-561C16FBh]
                mov     edi, ebx
                shr     edi, 1Bh
                shl     ebx, 5
                or      edi, ebx
                mov     ebx, esi
                add     edi, esi
                xor     ebx, edi
                mov     [ebp+arg_0], edi
                mov     edi, [ebp+arg_8]
                and     ebx, edx
                xor     ebx, esi
                add     ebx, [eax+8]
                lea     ebx, [edi+ebx-3105C08h]
                mov     edi, ebx
                shr     edi, 17h
                shl     ebx, 9
                or      edi, ebx
                mov     ebx, [ebp+arg_0]
                add     edi, [ebp+arg_0]
                mov     [ebp+arg_8], edi
                xor     edi, [ebp+arg_0]
                and     edi, esi
                xor     edi, [ebp+arg_0]
                add     edi, [eax+1Ch]
                lea     edx, [edx+edi+676F02D9h]
                mov     edi, edx
                shr     edi, 12h
                shl     edx, 0Eh
                or      edi, edx
                mov     edx, [ebp+arg_8]
                add     edi, [ebp+arg_8]
                xor     edx, edi
                mov     [ebp+arg_4], edi
                mov     [ebp+var_4], edx
                and     edx, ebx
                xor     edx, [ebp+arg_8]
                add     edx, [eax+30h]
                lea     esi, [esi+edx-72D5B376h]
                mov     edx, esi
                shl     edx, 14h
                shr     esi, 0Ch
                or      edx, esi
                mov     esi, [ebp+var_4]
                add     edx, edi
                xor     esi, edx
                xor     edi, edx
                add     esi, [eax+14h]
                lea     ebx, [ebx+esi-5C6BEh]
                mov     esi, ebx
                shr     esi, 1Ch
                shl     ebx, 4
                or      esi, ebx
                mov     ebx, [ebp+arg_8]
                add     esi, edx
                xor     edi, esi
                add     edi, [eax+20h]
                lea     ebx, [ebx+edi-788E097Fh]
                mov     edi, ebx
                shr     edi, 15h
                shl     ebx, 0Bh
                or      edi, ebx
                add     edi, esi
                mov     [ebp+arg_8], edi
                xor     edi, edx
                xor     edi, esi
                add     edi, [eax+2Ch]
                mov     ebx, [ebp+arg_4]
                lea     ebx, [ebx+edi+6D9D6122h]
                mov     edi, ebx
                shr     edi, 10h
                shl     ebx, 10h
                or      edi, ebx
                mov     ebx, [ebp+arg_8]
                add     edi, [ebp+arg_8]
                xor     ebx, edi
                mov     [ebp+arg_4], edi
                mov     [ebp+var_4], ebx
                xor     ebx, esi
                add     ebx, [eax+38h]
                lea     edx, [edx+ebx-21AC7F4h]
                mov     ebx, [ebp+arg_8]
                mov     edi, edx
                shl     edi, 17h
                shr     edx, 9
                or      edi, edx
                mov     edx, [ebp+var_4]
                add     edi, [ebp+arg_4]
                xor     edx, edi
                add     edx, [eax+4]
                lea     esi, [esi+edx-5B4115BCh]
                mov     edx, esi
                shr     edx, 1Ch
                shl     esi, 4
                or      edx, esi
                mov     esi, [ebp+arg_4]
                add     edx, edi
                xor     esi, edi
                xor     esi, edx
                add     esi, [eax+10h]
                lea     ebx, [ebx+esi+4BDECFA9h]
                mov     esi, ebx
                shr     esi, 15h
                shl     ebx, 0Bh
                or      esi, ebx
                mov     ebx, [ebp+arg_4]
                add     esi, edx
                mov     [ebp+arg_8], esi
                xor     esi, edi
                xor     esi, edx
                add     esi, [eax+1Ch]
                lea     ebx, [ebx+esi-944B4A0h]
                mov     esi, ebx
                shr     esi, 10h
                shl     ebx, 10h
                or      esi, ebx
                mov     ebx, [ebp+arg_8]
                add     esi, [ebp+arg_8]
                xor     ebx, esi
                mov     [ebp+arg_4], esi
                mov     [ebp+var_4], ebx
                xor     ebx, edx
                add     ebx, [eax+28h]
                lea     edi, [edi+ebx-41404390h]
                mov     ebx, [ebp+arg_8]
                mov     esi, edi
                shl     esi, 17h
                shr     edi, 9
                or      esi, edi
                mov     edi, [ebp+var_4]
                add     esi, [ebp+arg_4]
                xor     edi, esi
                add     edi, [eax+34h]
                lea     edx, [edx+edi+289B7EC6h]
                mov     edi, edx
                shr     edi, 1Ch
                shl     edx, 4
                or      edi, edx
                mov     edx, [ebp+arg_4]
                add     edi, esi
                xor     edx, esi
                xor     edx, edi
                add     edx, [eax]
                lea     ebx, [ebx+edx-155ED806h]
                mov     edx, ebx
                shr     edx, 15h
                shl     ebx, 0Bh
                or      edx, ebx
                mov     ebx, [ebp+arg_4]
                add     edx, edi
                mov     [ebp+arg_8], edx
                xor     edx, esi
                xor     edx, edi
                add     edx, [eax+0Ch]
                lea     ebx, [ebx+edx-2B10CF7Bh]
                mov     edx, ebx
                shr     edx, 10h
                shl     ebx, 10h
                or      edx, ebx
                mov     ebx, [ebp+arg_8]
                add     edx, [ebp+arg_8]
                xor     ebx, edx
                mov     [ebp+arg_4], edx
                mov     [ebp+var_4], ebx
                xor     ebx, edi
                add     ebx, [eax+18h]
                lea     esi, [esi+ebx+4881D05h]
                mov     ebx, [ebp+arg_8]
                mov     edx, esi
                shl     edx, 17h
                shr     esi, 9
                or      edx, esi
                mov     esi, [ebp+var_4]
                add     edx, [ebp+arg_4]
                xor     esi, edx
                add     esi, [eax+24h]
                lea     edi, [edi+esi-262B2FC7h]
                mov     esi, edi
                shr     esi, 1Ch
                shl     edi, 4
                or      esi, edi
                mov     edi, [ebp+arg_4]
                add     esi, edx
                xor     edi, edx
                xor     edi, esi
                add     edi, [eax+30h]
                lea     ebx, [ebx+edi-1924661Bh]
                mov     edi, ebx
                shr     edi, 15h
                shl     ebx, 0Bh
                or      edi, ebx
                mov     ebx, [ebp+arg_4]
                add     edi, esi
                mov     [ebp+arg_8], edi
                xor     edi, edx
                xor     edi, esi
                add     edi, [eax+3Ch]
                lea     ebx, [ebx+edi+1FA27CF8h]
                mov     edi, ebx
                shr     edi, 10h
                shl     ebx, 10h
                or      edi, ebx
                mov     ebx, [ebp+arg_8]
                add     edi, [ebp+arg_8]
                xor     ebx, edi
                mov     [ebp+arg_4], edi
                xor     ebx, esi
                add     ebx, [eax+8]
                lea     edx, [edx+ebx-3B53A99Bh]
                mov     ebx, [ebp+arg_8]
                mov     edi, edx
                shl     edi, 17h
                shr     edx, 9
                or      edi, edx
                mov     edx, ebx
                add     edi, [ebp+arg_4]
                not     edx
                or      edx, edi
                xor     edx, [ebp+arg_4]
                add     edx, [eax]
                lea     esi, [esi+edx-0BD6DDBCh]
                mov     edx, esi
                shr     edx, 1Ah
                shl     esi, 6
                or      edx, esi
                mov     esi, [ebp+arg_4]
                add     edx, edi
                not     esi
                or      esi, edx
                xor     esi, edi
                add     esi, [eax+1Ch]
                lea     ebx, [ebx+esi+432AFF97h]
                mov     esi, ebx
                shr     esi, 16h
                shl     ebx, 0Ah
                or      esi, ebx
                mov     ebx, edi
                add     esi, edx
                not     ebx
                or      ebx, esi
                mov     [ebp+arg_8], esi
                mov     esi, [ebp+arg_4]
                xor     ebx, edx
                add     ebx, [eax+38h]
                lea     ebx, [esi+ebx-546BDC59h]
                mov     esi, ebx
                shr     esi, 11h
                shl     ebx, 0Fh
                or      esi, ebx
                mov     ebx, edx
                add     esi, [ebp+arg_8]
                not     ebx
                or      ebx, esi
                mov     [ebp+arg_4], esi
                mov     esi, ebx
                mov     ebx, [ebp+arg_8]
                xor     esi, ebx
                add     esi, [eax+14h]
                lea     edi, [edi+esi-36C5FC7h]
                mov     esi, edi
                shl     esi, 15h
                shr     edi, 0Bh
                or      esi, edi
                mov     edi, ebx
                add     esi, [ebp+arg_4]
                not     edi
                or      edi, esi
                xor     edi, [ebp+arg_4]
                add     edi, [eax+30h]
                lea     edx, [edx+edi+655B59C3h]
                mov     edi, edx
                shr     edi, 1Ah
                shl     edx, 6
                or      edi, edx
                mov     edx, [ebp+arg_4]
                add     edi, esi
                not     edx
                or      edx, edi
                xor     edx, esi
                add     edx, [eax+0Ch]
                lea     ebx, [ebx+edx-70F3336Eh]
                mov     edx, ebx
                shr     edx, 16h
                shl     ebx, 0Ah
                or      edx, ebx
                mov     ebx, esi
                add     edx, edi
                not     ebx
                or      ebx, edx
                mov     [ebp+arg_8], edx
                mov     edx, [ebp+arg_4]
                xor     ebx, edi
                add     ebx, [eax+28h]
                lea     ebx, [edx+ebx-100B83h]
                mov     edx, ebx
                shr     edx, 11h
                shl     ebx, 0Fh
                or      edx, ebx
                mov     ebx, edi
                add     edx, [ebp+arg_8]
                not     ebx
                or      ebx, edx
                mov     [ebp+arg_4], edx
                mov     edx, ebx
                mov     ebx, [ebp+arg_8]
                xor     edx, ebx
                add     edx, [eax+4]
                lea     esi, [esi+edx-7A7BA22Fh]
                mov     edx, esi
                shl     edx, 15h
                shr     esi, 0Bh
                or      edx, esi
                mov     esi, ebx
                add     edx, [ebp+arg_4]
                not     esi
                or      esi, edx
                xor     esi, [ebp+arg_4]
                add     esi, [eax+20h]
                lea     edi, [edi+esi+6FA87E4Fh]
                mov     esi, edi
                shr     esi, 1Ah
                shl     edi, 6
                or      esi, edi
                mov     edi, [ebp+arg_4]
                add     esi, edx
                not     edi
                or      edi, esi
                xor     edi, edx
                add     edi, [eax+3Ch]
                lea     ebx, [ebx+edi-1D31920h]
                mov     edi, ebx
                shr     edi, 16h
                shl     ebx, 0Ah
                or      edi, ebx
                mov     ebx, edx
                add     edi, esi
                not     ebx
                or      ebx, edi
                mov     [ebp+arg_8], edi
                mov     edi, [ebp+arg_4]
                xor     ebx, esi
                add     ebx, [eax+18h]
                lea     ebx, [edi+ebx-5CFEBCECh]
                mov     edi, ebx
                shr     edi, 11h
                shl     ebx, 0Fh
                or      edi, ebx
                mov     ebx, esi
                add     edi, [ebp+arg_8]
                not     ebx
                or      ebx, edi
                mov     [ebp+arg_4], edi
                mov     edi, ebx
                mov     ebx, [ebp+arg_8]
                xor     edi, ebx
                add     edi, [eax+34h]
                lea     edx, [edx+edi+4E0811A1h]
                mov     edi, edx
                shl     edi, 15h
                shr     edx, 0Bh
                or      edi, edx
                mov     edx, ebx
                add     edi, [ebp+arg_4]
                not     edx
                or      edx, edi
                mov     [ebp+var_4], edi
                xor     edx, [ebp+arg_4]
                add     edx, [eax+10h]
                lea     esi, [esi+edx-8AC817Eh]
                mov     edx, esi
                shr     edx, 1Ah
                shl     esi, 6
                or      edx, esi
                mov     esi, [ebp+arg_4]
                add     edx, edi
                mov     [ebp+arg_0], edx
                mov     edx, esi
                not     edx
                or      edx, [ebp+arg_0]
                xor     edx, edi
                add     edx, [eax+2Ch]
                lea     edx, [ebx+edx-42C50DCBh]
                mov     ebx, edx
                shr     ebx, 16h
                shl     edx, 0Ah
                or      ebx, edx
                add     ebx, [ebp+arg_0]
                mov     edx, ebx
                mov     ebx, [ebp+var_4]
                not     edi
                or      edi, edx
                add     eax, 40h
                xor     edi, [ebp+arg_0]
                add     edi, [eax-38h]
                lea     esi, [esi+edi+2AD7D2BBh]
                mov     edi, esi
                shr     edi, 11h
                shl     esi, 0Fh
                or      edi, esi
                add     edi, edx
                mov     esi, edi
                mov     edi, [ebp+arg_0]
                not     edi
                or      edi, esi
                xor     edi, edx
                add     edx, [ecx+0Ch]
                add     edi, [eax-1Ch]
                mov     [ecx+0Ch], edx
                lea     edi, [ebx+edi-14792C6Fh]
                mov     ebx, [ecx]
                add     [ebp+arg_0], ebx
                mov     ebx, edi
                shl     ebx, 15h
                shr     edi, 0Bh
                or      ebx, edi
                add     ebx, [ecx+4]
                add     ebx, esi
                add     esi, [ecx+8]
                dec     dword [ebp+var_8]
                mov     edi, ebx
                mov     ebx, [ebp+arg_0]
                mov     [ebp+var_4], edi
                mov     [ecx], ebx
                mov     [ecx+4], edi
                mov     [ecx+8], esi
                jnz     near loc_4A794B
                pop     ebx

loc_4A81EA:                             ; CODE XREF: sub_4A7917+21j
                pop     edi
                pop     esi
                leave
                retn



__EH_prolog:
                push    dword 0FFFFFFFFh
                push    eax
                ;mov     eax, large fs:0
                push    eax
                mov     eax, [esp+0Ch]
                ;mov     large fs:0, esp
                mov     dword  [esp+0Ch], ebp
                lea     ebp, [esp+0Ch]
                push    eax
                retn


sub_407402:
                xor     eax, eax
                mov     [ecx+4], eax
                mov     [ecx+8], eax
                mov     [ecx+0Ch], eax
                mov     [ecx+10h], eax
                mov     [ecx+14h], eax
                retn


sub_4E61DF:      
                mov     eax,  off_527B20
                retn

sub_40732C:
                ;mov     eax, offset unknown_libname_1695
                mov     eax, 0
                call    __EH_prolog
                push    ecx
                push    esi
                mov     esi, ecx
                mov     [ebp-10h], esi
                and     dword  [ebp-4], 0
                mov     dword  [esi],off_519168
                call    sub_407402
                mov     ecx, [ebp-0Ch]
                mov     eax, esi
                pop     esi
                ;mov     large fs:0, ecx
                leave
                retn






sub_4A53CC:
                ;mov     eax, offset unknown_libname_3028
                mov     eax,0
                call    __EH_prolog
                push    ecx
                push    esi
                push    dword 3Ch
                call    malloc  ;new
                mov     esi, eax
                pop     ecx
                mov     [ebp-10h], esi
                xor     eax, eax
                cmp     esi, eax
                mov     [ebp-4], eax
                jz      short loc_4A53F7
                mov     ecx, esi
                call    sub_40732C      ; constructor
                mov     eax, esi

loc_4A53F7:                             ; CODE XREF: sub_4A53CC+20j
                mov     ecx, [ebp-0Ch]
                pop     esi
                ;mov     large fs:0, ecx
                leave
                retn



sub_49F361:
                push    esi
                call    sub_4A53CC
                push    dword 54h
                mov     esi, eax
                call    malloc      ; malloc a buffer will later be refer by  4a84b4
                pop     ecx
                xor     ecx, ecx
                cmp     eax, ecx
                jz      short loc_49F382
                mov     edx, [dword_562EF0]
                mov     [eax+4Ch], edx
                jmp     short loc_49F384

loc_49F382:                             ; CODE XREF: sub_49F361+14j
                xor     eax, eax

loc_49F384:                             ; CODE XREF: sub_49F361+1Fj
                mov     [esi+38h], eax
                mov     [eax+14h], ecx
                mov     [eax+18h], ecx
                mov     [eax+1Ch], ecx
                mov     [eax+44h], ecx
                mov     [eax+22h], cx
                mov     [eax+48h], ecx
                mov     eax, esi
                pop     esi
                retn




sub_4E4C80:

%define arg_0   0Ch

                push    esi
                push    edi
                mov     edi, [esp+arg_0]

loc_4E4C86:                             ; CODE XREF: sub_4E4C80+22j
                push    edi
                call    malloc
                mov     esi, eax
                pop     ecx
                test    esi, esi
                jnz     short loc_4E4CA4
                mov     eax, [dword_562EEC]
                test    eax, eax
                jz      short loc_4E4CA4
                push    edi
                call    eax ; sub_4E4C66
                test    eax, eax
                pop     ecx
                jnz     short loc_4E4C86

loc_4E4CA4:                             ; CODE XREF: sub_4E4C80+11j
                                        ; sub_4E4C80+1Aj
                mov     eax, esi
                pop     edi
                pop     esi
                retn




sub_49F6FE:

%define arg_0         8
%define arg_4         0Ch
%define hostshort     10h
%define arg_C         14h
%define arg_10        18h
%define hostlong      1Ch
%define arg_18        20h

                push    ebp
                mov     ebp, esp
                push    ebx
                mov     ebx, [ebp+arg_10]
                push    esi
                push    edi
                mov     edi, [ebp+arg_4]
                lea     eax, [ebx+0Ch]
                push    eax
                mov     [edi], eax
                call    malloc      ; get the buffer to eax
                mov     esi, [ebp+arg_0]
                push    ebx
                push    dword [ebp+arg_C]
                mov     [esi], eax      ; change [esi]
                add     eax, 0Bh
                push    eax
                call    memcpy         ; copy smt to the new buf
                mov     eax, [esi]
                add     esp, 10h
                mov     byte  [ebp+arg_10+2], 5
                mov     byte  [ebp+arg_10+3], 3
                mov     cx, word  [ebp+arg_10+2]
                push    dword  [ebp+hostshort] ; hostshort
                mov     byte  [eax], 2 ; begin fill content
                mov     eax, [esi]
                mov     [eax+1], cx
                call    HTONS
                mov     ecx, [esi]
                push    dword [ebp+arg_18]    ; hostshort
                mov     [ecx+3], ax
                call    HTONS
                mov     ecx, [esi]
                push    dword [ebp+hostlong]  ; hostlong
                mov     [ecx+5], ax
                call    HTONL
                mov     ecx, [esi]
                mov     [ecx+7], eax
                mov     eax, [edi]
                mov     ecx, [esi]
                pop     edi
                pop     esi
                pop     ebx
                mov     byte  [eax+ecx-1], 3
                pop     ebp
                retn    1Ch



sub_4A52FD:

%define hWnd      8
%define arg_4     0Ch
%define arg_8     10h
%define arg_C     14h
%define arg_10    18h

                push    ebp
                mov     ebp, esp
                ;mov     eax, [ecx]
                push    esi
                call    sub_49F361;
                mov     esi, eax
                ;...
                mov     eax, [ebp+arg_8]
                mov     ecx, [ebp+arg_C]
                push    dword 1
                mov     [esi+24h], eax
                pop     eax
                mov     [esi+2Ch], ecx
                mov     [esi+28h], eax
                mov     [esi+30h], eax
                mov     eax, [ebp+arg_10]
                mov     [esi+34h], eax
                mov     eax, esi
                pop     esi
                pop     ebp
                retn    14h


sub_49F346:
%define arg_0     8
%define arg_4     0Ch
%define arg_8     10h
%define arg_C     14h
%define arg_10    18h

                push    ebp
                mov     ebp, esp
                push    dword [ebp+arg_10]
                push    dword [ebp+arg_C]
                push    dword [ebp+arg_8]
                push    dword [ebp+arg_4]
                push    dword [ebp+arg_0]
                call    sub_4A52FD
                pop     ebp
                retn    14h


sub_4A765F:

%define arg_0     8

                push    esi
                mov     esi, [esp+arg_0]
                push    dword 5Ch
                push    dword 0
                push    esi
                call    memset
                and     dword  [esi+10h], 0
                and     dword  [esi+14h], 0
                and     dword  [esi+58h], 0
                add     esp, 0Ch
                mov     dword  [esi], 67452301h
                mov     dword  [esi+4], 0EFCDAB89h
                mov     dword  [esi+8], 98BADCFEh
                mov     dword  [esi+0Ch], 10325476h
                pop     esi
                retn


sub_4A769A:

%define arg_0     8
%define arg_4     0Ch
%define arg_8     10h

                push    ebp
                mov     ebp, esp
                push    ebx
                push    esi
                push    edi
                mov     edi, [ebp+arg_8]
                test    edi, edi
                jz      near loc_4A7912
                mov     esi, [ebp+arg_0]
                mov     ecx, [esi+10h]
                lea     eax, [ecx+edi*8]
                cmp     eax, ecx
                jnb     short loc_4A76BB
                inc     dword  [esi+14h]

loc_4A76BB:                             ; CODE XREF: sub_4A769A+1Cj
                mov     ecx, edi
                mov     [esi+10h], eax
                shr     ecx, 1Dh
                add     [esi+14h], ecx
                mov     ecx, [esi+58h]
                test    ecx, ecx
                jz      near loc_4A788F
                mov     eax, ecx
                mov     edx, ecx
                add     ecx, edi
                lea     ebx, [esi+18h]
                sar     eax, 2
                and     edx, 3
                cmp     ecx, 40h
                mov     [ebp+arg_8], ebx
                jb      near loc_4A7789
                mov     ecx, [ebx+eax*4]
                sub     edx, 0
                jz      near loc_4A7702
                dec     edx
                jz      near loc_4A770B
                dec     edx
                jz      near loc_4A7717
                mov     ebx, [ebp+arg_4]
                dec     edx
                jz      near loc_4A7723
                jmp     short loc_4A772C

loc_4A7702:                             ; CODE XREF: sub_4A769A+58j
                mov     ebx, [ebp+arg_4]
                movzx   ecx, byte  [ebx]
                inc     ebx
                jmp     short loc_4A770E

loc_4A770B:                             ; CODE XREF: sub_4A769A+5Bj
                mov     ebx, [ebp+arg_4]

loc_4A770E:                             ; CODE XREF: sub_4A769A+6Fj
                xor     edx, edx
                mov     dh, [ebx]
                or      ecx, edx
                inc     ebx
                jmp     short loc_4A771A

loc_4A7717:                             ; CODE XREF: sub_4A769A+5Ej
                mov     ebx, [ebp+arg_4]

loc_4A771A:                             ; CODE XREF: sub_4A769A+7Bj
                movzx   edx, byte  [ebx]
                shl     edx, 10h
                or      ecx, edx
                inc     ebx

loc_4A7723:                             ; CODE XREF: sub_4A769A+64j
                movzx   edx, byte  [ebx]
                shl     edx, 18h
                or      ecx, edx
                inc     ebx

loc_4A772C:                             ; CODE XREF: sub_4A769A+66j
                mov     edx, [ebp+arg_8]
                push    dword 10h
                mov     [edx+eax*4], ecx
                inc     eax
                pop     ecx
                cmp     eax, ecx
                jge     short loc_4A776B
                lea     edx, [edx+eax*4]
                sub     ecx, eax
                mov     [ebp+arg_4], edx

loc_4A7742:                             ; CODE XREF: sub_4A769A+CFj
                movzx   eax, byte  [ebx]
                inc     ebx
                xor     edx, edx
                mov     dh, [ebx]
                or      eax, edx
                inc     ebx
                movzx   edx, byte  [ebx]
                shl     edx, 10h
                or      eax, edx
                inc     ebx
                movzx   edx, byte  [ebx]
                shl     edx, 18h
                or      eax, edx
                mov     edx, [ebp+arg_4]
                add     dword [ebp+arg_4], 4
                inc     ebx
                dec     ecx
                mov     [edx], eax
                jnz     short loc_4A7742

loc_4A776B:                             ; CODE XREF: sub_4A769A+9Ej
                mov     eax, [esi+58h]
                push    dword 40h
                push    dword [ebp+arg_8]
                lea     edi, [edi+eax-40h]
                push    esi
                call    sub_4A7917
                add     esp, 0Ch
                and     dword  [esi+58h], 0
                jmp     loc_4A7892

loc_4A7789:                             ; CODE XREF: sub_4A769A+4Cj
                mov     [esi+58h], ecx
                lea     esi, [edx+edi]
                cmp     esi, 4
                jnb     short loc_4A77D6
                mov     ecx, [ebx+eax*4]
                lea     eax, [ebx+eax*4]
                sub     edx, 0
                jz      short loc_4A77A7
                dec     edx
                jz      short loc_4A77B3
                dec     edx
                jz      short loc_4A77C4
                jmp     short loc_4A77CF

loc_4A77A7:                             ; CODE XREF: sub_4A769A+103j
                mov     esi, [ebp+arg_4]
                movzx   ecx, byte  [esi]
                inc     esi
                dec     edi
                jz      short loc_4A77CF
                jmp     short loc_4A77B6

loc_4A77B3:                             ; CODE XREF: sub_4A769A+106j
                mov     esi, [ebp+arg_4]

loc_4A77B6:                             ; CODE XREF: sub_4A769A+117j
                xor     edx, edx
                mov     dh, [esi]
                or      ecx, edx
                inc     esi
                dec     edi
                test    edi, edi
                jz      short loc_4A77CF
                jmp     short loc_4A77C7

loc_4A77C4:                             ; CODE XREF: sub_4A769A+109j
                mov     esi, [ebp+arg_4]

loc_4A77C7:                             ; CODE XREF: sub_4A769A+128j
                movzx   edx, byte  [esi]
                shl     edx, 10h
                or      ecx, edx

loc_4A77CF:                             ; CODE XREF: sub_4A769A+10Bj
                                        ; sub_4A769A+115j ...
                mov     [eax], ecx
                jmp     loc_4A7912

loc_4A77D6:                             ; CODE XREF: sub_4A769A+F8j
                mov     edi, [ebx+eax*4]
                mov     esi, ecx
                sar     esi, 2
                and     ecx, 3
                sub     edx, 0
                mov     [ebp+arg_8], ecx
                jz      short loc_4A77F7
                dec     edx
                jz      short loc_4A7800
                dec     edx
                jz      short loc_4A780C
                dec     edx
                mov     edx, [ebp+arg_4]
                jz      short loc_4A7818
                jmp     short loc_4A7821

loc_4A77F7:                             ; CODE XREF: sub_4A769A+14Dj
                mov     edx, [ebp+arg_4]
                movzx   edi, byte  [edx]
                inc     edx
                jmp     short loc_4A7803

loc_4A7800:                             ; CODE XREF: sub_4A769A+150j
                mov     edx, [ebp+arg_4]

loc_4A7803:                             ; CODE XREF: sub_4A769A+164j
                xor     ecx, ecx
                mov     ch, [edx]
                or      edi, ecx
                inc     edx
                jmp     short loc_4A780F

loc_4A780C:                             ; CODE XREF: sub_4A769A+153j
                mov     edx, [ebp+arg_4]

loc_4A780F:                             ; CODE XREF: sub_4A769A+170j
                movzx   ecx, byte  [edx]
                shl     ecx, 10h
                or      edi, ecx
                inc     edx

loc_4A7818:                             ; CODE XREF: sub_4A769A+159j
                movzx   ecx, byte  [edx]
                shl     ecx, 18h
                or      edi, ecx
                inc     edx

loc_4A7821:                             ; CODE XREF: sub_4A769A+15Bj
                mov     [ebx+eax*4], edi
                inc     eax
                cmp     eax, esi
                jge     short loc_4A785A
                sub     esi, eax
                lea     edi, [ebx+eax*4]
                mov     [ebp+arg_4], esi
                add     eax, esi

loc_4A7833:                             ; CODE XREF: sub_4A769A+1BEj
                movzx   esi, byte  [edx]
                inc     edx
                xor     ecx, ecx
                mov     ch, [edx]
                or      esi, ecx
                inc     edx
                movzx   ecx, byte  [edx]
                shl     ecx, 10h
                or      esi, ecx
                inc     edx
                movzx   ecx, byte  [edx]
                shl     ecx, 18h
                or      esi, ecx
                inc     edx
                mov     [edi], esi
                add     edi, 4
                dec     dword [ebp+arg_4]
                jnz     short loc_4A7833

loc_4A785A:                             ; CODE XREF: sub_4A769A+18Dj
                mov     ecx, [ebp+arg_8]
                test    ecx, ecx
                jz      near loc_4A7912
                xor     esi, esi
                add     edx, ecx
                dec     ecx
                jz      short loc_4A7881
                dec     ecx
                jz      short loc_4A787A
                dec     ecx
                jnz     short loc_4A7887
                movzx   esi, byte  [edx-1]
                dec     edx
                shl     esi, 10h

loc_4A787A:                             ; CODE XREF: sub_4A769A+1D3j
                dec     edx
                xor     ecx, ecx
                mov     ch, [edx]
                or      esi, ecx

loc_4A7881:                             ; CODE XREF: sub_4A769A+1D0j
                movzx   ecx, byte  [edx-1]
                or      esi, ecx

loc_4A7887:                             ; CODE XREF: sub_4A769A+1D6j
                mov     [ebx+eax*4], esi
                jmp     loc_4A7912

loc_4A788F:                             ; CODE XREF: sub_4A769A+31j
                mov     ebx, [ebp+arg_4]

loc_4A7892:                             ; CODE XREF: sub_4A769A+EAj
                test    bl, 3
                jnz     short loc_4A78B7
                mov     eax, edi
                shr     eax, 6
                test    eax, eax
                jle     short loc_4A78B7
                shl     eax, 6
                push    eax
                push    ebx
                push    esi
                mov     [ebp+arg_4], eax
                call    sub_4A7917
                add     ebx, [ebp+arg_4]
                add     esp, 0Ch
                sub     edi, [ebp+arg_4]

loc_4A78B7:                             ; CODE XREF: sub_4A769A+1FBj
                                        ; sub_4A769A+204j
                cmp     edi, 40h
                lea     eax, [esi+18h]
                jb      short loc_4A78F7
                mov     ecx, edi
                shr     ecx, 6
                mov     [ebp+arg_4], ecx

loc_4A78C7:                             ; CODE XREF: sub_4A769A+25Bj
                cmp     eax, ebx
                jz      short loc_4A78D7
                push    dword 40h
                push    ebx
                push    eax
                call    memcpy
                add     esp, 0Ch

loc_4A78D7:                             ; CODE XREF: sub_4A769A+22Fj
                lea     eax, [esi+18h]
                push    dword 40h
                push    eax
                push    esi
                add     ebx, 40h
                mov     [ebp+arg_8], eax
                call    sub_4A7917
                mov     eax, [ebp+arg_8]
                add     esp, 0Ch
                sub     edi, 40h
                dec     dword [ebp+arg_4]
                jnz     short loc_4A78C7

loc_4A78F7:                             ; CODE XREF: sub_4A769A+223j
                test    edi, edi
                mov     [esi+58h], edi
                jz      short loc_4A7912
                mov     ecx, edi
                push    edi
                sar     ecx, 2
                push    ebx
                push    eax
                and     dword  [eax+ecx*4], 0
                call    memcpy
                add     esp, 0Ch

loc_4A7912:                             ; CODE XREF: sub_4A769A+Bj
                                        ; sub_4A769A+137j ...
                pop     edi
                pop     esi
                pop     ebx
                pop     ebp
                retn


sub_4A81EE:

%define arg_0     0Ch
%define arg_4     10h

                push    ebx
                push    esi
                mov     esi, [esp+arg_4]
                push    edi
                mov     edx,  byte_56168C
                mov     ecx, [esi+58h]
                lea     ebx, [esi+18h]
                mov     eax, ecx
                and     ecx, 3
                sar     eax, 2
                sub     ecx, 0
                mov     edi, [ebx+eax*4]
                jz      short loc_4A821B
                dec     ecx
                jz      short loc_4A8227
                dec     ecx
                jz      short loc_4A822E
                dec     ecx
                jz      short loc_4A8237
                jmp     short loc_4A823F

loc_4A821B:                             ; CODE XREF: sub_4A81EE+20j
                movzx   edi, byte [byte_56168C]
                mov     edx,  unk_56168D

loc_4A8227:                             ; CODE XREF: sub_4A81EE+23j
                xor     ecx, ecx
                mov     ch, [edx]
                or      edi, ecx
                inc     edx

loc_4A822E:                             ; CODE XREF: sub_4A81EE+26j
                movzx   ecx, byte  [edx]
                shl     ecx, 10h
                or      edi, ecx
                inc     edx

loc_4A8237:                             ; CODE XREF: sub_4A81EE+29j
                movzx   ecx, byte  [edx]
                shl     ecx, 18h
                or      edi, ecx

loc_4A823F:                             ; CODE XREF: sub_4A81EE+2Bj
                mov     [ebx+eax*4], edi
                inc     eax
                cmp     dword  [esi+58h], 38h
                jl      short loc_4A8267
                push    dword 10h
                pop     ecx
                cmp     eax, ecx
                jge     short loc_4A8259
                lea     edi, [ebx+eax*4]
                sub     ecx, eax
                xor     eax, eax
                ;repe stosd
                rep     stosd

loc_4A8259:                             
                push    dword 40h
                push    ebx
                push    esi
                call    sub_4A7917
                add     esp, 0Ch
                xor     eax, eax

loc_4A8267:                             ; CODE XREF: sub_4A81EE+59j
                push    dword 0Eh
                pop     ecx
                cmp     eax, ecx
                jge     short loc_4A8277
                lea     edi, [ebx+eax*4]
                sub     ecx, eax
                xor     eax, eax
                ;repe stosd
                rep     stosd

loc_4A8277:                             ; CODE XREF: sub_4A81EE+7Ej
                mov     eax, [esi+10h]
                push    dword 40h
                mov     [ebx+38h], eax
                mov     eax, [esi+14h]
                push    ebx
                push    esi
                mov     [ebx+3Ch], eax
                call    sub_4A7917
                mov     eax, [esp+10h+arg_0]
                mov     ecx, [esi]
                add     esp, 0Ch
                mov     edx, ecx
                mov     [eax], cl
                inc     eax
                shr     edx, 8
                mov     [eax], dl
                mov     edx, ecx
                inc     eax
                pop     edi
                shr     edx, 10h
                mov     [eax], dl
                inc     eax
                shr     ecx, 18h
                mov     [eax], cl
                mov     ecx, [esi+4]
                inc     eax
                mov     edx, ecx
                shr     edx, 8
                mov     [eax], cl
                inc     eax
                mov     [eax], dl
                mov     edx, ecx
                inc     eax
                shr     edx, 10h
                mov     [eax], dl
                inc     eax
                shr     ecx, 18h
                mov     [eax], cl
                mov     ecx, [esi+8]
                inc     eax
                mov     edx, ecx
                shr     edx, 8
                mov     [eax], cl
                inc     eax
                mov     [eax], dl
                mov     edx, ecx
                inc     eax
                shr     edx, 10h
                mov     [eax], dl
                inc     eax
                shr     ecx, 18h
                mov     [eax], cl
                mov     ecx, [esi+0Ch]
                inc     eax
                mov     edx, ecx
                shr     edx, 8
                mov     [eax], cl
                inc     eax
                mov     [eax], dl
                mov     edx, ecx
                inc     eax
                shr     edx, 10h
                shr     ecx, 18h
                mov     [eax], dl
                mov     [eax+1], cl
                and     dword  [esi+58h], 0
                pop     esi
                pop     ebx
                retn




sub_4A8309:
%define var_5C   -5Ch
%define arg_0     8
%define arg_4     0Ch
%define arg_8     10h

                push    ebp
                mov     ebp, esp
                sub     esp, 5Ch
                lea     eax, [ebp+var_5C]
                push    eax
                call    sub_4A765F      ; bzero,and set some flags
                push    dword [ebp+arg_8]
                lea     eax, [ebp+var_5C]
                push    dword [ebp+arg_4]
                push    eax
                call    sub_4A769A      ; copy string
                lea     eax, [ebp+var_5C]
                push    eax
                push    dword [ebp+arg_0]
                call    sub_4A81EE      ; encode
                add     esp, 18h
                leave
                retn




sub_49E9B4:

%define var_10   -10h
%define var_C    -0Ch
%define var_8    -8
%define var_4    -4
%define arg_0     8
%define arg_4     0Ch
%define arg_8     10h

                push    ebp
                mov     ebp, esp
                sub     esp, 10h
                push    ebx
                push    esi
                mov     esi, [ebp+arg_0]
                push    edi
                push    dword  [esi] ; netlong
                call    NTOHL
                push    dword  [esi+4] ; netlong
                mov     edi, eax
                call    NTOHL
                mov     ebx, eax
                mov     eax, [ebp+arg_4]
                lea     ecx, [ebp+var_10]
                lea     esi, [ebp+var_10]
                sub     eax, ecx
                mov     dword [ebp+arg_0], 4
                mov     [ebp+arg_4], eax
                jmp     short loc_49E9ED

loc_49E9EA:                             ; CODE XREF: sub_49E9B4+49j
                mov     eax, [ebp+arg_4]

loc_49E9ED:                             ; CODE XREF: sub_49E9B4+34j
                push    dword  [eax+esi] ; netlong
                call    NTOHL
                mov     [esi], eax
                add     esi, 4
                dec     dword [ebp+arg_0]
                jnz     short loc_49E9EA
                push    dword 10h
                xor     eax, eax
                pop     ecx

loc_49EA04:                             ; CODE XREF: sub_49E9B4+88j
                mov     edx, ebx
                mov     esi, ebx
                shr     edx, 5
                add     edx, [ebp+var_C]
                sub     eax, 61C88647h
                shl     esi, 4
                add     esi, [ebp+var_10]
                xor     edx, esi
                lea     esi, [eax+ebx]
                xor     edx, esi
                add     edi, edx
                mov     edx, edi
                mov     esi, edi
                shr     edx, 5
                add     edx, [ebp+var_4]
                shl     esi, 4
                add     esi, [ebp+var_8]
                xor     edx, esi
                lea     esi, [eax+edi]
                xor     edx, esi
                add     ebx, edx
                dec     ecx
                jnz     short loc_49EA04
                push    edi             ; hostlong
                call    HTONL
                mov     esi, [ebp+arg_8]
                push    ebx             ; hostlong
                mov     [esi], eax
                call    HTONL
                mov     [esi+4], eax
                pop     edi
                pop     esi
                pop     ebx
                leave
                retn



sub_49EDCF:

%define var_18       -18h
%define var_11       -11h
%define var_10       -10h
%define var_8        -8
%define var_4        -4
%define arg_0         8
%define arg_4         0Ch
%define arg_8         10h
%define arg_C         14h
%define arg_10        18h

                push    ebp
                mov     ebp, esp
                sub     esp, 18h
                mov     eax, [ebp+arg_4]
                push    ebx
                push    esi
                push    edi
                add     eax, 0Ah
                push    dword 8
                cdq
                pop     ecx
                idiv    ecx
                mov     ebx, edx
                test    ebx, ebx
                jz      short loc_49EDF0
                push    ecx
                pop     eax
                sub     eax, ebx
                mov     ebx, eax

loc_49EDF0:                             ; CODE XREF: sub_49EDCF+19j
                call    rand2
                and     al, 0F8h
                push    dword 1
                or      al, bl
                pop     esi
                mov     [ebp+var_10], al
                mov     eax, ebx
                dec     ebx
                test    eax, eax
                jz      short loc_49EE16
                lea     edi, [ebx+1]

loc_49EE09:                             ; CODE XREF: sub_49EDCF+45j
                call    rand2
                mov     [ebp+esi+var_10], al
                inc     esi
                dec     edi
                jnz     short loc_49EE09

loc_49EE16:                             ; CODE XREF: sub_49EDCF+35j
                xor     eax, eax
                lea     edi, [ebp+var_18]
                stosd
                stosd
                mov     eax, [ebp+arg_10]
                lea     ebx, [ebp+var_18]
                lea     edi, [ebp+var_18]
                mov     dword [ebp+var_4], 1
                and     dword  [eax], 0
                sub     ebx, [ebp+arg_C]

loc_49EE33:                             ; CODE XREF: sub_49EDCF+D2j
                cmp     esi, 8
                jge     short loc_49EE48
                call    rand2
                mov     [ebp+esi+var_10], al
                inc     esi
                inc     dword [ebp+var_4]
                cmp     esi, 8

loc_49EE48:                             ; CODE XREF: sub_49EDCF+67j
                jnz     short loc_49EE9D
                lea     eax, [ebp+var_10]
                xor     esi, esi
                sub     edi, eax

loc_49EE51:                             ; CODE XREF: sub_49EDCF+8Fj
                lea     eax, [ebp+esi+var_10]
                mov     cl, [edi+eax]
                xor     [eax], cl
                inc     esi
                cmp     esi, 8
                jl      short loc_49EE51
                push    dword [ebp+arg_C]
                lea     eax, [ebp+var_10]
                push    dword [ebp+arg_8]
                push    eax
                call    sub_49E9B4
                mov     ecx, [ebp+arg_C]
                add     esp, 0Ch
                mov     [ebp+var_8], ebx
                push    dword 8
                pop     esi

loc_49EE7B:                             ; CODE XREF: sub_49EDCF+B3j
                mov     al, [ebx+ecx]
                xor     [ecx], al
                inc     ecx
                dec     esi
                jnz     short loc_49EE7B
                mov     eax, [ebp+arg_10]
                lea     esi, [ebp+var_10]
                lea     edi, [ebp+var_18]
                add     dword  [eax], 8
                movsd
                movsd
                mov     edi, [ebp+arg_C]
                xor     esi, esi
                mov     [ebp+arg_C], ecx
                sub     ebx, 8

loc_49EE9D:                             ; CODE XREF: sub_49EDCF+79j
                cmp     dword [ebp+var_4], 2
                jle     near loc_49EE33
                cmp     dword [ebp+arg_4], 0
                jz      near loc_49EF22
                lea     ebx, [ebp+var_18]
                sub     ebx, [ebp+arg_C]

loc_49EEAF:                             ; CODE XREF: sub_49EDCF+151j
                cmp     esi, 8
                jge     short loc_49EEC7
                mov     eax, [ebp+arg_0]
                inc     esi
                inc     dword [ebp+arg_0]
                dec     dword [ebp+arg_4]
                mov     al, [eax]
                cmp     esi, 8
                mov     [ebp+esi+var_11], al

loc_49EEC7:                             ; CODE XREF: sub_49EDCF+E3j
                jnz     short loc_49EF1C
                lea     eax, [ebp+var_10]
                xor     esi, esi
                sub     edi, eax

loc_49EED0:                             ; CODE XREF: sub_49EDCF+10Ej
                lea     eax, [ebp+esi+var_10]
                mov     cl, [edi+eax]
                xor     [eax], cl
                inc     esi
                cmp     esi, 8
                jl      short loc_49EED0
                push    dword [ebp+arg_C]
                lea     eax, [ebp+var_10]
                push    dword [ebp+arg_8]
                push    eax
                call    sub_49E9B4
                mov     ecx, [ebp+arg_C]
                add     esp, 0Ch
                mov     [ebp+var_8], ebx
                push    dword 8
                pop     esi

loc_49EEFA:                             ; CODE XREF: sub_49EDCF+132j
                mov     al, [ebx+ecx]
                xor     [ecx], al
                inc     ecx
                dec     esi
                jnz     short loc_49EEFA
                mov     eax, [ebp+arg_10]
                lea     esi, [ebp+var_10]
                lea     edi, [ebp+var_18]
                add     dword  [eax], 8
                movsd
                movsd
                mov     edi, [ebp+arg_C]
                xor     esi, esi
                mov     [ebp+arg_C], ecx
                sub     ebx, 8

loc_49EF1C:                             ; CODE XREF: sub_49EDCF+F8j
                cmp     dword [ebp+arg_4], 0
                jnz     near loc_49EEAF

loc_49EF22:                             ; CODE XREF: sub_49EDCF+D8j
                lea     ebx, [ebp+var_18]
                mov     dword [ebp+var_4], 1
                sub     ebx, [ebp+arg_C]

loc_49EF2F:                             ; CODE XREF: sub_49EDCF+1CAj
                cmp     esi, 8
                jge     short loc_49EF40
                and     dword [ebp+esi+var_10], 0
                inc     esi
                inc     dword [ebp+var_4]
                cmp     esi, 8

loc_49EF40:                             ; CODE XREF: sub_49EDCF+163j
                jnz     short loc_49EF95
                lea     eax, [ebp+var_10]
                xor     esi, esi
                sub     edi, eax

loc_49EF49:                             ; CODE XREF: sub_49EDCF+187j
                lea     eax, [ebp+esi+var_10]
                mov     cl, [edi+eax]
                xor     [eax], cl
                inc     esi
                cmp     esi, 8
                jl      short loc_49EF49
                push    dword [ebp+arg_C]
                lea     eax, [ebp+var_10]
                push    dword [ebp+arg_8]
                push    eax
                call    sub_49E9B4
                mov     ecx, [ebp+arg_C]
                add     esp, 0Ch
                mov     [ebp+var_8], ebx
                push    dword 8
                pop     esi

loc_49EF73:                             ; CODE XREF: sub_49EDCF+1ABj
                mov     al, [ebx+ecx]
                xor     [ecx], al
                inc     ecx
                dec     esi
                jnz     short loc_49EF73
                mov     eax, [ebp+arg_10]
                lea     esi, [ebp+var_10]
                lea     edi, [ebp+var_18]
                add     dword  [eax], 8
                movsd
                movsd
                mov     edi, [ebp+arg_C]
                xor     esi, esi
                mov     [ebp+arg_C], ecx
                sub     ebx, 8

loc_49EF95:                             ; CODE XREF: sub_49EDCF+171j
                cmp     dword [ebp+var_4], 7
                jle     near loc_49EF2F
                pop     edi
                pop     esi
                pop     ebx
                leave
                retn

; Attributes: bp-based frame

sub_49F31B:

%define arg_0     8

                push    ebp
                mov     ebp, esp
                mov     eax, [ebp+arg_0]
                mov     edx, [eax+14h]
                test    edx, edx
                jnz     short loc_49F330
                lea     eax, [ecx+0F4h]
                jmp     short loc_49F342

loc_49F330:                             ; CODE XREF: sub_49F31B+Bj
                cmp     edx, 1
                jz      short loc_49F342
                cmp     edx, 2
                jnz     short loc_49F33F
                mov     eax, [eax+10h]
                jmp     short loc_49F342

loc_49F33F:                             ; CODE XREF: sub_49F31B+1Dj
                mov     eax, [ebp+arg_0]

loc_49F342:                             ; CODE XREF: sub_49F31B+13j
                                        ; sub_49F31B+18j ...
                pop     ebp
                retn    4






sub_49F837:

%define arg_0      8
%define arg_4      0Ch
%define arg_8      10h
%define arg_C      14h
%define arg_10     18h

                push    ebp
                mov     ebp, esp
                cmp     dword [ebp+arg_8], 0
                push    esi
                mov     esi, [ebp+arg_4]
                jz      short loc_49F867
                lea     eax, [esi+12h]
                push    eax
                call    malloc
                push    dword [ebp+arg_10]
                mov     ecx, [ebp+arg_C]
                push    eax             ; new buffer address
                mov     [ecx], eax
                push    dword [ebp+arg_8]
                push    esi
                push    dword [ebp+arg_0]
                call    sub_49EDCF      ; encrypt
                add     esp, 18h
                jmp     short loc_49F885

loc_49F867:                             ; CODE XREF: sub_49F837+Bj
                push    esi
                call    malloc
                mov     ecx, [ebp+arg_C]
                push    esi
                push    dword [ebp+arg_0]
                mov     [ecx], eax
                mov     eax, [ebp+arg_10]
                mov     [eax], esi
                push    dword  [ecx]
                call    memcpy
                add     esp, 10h

loc_49F885:                             ; CODE XREF: sub_49F837+2Ej
                pop     esi
                pop     ebp
                retn    14h


sub_49F2A1:
                                        
                lea     eax, [ecx+114h]
                mov     ecx, [ecx+114h]
                inc     word  [ecx]
                mov     ecx, [eax]
                cmp     word  [ecx], 0
                jnz     short loc_49F2BD
                mov     word  [ecx], 1

loc_49F2BD:                             ; CODE XREF: sub_49F2A1+15j
                mov     eax, [eax]
                mov     ax, [eax]
                retn







sub_4A8460:

%define     arg_0       8

                push    esi
                mov     esi, ecx
                ;mov     eax, [esi+44h]
                ;cmp     eax, [esi+50h]
                ;jl      short loc_4A8473
                ;mov     eax, [esi]
                ;call    dword ptr [eax+0C4h]

loc_4A8473:                             ; CODE XREF: sub_4A8460+9j
                push    dword [esp+arg_0]
                lea     ecx, [esi+3Ch]
                push    dword  [ecx+8]
                call    sub_4DF128      ; 4a847d
                pop     esi
                retn    4

sub_4DF128:

%define     arg_0   8
%define     arg_4   0Ch

                push    esi
                mov     esi, [esp+arg_0]
                push    edi
                mov     edi, ecx
                ;cmp     esi, [edi+8]
                ;jl      short loc_4DF140
                lea     eax, [esi+1]
                push    dword 0FFFFFFFFh
                push    eax
                call    sub_4DF616      ; 4DF13B

loc_4DF140:                             ; CODE XREF: sub_4DF128+Bj
                mov     eax, [edi+4]
                mov     ecx, [esp+4+arg_4]
                pop     edi
                mov     [eax+esi*4], ecx
                pop     esi
                retn    8
                

sub_4DF616:

%define     arg_0          8
%define     arg_4           0Ch

                push    ebp
                mov     ebp, esp
                mov     eax, [ebp+arg_4]
                push    ebx
                push    esi
                cmp     eax, 0FFFFFFFFh
                push    edi
                mov     esi, ecx
                jz      near loc_4DF629
                mov     [esi+10h], eax

loc_4DF629:                             ; CODE XREF: sub_4DF616+Ej
                mov     edi, [ebp+arg_0]
                xor     ebx, ebx
                cmp     edi, ebx
                jnz     near loc_4DF649
                push    dword [esi+4]
                ;call    sub_4E4CA9
                pop     ecx
                mov     [esi+4], ebx
                mov     [esi+0Ch], ebx
                mov     [esi+8], ebx
                jmp     loc_4DF728

loc_4DF649:                             ; CODE XREF: sub_4DF616+1Aj
                mov     ecx, [esi+4]
                cmp     ecx, ebx
                jnz     near loc_4DF675
                mov     ebx, edi
                shl     ebx, 2
                push    ebx
                call    malloc
                push    ebx
                push    dword 0
                push    eax
                mov     [esi+4], eax
                call    memset
                add     esp, 10h
                mov     [esi+0Ch], edi

loc_4DF66D:                             ; CODE XREF: sub_4DF616+6Bj
                                        ; sub_4DF616+89j
                mov     [esi+8], edi
                jmp     loc_4DF728

loc_4DF675:                             ; CODE XREF: sub_4DF616+38j
                mov     ebx, [esi+0Ch]
                cmp     edi, ebx
                jg      near loc_4DF6A1
                mov     eax, [esi+8]
                cmp     edi, eax
                jle     near loc_4DF66D
                mov     edx, eax
                lea     eax, [ecx+eax*4]
                imul    edx, 3FFFFFFFh
                add     edx, edi
                shl     edx, 2
                push    edx
                push    dword 0
                push    eax
                call    memset
                add     esp, 0Ch
                jmp     near loc_4DF66D

loc_4DF6A1:                             ; CODE XREF: sub_4DF616+64j
                mov     eax, [esi+10h]
                test    eax, eax
                jnz     near loc_4DF6CB
                mov     eax, [esi+8]
                push    dword 8
                cdq
                pop     ecx
                idiv    ecx
                cmp     eax, 4
                jl      near loc_4DF6C8
                mov     ecx, 400h
                cmp     eax, ecx
                jle     near loc_4DF6C3
                mov     eax, ecx
                jmp     near loc_4DF6CB

loc_4DF6C3:                             ; CODE XREF: sub_4DF616+A7j
                cmp     eax, 4
                jge     near loc_4DF6CB

loc_4DF6C8:                             ; CODE XREF: sub_4DF616+9Ej
                push    dword 4
                pop     eax

loc_4DF6CB:                             ; CODE XREF: sub_4DF616+90j
                                        ; sub_4DF616+ABj ...
                add     eax, ebx
                cmp     edi, eax
                mov     [ebp+arg_4], eax
                jl      near loc_4DF6D7
                mov     [ebp+arg_4], edi

loc_4DF6D7:                             ; CODE XREF: sub_4DF616+BCj
                mov     eax, [ebp+arg_4]
                shl     eax, 2
                push    eax
                call    malloc
                mov     ebx, eax
                mov     eax, [esi+8]
                shl     eax, 2
                push    eax
                push    dword  [esi+4]
                push    ebx
                call    memcpy
                mov     eax, [esi+8]
                mov     ecx, eax
                imul    ecx, 3FFFFFFFh
                add     ecx, edi
                lea     eax, [ebx+eax*4]
                shl     ecx, 2
                push    ecx
                push    dword 0
                push    eax
                call    memset
                push    dword  [esi+4]
                ;call    sub_4E4CA9
                mov     eax, [ebp+arg_4]
                add     esp, 20h
                mov     [esi+4], ebx
                mov     [esi+8], edi
                mov     [esi+0Ch], eax

loc_4DF728:                             ; CODE XREF: sub_4DF616+2Ej
                                        ; sub_4DF616+5Aj
                pop     edi
                pop     esi
                pop     ebx
                pop     ebp
                retn    8






sub_49EFA0:

%define     var_24      -24h
%define     var_1C          -1Ch
%define     var_14          -14h
%define     var_10          -10h
%define     var_C           -0Ch
%define     var_8           -8
%define     var_4           -4
%define     arg_0           8
%define     arg_4           0Ch
%define     arg_8           10h
%define     arg_C           14h
%define     arg_10          18h

                push    ebp
                mov     ebp, esp
                sub     esp, 24h
                mov     eax, [ebp+arg_4]
                push    ebx
                push    esi
                push    edi
                push    dword 8
                pop     ebx
                cdq
                mov     ecx, ebx
                idiv    ecx
                test    edx, edx
                jnz     near loc_49F182
                cmp     [ebp+arg_4], dword 10h
                jl      near loc_49F182
                mov     esi, [ebp+arg_0]
                lea     eax, [ebp+var_1C]
                push    eax
                push    dword [ebp+arg_8]
                push    esi
                call    sub_49EA57
                mov     cl, [ebp+var_1C]
                mov     eax, [ebp+arg_4]
                mov     edx, [ebp+arg_10]
                and     ecx, 7
                sub     eax, ecx
                add     esp, 0Ch
                sub     eax, 0Ah
                cmp     [edx], eax
                jl      near loc_49F182
                test    eax, eax
                jl      near loc_49F182
                mov     [edx], eax
                xor     eax, eax
                lea     edi, [ebp+var_24]
                mov     [ebp+var_4], ebx
                stosd
                stosd
                lea     eax, [ebp+var_24]
                mov     edi, esi
                mov     [ebp+var_C], eax
                add     esi, ebx
                lea     eax, [ecx+1]
                mov     dword [ebp+var_8], 1

loc_49F01A:                             ; CODE XREF: sub_49EFA0+E5j
                cmp     eax, ebx
                jge     short loc_49F024
                inc     eax
                inc     dword [ebp+var_8]
                jmp     short loc_49F081

loc_49F024:                             ; CODE XREF: sub_49EFA0+7Cj
                jnz     short loc_49F081
                mov     edx, [ebp+var_4]
                mov     [ebp+var_C], edi
                sub     edx, esi
                mov     [ebp+arg_0], esi
                lea     eax, [ebp+var_1C]
                xor     edi, edi
                sub     [ebp+arg_0], eax
                mov     [ebp+var_10], esi
                mov     [ebp+var_14], edx
                jmp     short loc_49F044

loc_49F041:                             ; CODE XREF: sub_49EFA0+BFj
                mov     edx, [ebp+var_14]

loc_49F044:                             ; CODE XREF: sub_49EFA0+9Fj
                mov     ecx, [ebp+arg_0]
                lea     eax, [ebp+edi+var_1C]
                add     ecx, eax
                add     edx, ecx
                cmp     edx, [ebp+arg_4]
                jge     near loc_49F182
                mov     cl, [ecx]
                xor     [eax], cl
                inc     edi
                cmp     edi, ebx
                jl      short loc_49F041
                lea     eax, [ebp+var_1C]
                push    eax
                lea     eax, [ebp+var_1C]
                push    dword [ebp+arg_8]
                push    eax
                call    sub_49EA57
                add     [ebp+var_4], ebx
                mov     edx, [ebp+arg_10]
                mov     edi, [ebp+var_10]
                add     esp, 0Ch
                add     esi, ebx
                xor     eax, eax

loc_49F081:                             ; CODE XREF: sub_49EFA0+82j
                                        ; sub_49EFA0+84j
                cmp     dword [ebp+var_8], 2
                jle     short loc_49F01A
                mov     edx, [edx]
                test    edx, edx
                mov     [ebp+arg_10], edx
                jz      near loc_49F108

loc_49F090:                             ; CODE XREF: sub_49EFA0+166j
                cmp     eax, ebx
                jge     short loc_49F0AC
                mov     ecx, [ebp+var_C]
                mov     edx, [ebp+arg_C]
                mov     cl, [eax+ecx]
                xor     cl, [ebp+eax+var_1C]
                inc     dword [ebp+arg_C]
                inc     eax
                dec     dword [ebp+arg_10]
                mov     [edx], cl
                jmp     short loc_49F102

loc_49F0AC:                             ; CODE XREF: sub_49EFA0+F2j
                jnz     short loc_49F102
                mov     [ebp+var_C], edi
                mov     edi, [ebp+var_4]
                mov     [ebp+arg_0], esi
                lea     eax, [ebp+var_1C]
                xor     edx, edx
                sub     edi, esi
                sub     [ebp+arg_0], eax
                mov     [ebp+var_10], esi

loc_49F0C4:                             ; CODE XREF: sub_49EFA0+143j
                mov     ecx, [ebp+arg_0]
                lea     eax, [ebp+edx+var_1C]
                add     ecx, eax
                lea     ebx, [ecx+edi]
                cmp     ebx, [ebp+arg_4]
                jge     near loc_49F182
                mov     cl, [ecx]
                push    dword 8
                xor     [eax], cl
                inc     edx
                pop     ebx
                cmp     edx, ebx
                jl      short loc_49F0C4
                lea     eax, [ebp+var_1C]
                push    eax
                lea     eax, [ebp+var_1C]
                push    dword [ebp+arg_8]
                push    eax
                call    sub_49EA57
                add     [ebp+var_4], ebx
                mov     edi, [ebp+var_10]
                add     esp, 0Ch
                add     esi, ebx
                xor     eax, eax

loc_49F102:                             ; CODE XREF: sub_49EFA0+10Aj
                                        ; sub_49EFA0+10Cj
                cmp     dword [ebp+arg_10], 0
                jnz     near loc_49F090

loc_49F108:                             ; CODE XREF: sub_49EFA0+EEj
                mov     dword [ebp+var_8], 1

loc_49F10F:                             ; CODE XREF: sub_49EFA0+1DBj
                cmp     eax, ebx
                jge     short loc_49F125
                mov     ecx, [ebp+var_C]
                mov     cl, [eax+ecx]
                xor     cl, [ebp+eax+var_1C]
                jnz     short loc_49F182
                inc     eax
                inc     dword [ebp+var_8]
                jmp     short loc_49F177

loc_49F125:                             ; CODE XREF: sub_49EFA0+171j
                jnz     short loc_49F177
                mov     [ebp+var_C], edi
                mov     edi, [ebp+var_4]
                mov     [ebp+arg_0], esi
                lea     eax, [ebp+var_1C]
                xor     edx, edx
                sub     edi, esi
                sub     [ebp+arg_0], eax
                mov     [ebp+var_10], esi

loc_49F13D:                             ; CODE XREF: sub_49EFA0+1B8j
                mov     ecx, [ebp+arg_0]
                lea     eax, [ebp+edx+var_1C]
                add     ecx, eax
                lea     ebx, [ecx+edi]
                cmp     ebx, [ebp+arg_4]
                jge     short loc_49F182
                mov     cl, [ecx]
                push    dword 8
                xor     [eax], cl
                inc     edx
                pop     ebx
                cmp     edx, ebx
                jl      short loc_49F13D
                lea     eax, [ebp+var_1C]
                push    eax
                lea     eax, [ebp+var_1C]
                push    dword [ebp+arg_8]
                push    eax
                call    sub_49EA57
                add     [ebp+var_4], ebx
                mov     edi, [ebp+var_10]
                add     esp, 0Ch
                add     esi, ebx
                xor     eax, eax

loc_49F177:                             ; CODE XREF: sub_49EFA0+183j
                                        ; sub_49EFA0+185j
                cmp     dword [ebp+var_8], 7
                jle     short loc_49F10F
                push    dword 1
                pop     eax
                jmp     short loc_49F184

loc_49F182:                             ; CODE XREF: sub_49EFA0+16j
                                        ; sub_49EFA0+20j ...
                xor     eax, eax

loc_49F184:                             ; CODE XREF: sub_49EFA0+1E0j
                pop     edi
                pop     esi
                pop     ebx
                leave
                retn

sub_49EA57:

%define var_10   -10h
%define var_C    -0Ch
%define var_8    -8
%define var_4    -4
%define arg_0    8
%define arg_4    0Ch
%define arg_8    10h

                push    ebp
                mov     ebp, esp
                sub     esp, 10h
                push    ebx
                push    esi
                mov     esi, [ebp+arg_0]
                push    edi
                push    dword  [esi] ; netlong
                call    NTOHL
                push    dword  [esi+4] ; netlong
                mov     ebx, eax
                call    NTOHL
                mov     edi, eax
                mov     eax, [ebp+arg_4]
                lea     ecx, [ebp+var_10]
                lea     esi, [ebp+var_10]
                sub     eax, ecx
                mov     dword [ebp+arg_0], 4
                mov     [ebp+arg_4], eax
                jmp     short loc_49EA90

loc_49EA8D:                             ; CODE XREF: sub_49EA57+49j
                mov     eax, [ebp+arg_4]

loc_49EA90:                             ; CODE XREF: sub_49EA57+34j
                push    dword  [eax+esi] ; netlong
                call    NTOHL
                mov     [esi], eax
                add     esi, 4
                dec     dword [ebp+arg_0]
                jnz     short loc_49EA8D
                push    dword 10h
                mov     eax, 0E3779B90h
                pop     ecx

loc_49EAAA:                             ; CODE XREF: sub_49EA57+8Bj
                mov     edx, ebx
                mov     esi, ebx
                shr     edx, 5
                add     edx, [ebp+var_4]
                shl     esi, 4
                add     esi, [ebp+var_8]
                xor     edx, esi
                lea     esi, [eax+ebx]
                xor     edx, esi
                sub     edi, edx
                mov     edx, edi
                mov     esi, edi
                shr     edx, 5
                add     edx, [ebp+var_C]
                shl     esi, 4
                add     esi, [ebp+var_10]
                xor     edx, esi
                lea     esi, [eax+edi]
                xor     edx, esi
                add     eax, 61C88647h
                sub     ebx, edx
                dec     ecx
                jnz     short loc_49EAAA
                push    ebx             ; hostlong
                call    HTONL
                mov     esi, [ebp+arg_8]
                push    edi             ; hostlong
                mov     [esi], eax
                call    HTONL
                mov     [esi+4], eax
                pop     edi
                pop     esi
                pop     ebx
                leave
                retn


sub_49FE4A:

%define     inbuf1  4
%define     len1    8
%define     outbuf  0Ch
%define     pNum    10h

                mov     eax, [esp+pNum]
                push    ebx
                mov     ebx, [esp+4+len1]
                push    esi
                and     dword  [eax], 0
                mov     ecx, ebx
                dec     ebx
                push    edi
                test    ecx, ecx
                jle     short loc_49FEA5

                mov     ecx, [esp+0Ch+outbuf]
                mov     edi, [esp+0Ch+inbuf1]

loc_49FE67:                             ; CODE XREF: sub_49FE4A+59j
                mov     esi, [eax]
                cmp     esi, 3FFh
                jge     short loc_49FEA5

                mov     dl, [edi]
                inc     edi
                test    dl, dl
                jz      short loc_49FE90

                cmp     dl, 0FFh
                jz      short loc_49FE82

                mov     [esi+ecx], dl
                jmp     short loc_49FE9C


loc_49FE82:                             ; CODE XREF: sub_49FE4A+31j
                or      byte  [esi+ecx], 0FFh
                inc     dword [eax]
                mov     edx, [eax]
                or      byte  [edx+ecx], 0FFh
                jmp     short loc_49FE9C


loc_49FE90:                             ; CODE XREF: sub_49FE4A+2Cj
                or      byte  [esi+ecx], 0FFh
                inc     dword  [eax]
                mov     edx, [eax]
                mov     byte  [edx+ecx], 30h

loc_49FE9C:                             ; CODE XREF: sub_49FE4A+36j
                                        ; sub_49FE4A+44j
                inc     dword  [eax]
                mov     edx, ebx
                dec     ebx
                test    edx, edx
                jg      short loc_49FE67


loc_49FEA5:                             ; CODE XREF: sub_49FE4A+13j
                                        ; sub_49FE4A+25j
                pop     edi
                pop     esi
                pop     ebx
                retn    

