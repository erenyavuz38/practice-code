#include <stdio.h>

int main()
{
   int sayi1,sayi2;
   int toplam,carpim,fark,mod;
   float bolum;
   /*
    *Kullanicidan 2 sayi al
    */
    printf("2 adet sayi girin: ");
    scanf("%d%d",&sayi1,&sayi2);
/*Tüm aritmetik islemleri gerceklestir*/
    toplam=sayi1+sayi2;
    fark=sayi1-sayi2;
    mod=sayi1%sayi2;
    carpim=sayi1*sayi2;
    bolum= (float) sayi1 /sayi2;
    /* Sonuclari yazdir*/
    printf("Toplam = %d\n", toplam);
    printf("Fark = %d\n", fark);
    printf("Carpim = %d\n", carpim);
    printf("Bolum = %f\n", bolum);
    printf("Mod = %d", mod);
    return 0;
}