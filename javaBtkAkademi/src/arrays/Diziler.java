package arrays;

public class Diziler {
    public static void main(String[] args) {
        String[] ogrenciler = new String[3];
        ogrenciler[0] = "Mehmet";
        ogrenciler[1] = "Ahmet";
        ogrenciler[2] = "Cenk";


        for(int i = 0; i < ogrenciler.length; i++){
            System.out.print(" "+ogrenciler[i] );

        }
        System.out.println();

        for(String ogrenci:ogrenciler){
            System.out.print(" "+ogrenci);
        }
    }
}
