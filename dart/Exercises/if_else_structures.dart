/* void main(List<String> args) {
  int sayi1 = 8, sayi2 = 8;

  if (sayi1 > sayi2) {
    print("$sayi1 sayisi, $sayi2 sayisindan büyüktür. ");
  } else if (sayi1 == sayi2) {
    print("sayilar esittir");
  } else {
    print("$sayi2 sayisi, $sayi1 sayisindan büyüktür. ");
  }
}
 */
void main(List<String> args) {
  int sayi1 = 5, sayi2 = 10, kucukSayi = 0, buyukSayi = 0;

  sayi1 < sayi2 ? kucukSayi = sayi1 : kucukSayi = sayi2;
  print(kucukSayi);
  buyukSayi = sayi1 > sayi2 ? buyukSayi = sayi1 : buyukSayi = sayi2;
  print(buyukSayi);
}
