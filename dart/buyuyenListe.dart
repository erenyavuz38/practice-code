void main(List<String> args) {
  List<int> sayilar = List.filled(5, 0, growable: true);
  List<int> sayilar2 = List.empty(growable: true);
  List<int> sayilar3 = [];

  sayilar3.add(5);
  sayilar.add(4);
  sayilar2.add(15);

  print(sayilar);
  print(sayilar3);
  print(sayilar2);

  sayilar3.add(77);

  sayilar3.add(323);

  sayilar3.add(52);

  sayilar3.add(13);

  print(sayilar3);

  var sehirler = List<String>.empty(growable: true);
  sehirler.add("Bursa");
}
