package practices;

public class AsalSayi {
    public static void main(String[] args) {
        int number = 37918123;
        boolean isPrime = true;

        if(number == 1){
            System.out.println("Not Prime Number");
            return;
        }
        if(number < 1){
            System.out.println("Unvalid Value");
        }

        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                isPrime = false;
            }

        }
        if (isPrime) {
            System.out.println("Prime number");
        }
        else {
            System.out.println("Not Prime number");
        }

        }

    }

