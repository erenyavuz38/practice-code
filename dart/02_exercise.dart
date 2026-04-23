import 'dart:math';

void main(List<String> args) {
  // 0 - 100 e kadar rastgele sayi olusturup 100 elemanli bir listede sakla

  List<int> sayilar = List<int>.filled(100, 0);

  for (int i = 0; i < sayilar.length; i++) {
    sayilar[i] = Random().nextInt(101);
  }
}
