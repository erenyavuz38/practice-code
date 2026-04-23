void main(List<String> args) {
  //parametre olarak int ve boolean alan fonksiyon yaz
  //bu fonksiyon aldigi degere kadar olan sayilarin toplamini döndürecek
  //ciftMi isimli boolean true ise cift sayilari,false ise tek sayilarin toplamini döndürecek

  int sum = sayilarToplami(16, true);
  print(sum);

  //Daire alanini hesaplayan fonksiyon yaz
  //Pi sayisi opsiyonel (verilmediyse 3.14 al)

  double alan = daireAlanHesapla(12);
  print(alan);
}

double daireAlanHesapla(double yariCap, [double piSayisi = 3.14]) {
  return yariCap * yariCap * piSayisi;
}

int sayilarToplami(int sayi, bool ciftMi) {
  int toplam = 0;
  for (int i = 0; i <= sayi; i++) {
    if (ciftMi == true) {
      if (i % 2 == 0) {
        toplam += i;
      }
    } else {
      if (i % 2 != 0) {
        toplam += i;
      }
    }
  }
  return toplam;
}
