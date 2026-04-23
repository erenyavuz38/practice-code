#include <stdio.h>
int main() {
 /*   int i , n , toplam=0;
    printf("Üst deger number gir: ");
    scanf("%d" , &n);

    for (i = 1; i <= n; i++) {
        toplam +=i;
    }
    printf("toplam sonucu = %d\n", toplam);
    return 0;
    int i, sayi;
    //carpim tablosu olusturulacak sayiyi kullanicidan al
    printf("Carpim tablosu olusturulacak olan sayiyi gir:");
    scanf("%d", &sayi);

    for (i=1; i<=10; i++) {
        printf("%d * %d = %d\n ",sayi,i,sayi*i);
    }
    return 0;
    int i = 0;
    for (i=1;i<=10;i++) {
        if (i == 4) {
            break;
        }
        printf("%d\n", i);
    }
    return 0; */
    int i ;
    for (i=0;i<10;i++) {
        if (i == 5) {
            continue;
        }
        printf("%d ", i);
    }
    return 0;
}