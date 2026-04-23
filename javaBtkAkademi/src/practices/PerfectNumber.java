package practices;

public class PerfectNumber {
    public static void main(String[] args) {
        //Kendinden baska pozitif tam bölenlerin sayisi toplamin kendisine esit olan sayiya denir
        //6 sayisi bölenleri toplami mesela 6 (1+2+3)
        //28 de mükemmel sayidir.

        int number = 8128;
        int TotalOfNumbers = 0;

        for(int i = 1; i<number; i++){
            if(number%i==0){
                //TOPLA
                TotalOfNumbers+=i;
            }
        }
        if(TotalOfNumbers==number){
            System.out.println("Perfect Number");
        }
        else{
            System.out.println("Not Perfect Number");
        }
    }
}
