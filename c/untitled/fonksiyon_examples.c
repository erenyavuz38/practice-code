//
// Created by Eren Yavuz on 22.06.25.
//
/*Cemberin capinin,cevresinin,ilgili dairenin alaninin
 * C  programlama dilinde fonksiyonlar ile hesaplanmasi
 */
#include <stdio.h>
#include <math.h> //M_PI kullanimi icin
float CemberCapiHesapla(float yaricap);
float CemberCevresiHesapla(float yaricap);
float DaireAlaniHesapla(float yaricap);

int main() {
    float yaricap,cap,cevre,alan;
    //kullanicidan yaricap bilgisi al
    printf("Cemberin/Dairenin yaricapi giriniz: ");
    scanf("%f",&yaricap);
    cap = CemberCapiHesapla(yaricap);
    cevre = CemberCevresiHesapla(yaricap);
    alan = DaireAlaniHesapla(yaricap);

    printf("Cemberin capi = %.2f birimdir \n",cap);
    printf("Cemberin cevresi = %.2f birimdir \n", cevre);
    printf("Cemberin alan = %.2f birimdir \n", alan);
    return 0;

    }


float CemberCapiHesapla(float yaricap) {
    return (2*yaricap);
}

float CemberCevresiHesapla(float yaricap) {
    return (2*M_PI * yaricap);
}

float DaireAlaniHesapla(float yaricap) {
    return (M_PI*yaricap*yaricap);
}