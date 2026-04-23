void main(List<String> args) {
  //Sette her eleman unique

  Set<int> tekSayilar = Set();
  tekSayilar.add(1);
  tekSayilar.add(3);

  tekSayilar.add(5);

  tekSayilar.add(3);

  tekSayilar.add(7);

  tekSayilar.add(9);

  var CiftSayilar = <int>{};
  CiftSayilar.add(0);
  CiftSayilar.add(2);

  CiftSayilar.add(4);

  CiftSayilar.add(6);
  CiftSayilar.add(8);

  for (var s1 in tekSayilar) {
    print(s1);
  }

  print(tekSayilar);

  for (var cift in CiftSayilar) {
    print(cift);
  }

  print(CiftSayilar);

  var sayilar = <int>{};
  sayilar.addAll(tekSayilar);
  sayilar.addAll(CiftSayilar);

  print(sayilar);
  //Dartta set i direk siralamak mümkün degil
  //Önce liste olusturup listeye cevir
  //Cevrilen listeyi sort et
  List<int> siraliSayilar = sayilar.toList();
  siraliSayilar.sort();
  print(siraliSayilar);

  sayilar.clear();
  sayilar = <int>{
    ...tekSayilar,
    ...CiftSayilar,
    ...[52, 53, 54, 75],
  };

  print(sayilar);
  List<int> yeniSiraliSayilar = sayilar.toList();
  yeniSiraliSayilar.sort();
  print(yeniSiraliSayilar);
}
