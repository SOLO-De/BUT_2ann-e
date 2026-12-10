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
print (attaque_brut('BDQYUQDPQOTURRDQYQZF'))
#-----------------------------------------------------------Partie 3------------------------------------------------------------------------------------
def affine
