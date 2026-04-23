void main(List<String> args) {
  Telefon yeniTel = Telefon("iphone 15");
  print(yeniTel.model);
}

class Telefon {
  String? model;

  // Kurucu Metot: Dışarıdan 'modelAdi' kuryesini bekliyor
  Telefon(String modelAdi) {
    this.model = modelAdi; // Kuryeyi al kutuya koy dedik
    print("Telefon nesnesi oluşturuldu!");
  }
}
