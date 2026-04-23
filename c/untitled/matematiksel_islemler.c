#include <stdio.h>
#include <math.h>
// üslü sayi hesabi
int main() {
/*
    double taban,kuvvet,sonuc;
    //Kullanicidan iki sayi degeri al.
    printf("Taban degerini giriniz: ");
    scanf("%lf",&taban);
    printf("Üs degerini giriniz: ");
    scanf("%lf",&kuvvet);

    //sonuc = taban pow kuvvet

    sonuc = pow(taban,kuvvet);
    printf("Sonuc = %.20f\n",sonuc);
    return 0;

    //Karekök hesabi
    double sayi,karekok;
    //kullanicidan sayi degeri  al
    printf("Karekökü hesaplanacak sayi girin: ");
    scanf("%lf",&sayi);
    karekok = sqrt(sayi);
    printf("%f\n",karekok);
    */

    float ana_para , zaman , faiz_orani, faiz_miktari;
    printf("Ana para : ");
    scanf("%f", &ana_para);

    printf("Zamani giriniz:  ");
    scanf("%f", &zaman);

    printf("Faiz orani : ");
    scanf("%f", &faiz_orani);

    faiz_miktari = (ana_para*zaman*faiz_orani)/100;

    printf("Faiz miktari : %f", faiz_miktari);
    return 0;
}