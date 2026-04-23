void main(List<String> args) {
  //Bir dikdörtgenin cevre,alan ve hacim hesabi yapan 3 fonksiyon yaz.

  int cevre = cevreHesabi(12, 24);
  print("Dikdörtgenin cevresi = $cevre");

  int alan = alanHesabi(12, 24);
  print("Dikdörtgenin alani = $alan");

  int hacim = hacimHesabi(12, 24, 8);
  print("Dikdörtgenin hacmi = $hacim");
}

int cevreHesabi(int en, int boy) {
  return (en + boy) * 2;
}

int alanHesabi(int en, int boy) {
  return (en * boy);
}

int hacimHesabi(int en, int boy, int yukseklik) {
  return (en * boy * yukseklik);
}
