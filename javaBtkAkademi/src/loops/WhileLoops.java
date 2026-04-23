package loops;

public class WhileLoops {
    public static void main(String[] args) {
        int i = 0;
        while(i<=10){
            System.out.println(i);
            i+=2;
        }
        System.out.println("While döngüsü bitti");

        //Do-While
        int j = 1;
        do {
            System.out.println(j);
            j+=2;
        }while(j<=10);
        System.out.println("Do - While döngüsü bitti");
    }
}
