// iki adet int deger tanimla

//sonra kullanicidan 2 sayi al
//kiyas yap

#include <stdio.h>
int main() {
    /*int sayi1,sayi2;
    printf("2 adet sayi girin;");
    scanf("%d %d",&sayi1,&sayi2);

    if (sayi1>sayi2) {
        printf("%d daha büyüktür",sayi1);
    }
    else if (sayi2>sayi1) {
        printf("%d daha büyüktür",sayi2);
    }
    else  {
        printf("sayilar birbirine esittir");
    }

    int sayi1,sayi2,sayi3,maksimum;
    //kullanicidan 3 sayi degeri al
    printf("Lütfen 3 adet sayi giriniz: ");
    scanf("%d%d%d", &sayi1, &sayi2, &sayi3);

    if (sayi1>sayi2) {
        if (sayi1>sayi3) {
            maksimum = sayi1;
        }
        else {
            maksimum = sayi3;
        }
    }
    else {
        if (sayi2>sayi3) {
            maksimum = sayi2;
        }
        else {
            maksimum = sayi3;
        }
    }
    printf("Maksimum = %d\n", maksimum);
    return 0;


    int sayi1,sayi2,sayi3,maksimum;
    printf("Lütfen 3 adet sayi giriniz: ");
    scanf("%d%d%d",&sayi1,&sayi2,&sayi3);

    if (sayi1>sayi2 && sayi1>sayi3) {
        maksimum=sayi1;
    }
    else if (sayi2>sayi3) {
        maksimum=sayi2;
    }
    else {
        maksimum=sayi3;
    }
    printf("EN BÜYÜK SAYI = %d\n",maksimum);
    return 0;

    int satis_bedeli, maliyet, kar_zarar;
    printf("Ürünü kaca sattiniz?");
    scanf("%d", &satis_bedeli);
    printf("Ürünü kaca satin aldiniz?");
    scanf("%d", &maliyet);

    if (satis_bedeli>maliyet) {
        kar_zarar = satis_bedeli-maliyet;
        printf("Elde edilen kar :%d ", kar_zarar);
    }
    else if (satis_bedeli<maliyet) {
        kar_zarar = maliyet-satis_bedeli;
        printf(" Elde edilen zarar:  %d ", kar_zarar);
    }
    else {
        kar_zarar = satis_bedeli-maliyet;
        printf(" kar zarar birbirine esittir. ");
    }
    return 0;


    int yil;
    printf("Kontrol etmek istenilen sayiyi giriniz: ");
    scanf("%d",&yil);

    if (((yil % 4 == 0) && (yil % 100 !=0)) || (yil % 400 == 0)){
    printf("Artik yil");
    }
    else {
        printf("ARTIK YIL DEGIL");
    }
    return 0;


    //HESAP MAKINESI UYGULAMASI
    int num1,num2,result;
    char islem;
    printf("Lütfen ilk sayiyi girin: ");
    scanf("%d",&num1);
    printf("Yapilacak islemi girin: ");
    scanf("%c",&islem);
    printf("Lütfen ikinci sayiyi girin: ");
    scanf("%d",&num2);

    switch (islem) {
        case '+':
            result = num1 + num2;
            break;
            case '-':
            result = num1 - num2;
            break;
            case '*':
            result = num1 * num2;
            break;
            case '/':
            result = num1 / num2;
            break;

            default:
    }
*/
}