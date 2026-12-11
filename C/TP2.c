/*
 * TP no 2 - Remise a niveau informatique (IUT BUT annee 2)
 * Compilation : gcc tp2.c -o tp2 -lm
 * Execution   : ./tp2
 */

#include <stdio.h>
#include <math.h>

/* ---------- Exercice 1 : Surpoids ---------- */
void exercice1(void)
{
    float poids, taille, C, seuil;
    int age;

    printf("** Surpoids **\n");
    printf("Poids (kg) : ");
    scanf("%f", &poids);
    printf("Taille (m) : ");
    scanf("%f", &taille);
    printf("Age : ");
    scanf("%d", &age);

    C = poids / (taille * taille);

    if (age <= 16)
        seuil = 27.3;
    else if (age <= 48)
        seuil = 23;
    else
        seuil = 21.5;

    printf("Coefficient C = %.2f (seuil : %.1f)\n", C, seuil);
    if (C > seuil)
        printf("Vous etes en surpoids.\n");
    else
        printf("Vous n'etes pas en surpoids.\n");
}

/* ---------- Exercice 2 : Pair ou impair ---------- */
void exercice2(void)
{
    int n;
    char rep;

    printf("** Nombre pair ou impair **\n");
    do {
        printf("Entrez un nombre entier : ");
        scanf("%d", &n);

        if (n % 2 == 0)
            printf("%d est pair.\n", n);
        else
            printf("%d est impair.\n", n);

        printf("Voulez-vous continuez ? o/n : ");
        scanf(" %c", &rep);
    } while (rep == 'o');
}

/* ---------- Exercice 3 : Conversions ---------- */
void exercice3(void)
{
    long total, jours, heures, minutes, secondes;
    char rep;

    printf("** Programme de conversion : secondes => jours/heures/min/sec **\n");
    do {
        printf("\nEntrez un temps en secondes : ");
        scanf("%ld", &total);

        jours    = total / 86400;
        heures   = (total % 86400) / 3600;
        minutes  = (total % 3600) / 60;
        secondes = total % 60;

        printf("Ce temps correspond a %ld jour(s) %ld heure(s) %ld minute(s) et %ld seconde(s)\n",
               jours, heures, minutes, secondes);

        /* Seuls 'o' et 'n' sont acceptes : sinon on repose la question */
        do {
            printf("Voulez-vous continuer ? o/n : ");
            scanf(" %c", &rep);
        } while (rep != 'o' && rep != 'n');
    } while (rep == 'o');
}

/* ---------- Exercice 4 : Equation du second degre ---------- */
void exercice4(void)
{
    double a, b, c, delta, x1, x2;
    char rep;

    do {
        printf("\n**Resolution d'une equation d'ordre 2 : ax^2 + bx + c = 0\n\n");
        printf("Valeur du coefficient a : ");
        scanf("%lf", &a);
        printf("Valeur du coefficient b : ");
        scanf("%lf", &b);
        printf("Valeur du coefficient c : ");
        scanf("%lf", &c);

        if (a == 0) {
            /* Cas particulier : equation du premier degre bx + c = 0 */
            if (b != 0)
                printf("\nCe n'est pas une equation du second degre. Solution : x = %f\n", -c / b);
            else if (c == 0)
                printf("\nTout reel est solution.\n");
            else
                printf("\nAucune solution.\n");
        } else {
            delta = b * b - 4 * a * c;
            printf("\ndelta vaut %f\n", delta);

            if (delta > 0) {
                x1 = (-b + sqrt(delta)) / (2 * a);
                x2 = (-b - sqrt(delta)) / (2 * a);
                printf("Le discriminant est positif, il existe deux solutions:\n");
                printf(" x1= %f\n x2= %f\n", x1, x2);
            } else if (delta == 0) {
                x1 = -b / (2 * a);
                printf("Le discriminant est nul, il existe une solution:\n");
                printf(" x= %f\n", x1);
            } else {
                printf("Le discriminant est negatif, il n'existe aucune solution reelle.\n");
            }
        }

        do {
            printf("\nVoulez-vous resoudre une autre equation ? y/n : ");
            scanf(" %c", &rep);
        } while (rep != 'y' && rep != 'Y' && rep != 'n' && rep != 'N');
    } while (rep == 'y' || rep == 'Y');
}

/* ---------- Exercice 5 : Annee bissextile ---------- */
void exercice5(void)
{
    int annee;

    printf("** Annee bissextile **\n");
    printf("Entrez une annee : ");
    scanf("%d", &annee);

    if ((annee % 4 == 0 && annee % 100 != 0) || annee % 400 == 0)
        printf("%d est bissextile.\n", annee);
    else
        printf("%d n'est pas bissextile.\n", annee);
}

/* ---------- Exercice 6 : Pyramide ---------- */
void exercice6(void)
{
    int hauteur, i, j;
    char car;

    printf("** Pyramide **\n");
    printf("Caractere a utiliser : ");
    scanf(" %c", &car);
    printf("Hauteur de la pyramide : ");
    scanf("%d", &hauteur);

    for (i = 1; i <= hauteur; i++) {
        /* espaces a gauche */
        for (j = 0; j < hauteur - i; j++)
            printf(" ");
        /* 2*i - 1 caracteres */
        for (j = 0; j < 2 * i - 1; j++)
            printf("%c", car);
        printf("\n");
    }
}

/* ---------- Menu principal ---------- */
int main(void)
{
    int choix;

    do {
        printf("\n===== TP2 =====\n");
        printf("1 - Surpoids\n");
        printf("2 - Pair ou impair\n");
        printf("3 - Conversions\n");
        printf("4 - Equation du second degre\n");
        printf("5 - Annee bissextile\n");
        printf("6 - Pyramide\n");
        printf("0 - Quitter\n");
        printf("Votre choix : ");
        scanf("%d", &choix);
        printf("\n");

        switch (choix) {
            case 1: exercice1(); break;
            case 2: exercice2(); break;
            case 3: exercice3(); break;
            case 4: exercice4(); break;
            case 5: exercice5(); break;
            case 6: exercice6(); break;
            case 0: printf("Au revoir !\n"); break;
            default: printf("Choix invalide.\n");
        }
    } while (choix != 0);

    return 0;
}