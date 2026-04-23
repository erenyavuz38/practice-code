import 'dart:io';

void main(List<String> args) {
  // kullanicidan vize final not ortalmaasini girmesini iste
  // vizesinin %40 ini ve finalin %60 ini alarak bir ortalama al
  //Ortalama 50 den büyükse gecti 50 ise gecti 50 den azsa kaldi olacak

  print("Ortalama hesaplayiciya hosgeldin!");

  print("Lütfen vize notunu gir: ");
  double vizeNotu = double.parse(stdin.readLineSync()!);

  print("Lütfen vize notunu gir: ");
  double finalNotu = double.parse(stdin.readLineSync()!);

  double ortalama = ((vizeNotu * 0.4) + (finalNotu * 0.6));

  ortalama >= 50
      ? print("Gectiniz! Tebrikler!!! Ortalamaniz = $ortalama")
      : print("Kaldiniz .. Bir sonraki sefere Ortalamaniz = $ortalama");
}
