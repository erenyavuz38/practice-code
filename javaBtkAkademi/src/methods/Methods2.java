package methods;

public class Methods2 {
    public static void main(String[] args) {
    String mesaj = "Bugün hava cok güzel.";
    String yeniMesaj = mesaj.substring(0,2);  //void olmayan fonksiyon bize bir sey verebilir
    String sehir = sehirVer();
    int toplam = topla2(2,3,4,5,7,9,11,13); //Variable Arguments
        System.out.println(toplam);

    int sayilarToplami = topla(148,332);
        System.out.println(sayilarToplami);
    }
    public static void ekle(){
        System.out.println("Eklendi");
    }
    public static void sil(){
        System.out.println("Silindi");
    }
    public static void guncelle(){
        System.out.println("Güncellendi");

    }
    public static int topla(int sayi1, int sayi2){
        return sayi1 + sayi2;
    }
    public static String sehirVer(){
        return "Kayseri";
    }
    public static int topla2(int... sayilar){
        int toplam = 0;
        for(int sayi : sayilar){
            toplam += sayi;
        }
        return toplam;

    }
}
