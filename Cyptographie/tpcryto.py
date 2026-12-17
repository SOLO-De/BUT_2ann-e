#-----------------------------------------------------------Partie 1------------------------------------------------------------------------------------

def lettre(i):
    return (chr(i+65 ))

def chiffre(i):
    return (ord(i)-65)

chiffre('A')

lettre(0)


#-----------------------------------------------------------Partie 2------------------------------------------------------------------------------------
def cesar(message, k):
    mchif=""
    for m in message:
        a=(chiffre(m)+k) % 26
        mchif=mchif+lettre(a)
    return mchif


def dechifcesar(message,k):
    mchif=""
    for m in message:
        a=(chiffre(m) -k) % 26
        mchif=mchif+lettre(a)
    return mchif
#print(cesar("INFORMATIQUE",3))
#print(dechifcesar("ACPXTPCPDQPWTNTELETZY",11))
def dechiffr_cesar2(message,s):
    k=chiffre(message[0])-chiffre(s)%26
    mchif=""
    for m in message:
        a=(chiffre(m) -k) % 26
        mchif=mchif+lettre(a)
    return mchif
#print(dechiffr_cesar2('QKJHUJUSXDYGKUTUTUSXYVVHUCUDJ','A'))
def attaque_brut(message):
    t_deca=[]
    for i in range(1,26):
        mchif=dechifcesar(message,i)
        t_deca.append(mchif)
    return t_deca
#-----------------------------------------------------------Partie 3------------------------------------------------------------------------------------
def affine(message,a,b):
    mchif=""
    for m in message:
        a1=(chiffre(m)*a+b)%26
        mchif=mchif+lettre(a1)
    return mchif

print(affine("CHIFFREMENTAFFINE",7,18))
def dechiffr_affine(message,a,b):
    mchif=""
    a=pow(a,-1,26)
    for m in message:
        a1=((chiffre(m)-b)*a)%26
        mchif=mchif+lettre(a1)
    return mchif
print(dechiffr_affine("ZOKHWDDBOEOTFGDDWTOBOUQQW",15,6))

#----------------------------------------------------------------------------Partie 3-----------------------------------------------------------------------------------------
def analyse_freq(m):
    fre=[0]*26;
    for l in m:
        ind=chiffre(l)
        fre[ind]+=1
    return fre
print(analyse_freq("LANALYSEFREQUENTIELLEPERMETDAVOIRMOINSDECLESATESTER"))

def attaque_freq_cesar(m):
    t=analyse_freq(m)
    sup=t[0]
    ind=0
    for i in range(len(t)):
        if t[i]>sup:
            sup=t[i]
            ind=i

    return lettre(ind),"E","A","S","I","N"
#---------------------------------------------------------------------------Partie 5----------------------------------------------------------------------------------------------
def chiffr_vigenere(m,k):
    mchif=""
    indk=0
    for l in m:
        a=(chiffre(l)+chiffre(k[indk]))%26
        indk=(indk+1)%len(k)
        mchif=mchif+lettre(a)
    return(mchif)
print(chiffr_vigenere("LESECRETCESTLAVIE","CODE"))
def inv_clé_vigener(k):
        