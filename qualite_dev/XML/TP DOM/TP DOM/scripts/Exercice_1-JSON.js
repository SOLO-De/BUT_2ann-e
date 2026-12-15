window.onload = init
const chaineJSON= '[{"nom":"Class40","logo":"Class40.jpg","voiliers":[{"nom":"Voiliers1","annee":"annee1"}]},'+
    '{"nom":"Imoca","logo":"Imoca.jpg","voiliers":[{"nom":"Voiliers2","annee":"annee2"}]},'+
    '{"nom":"Ocean Fifty","logo":"OceanFifty.jpg","voiliers":[{"nom":"Voiliers3","annee":"annee3"}]},'+
    '{"nom":"Ultim","logo":"Ultim.jpg","voiliers":[{"nom":"Voiliers4","annee":"annee4"}] }]'
let classesVoiliers = JSON.parse(chaineJSON)
function init() {

    let divlogo = document.getElementById("logos")
    for (let i = 0; i < classesVoiliers.length; i++) {
        let img = document.createElement("img")
        img.setAttribute("src", "logos_RHUM/" + classesVoiliers[i].logo)
        img.setAttribute("alt", classesVoiliers[i].nom)
        img.setAttribute("heigth", 500)
        img.setAttribute("width",250)
        img.setAttribute("id",i)
        divlogo.appendChild(img)
        img.onmouseover = affiche;
    }


    function affiche() {

        div=document.getElementById("nomDeclass")
        div.innerHTML=''
        let h4=document.createElement("h4");
        let ol=document.createElement("ol")
        let voilliers=classesVoiliers[this.getAttribute("id")].voiliers

        h4.appendChild(document.createTextNode(this.getAttribute("alt")))


        let li1=document.createElement("li")
        let li2=document.createElement("li")

        
        li1.appendChild(document.createTextNode(voilliers.nom))
        li2.appendChild(document.createTextNode(voilliers.annee))
         ol.appendChild(li1)
        ol.appendChild(li2)

        div.appendChild(h4)
        div.appendChild(ol)
    }
}