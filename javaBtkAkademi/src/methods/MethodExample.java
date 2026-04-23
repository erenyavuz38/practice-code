package methods;

public class MethodExample {
    public static void main(String[] args) {
        sayiBulmaca();
    }
    public static void sayiBulmaca(){
        int [] sayilar = new int[]{1,2,5,7,9,0};
        int aranacak = 9;
        boolean varMi = false;

        for(int sayi: sayilar){
            if(sayi==aranacak){
                varMi = true;
                break;
            }
        }
        if(varMi==true){
            mesajVer("Sayi Bulundu: "+aranacak);
        }
        else{
            System.out.println("Sayi Bulunamadi...");
        }
    }
    public static void mesajVer(String mesaj){
        System.out.println("Sayi Bulundu");
    }
}
