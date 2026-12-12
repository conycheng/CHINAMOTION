<!--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-->
<SCRIPT language=javascript>
init()
var Location = top.groupName + ":" + top.forumName
for(var i=1; i<=2; i++){
	Obj = eval("document.all.el" + i + "Child.innerHTML")
	if(Obj.indexOf(Location)!=-1) {
		expand(i)
		break
	}
}
</SCRIPT>