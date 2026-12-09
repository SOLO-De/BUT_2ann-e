window.onload = init
function init() {
    let timg=document.getElementsByTagName("img");
    for (i = 0; i < timg.length; i++) {
        timg[i].setAttribute('id',i);
        timg[i].onmouseover= affiche;
        timg[i].onmouseout=retire;
 }
function affiche() {
     let div=document.getElementById("result");
     let imgs=["INITIATIVES COEUR-IMOCA.jpg.webp","SOLIDAIRES EN PELOTON - Ocean Fifty.jpg.webp","TEAMWORKTEAM SNEF.jpg.webp","ALLAGRANDE MAPEI-Imoca.jpg.webp"]
     let tvoil=["INITIATIVES COEUR","SOLIDAIRES EN PELOTON","TEAM SNEF","ALLAGRANDE MAPEI"]
     let h4=document.createElement("h4");
     let h5=document.createElement("h5");
     let img=document.createElement("img");

     h4.appendChild(document.createTextNode(this.getAttribute("alt")))
     h5.appendChild(document.createTextNode(tvoil[this.getAttribute("id")]))
     img.setAttribute("src","photos/"+imgs[this.getAttribute("id")]);
     img.setAttribute("id",this.getAttribute("id"));
     img.setAttribute("heigth",1000)
     img.setAttribute("width",500);

     div.appendChild(h4);
     div.appendChild(h5);
     div.appendChild(img);
     //alert (this.getAttribute("alt"))
}
 function retire() {
     let div=document.getElementById("result");
     for (let i=0;i<div.childNodes.length+1;i++){
         div.removeChild(div.childNodes.item(1))
     }
 }
}
