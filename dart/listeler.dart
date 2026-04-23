void main(List<String> args) {
  //birden fazla benzer yapilari bir arada tutmak
  List<int> sayilar = List.filled(10, 0);
  sayilar[1] = 1;
  sayilar[2] = 2;
  sayilar[9] = 9;
  print(sayilar);

  List<String> sehirler = List.filled(5, "");
  print(sehirler);
  sehirler[0] = "Ankara";
  sehirler[1] = "Kayseri";
  print(sehirler);

  for (int i = 0; i < sayilar.length; i++) {
    print(sayilar[i] + 5);
  }

  for (String sehir in sehirler) {
    print("O anki sehir $sehir");
  }

  for (int numbers in sayilar) {
    print("O anki sayi $numbers");
  }

  List karisik = List.filled(5, 0);
  karisik[0] = 50;
  karisik[1] = "emre";
  karisik[2] = true;

  print(karisik);
}
