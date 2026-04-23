package practices;

public class ArkadasSayilar {
    public static void main(String[] args) {
        //220 ve 284 bilinen en kücük 2 arkaadass sayi
        //1 den baslayip 220 ye kadar bölen sayilarin toplami 284 iken 1 den baslayip 284 e kadar bölen sayilarin toplami 220 ye esit ise bu iki sayi arkadastir.

        int number1 = 220;
        int number2= 284;

        int totalOfNumbers1 = 0;
        int totalOfNumbers2 = 0;

        for(int i = 1; i<number1; i++){
            if(number1 % i == 0){
                totalOfNumbers1+=i;
            }
        }
        for(int i = 1; i<number2; i++){
            if(number2 % i == 0){
                totalOfNumbers2+=i;
            }
        }

        if((totalOfNumbers1 == number2)&&(totalOfNumbers2 == number1)){
            System.out.println("Friends Numbers");

        }
        else{
            System.out.println("Not Friends");
        }

    }
}
