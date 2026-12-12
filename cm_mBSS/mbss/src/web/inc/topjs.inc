<!--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-->
<script language="javascript">
function parseUrl(url,field){
	var re = new RegExp("(\\?)(.*):(.*)","ig");
	re.exec(url);
	if(field == "group" && RegExp.$2) return RegExp.$2;
	if(field == "forum" && RegExp.$3) return RegExp.$3;
}

function m(itemUrl){
	top.forumName = parseUrl(itemUrl,"forum");
	if(top.canResize) top.noview.name = "view_" + top.forumName;
}

function RCk(name,dclr){
	var arg=name+"="
	var ck=document.cookie
	if (ck.indexOf(arg)!=-1){
		var vstr=ck.indexOf(arg)+arg.length
		if (ck.indexOf(";",vstr)==-1) var vend=ck.length
		else var vend=ck.indexOf(";",vstr)
		return ck.substring(vstr,vend)
	}else return dclr
}




function onerror(aa,bb,cc){alert(aa+"\n"+bb+"\n"+cc)}
var doc = document
var NS4=(doc.layers)?true:false
var IE4=(doc.all)?true:false
var isExpanded = false
var Obj
var FirstIndex = 0
var imgOpen = new Image()
var imgClose = new Image()
imgOpen.src="/mbssweb/img/open.gif"
imgClose.src="/mbssweb/img/close.gif"
doc.onmouseover = OnMouseOver
doc.onmouseout = OnMouseOut

function OnMouseOver(){
	var eSrc = window.event.srcElement
	if(eSrc.className == "item")
		window.event.srcElement.className = "hover"
}


function OnMouseOut(){
	var eSrc = window.event.srcElement
	if(eSrc.className == "hover")
		window.event.srcElement.className = "item"
}


//function expand(){return}
//function expandAll(){return}


function getIndex(el){	//for NS4
	for(i=0; i<doc.layers.length; i++){
		if(doc.layers[i].id == el) break
	}
	return i
}


function showAll(){	//for NS4
	for(i=FirstIndex; i<doc.layers.length; i++){
		doc.layers[i].visibility = "show"
	}
}


function arrange(){	//for NS4
	if(doc.layers.length == 0) return
	var nextY = doc.layers[FirstIndex].pageY + doc.layers[FirstIndex].document.height
	for(i=FirstIndex+1; i<doc.layers.length; i++){
		Obj = doc.layers[i]
		if (Obj.visibility != "hide"){
			Obj.pageY = nextY
			nextY += Obj.document.height
		}
	}
}


function expand(el){
	if (IE4) {expandIE(el)} else {expandNS(el)}
}


function expandIE(el){
	Obj = eval("el" + el + "Child")
	var whichEl = (event) ? event.srcElement : false
	if(!whichEl.name) whichEl = eval("document.all.img" + el)
	if(Obj.style.display == "none"){
		Obj.style.display = "block"
		whichEl.src = imgOpen.src
	}else{
		Obj.style.display = "none"
		whichEl.src = imgClose.src
	}
	if(event) window.event.cancelBubble = true
}


function expandNS(el){	//for NS4
	Obj = eval("document.el" + el + "Child")
	var whichEl = eval("document.el" + el + "Parent.document.images['img" + el + "']")
	if(Obj.visibility == "hide"){
		Obj.visibility = "show"
		whichEl.src = imgOpen.src
	}else{
		Obj.visibility = "hide"
		whichEl.src = imgClose.src
	}
	arrange()
}


function expandAll(isBot){
	var newSrc = (isExpanded) ? imgOpen.src : imgClose.src
	if(NS4){
		doc.images["imEx"].src = newSrc
		for(i=FirstIndex; i<doc.layers.length; i++){
			Obj = doc.layers[i]
			if(Obj.id.indexOf("Parent") != -1)
				Obj.document.images["imEx"].src = newSrc
			if(Obj.id.indexOf("Child") != -1)
				Obj.visibility = (isExpanded) ? "hide" : "show"
		}
		arrange()
		if(isBot && isExpanded) scrollTo(0,doc.layers[FirstIndex].pageY)
	}else{
		var divColl = doc.all.tags("DIV")
		for(i=0; i<divColl.length; i++){
			if(divColl(i).className == "child")
				divColl(i).style.display = (isExpanded) ? "none" : "block"
		}
		var imColl = doc.images.item("imEx")
		for(i=0; i<imColl.length; i++){
			imColl(i).src = newSrc
		}
	}
	isExpanded = !isExpanded
}


function init(){
	if(NS4){
		FirstIndex = getIndex("el1Parent")
		showAll()
		for(i=0; i<doc.layers.length; i++){
			Obj = doc.layers[i]
			if(Obj.id.indexOf("Child") != -1) Obj.visibility = "hide"
		}
		arrange()
	}else{
		var tempColl = doc.all.tags("DIV")
		for(i=0; i<tempColl.length; i++){
			if(tempColl(i).className == "child") tempColl(i).style.display = "none"
		}
	}
}




with(document){
	write("<style type=text/css>")
	if(!NS4){
		write(".child {display:none; padding-left:17px;}")
		write(".parent {font-size:12px; font-weight:bold; text-decoration:none;}")
		write(".item {font-size:12px; color:#ffff00; text-decoration:none;}")
		write(".hover {font-size:12px; color:#ff0000;}")
	}
	write("</style>")
}
</script>
