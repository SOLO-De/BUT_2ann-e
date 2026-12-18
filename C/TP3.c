#include <math.h>
#include <stdio.h>
/*
==========================================================================================================

-----------------------------------------|Exercice 1|||||||||||||||||||||||||||||||||||||||||||||||||||||||-

==========================================================================================================


#define N_MIN 2
#define N_MAX 10

int main(void)
{
    int tab[N_MAX];
    int  n = 0;
    int  i = 0;
    int  x = 0;
    int  occurrences = 0;


    do {
        printf("Entrez le nombre de valeurs n (entre %d et %d) : ", N_MIN, N_MAX);
        scanf("%d", &n);
    } while (n < N_MIN || n > N_MAX);

    for (i=0;i<n;i++ ){
        printf("Donne une valeur");
        scanf("%d",&tab[i]);

    }
}


===================================================================================================

........................................Exercice 2.................................................

===================================================================================================
*/
#define TMAX

int main(void){
    int tab1[TMAX];
    int t_utile=0;mininum;

    do{
        prinf("Nbr valeur :");
        scanf("%d",&t_utile);
    }(t_utile<=0 || t_utile>TMAX);
    for (int i=0;t<t_utile;i++){
        printf("tab1[%d]:",i);
        scanf("%d",&tab1[i]);
    }
    minimun=tab[0];
    for (int i=1;i<t_utile;i++){
        if (tab[i]<minimun)
        minimun=tab[i]
    }
}