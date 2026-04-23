import 'dart:io';

void main(List<String> args) {
  print("Kullanicidan 3 sayi al ve ortalamasini hesapla");

  //Ilk olarak inputu alip integer a cevireceksin
  //alinan degerleri toplayip 3 e böl

  print("1. sayiyi giriniz: ");
  int sayi1 = int.parse(stdin.readLineSync()!);
  print("2. sayiyi giriniz: ");
  int sayi2 = int.parse(stdin.readLineSync()!);
  print("3. sayiyi giriniz: ");
  int sayi3 = int.parse(stdin.readLineSync()!);

  int ortalama = (sayi1 + sayi2 + sayi3) ~/ 3;

  print("Ortalama: $ortalama");
}
