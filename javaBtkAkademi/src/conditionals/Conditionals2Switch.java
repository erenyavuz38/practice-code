package conditionals;

public class Conditionals2Switch {
    public static void main(String[] args) {
        char grade = 'A';

        switch (grade) {
            case 'A':
                System.out.println("Perfect");
                break;
            case 'B':
                System.out.println("Good");
                break;
            case 'C':
                System.out.println("OK");
                break;
            case 'D':
                System.out.println("Enough");
                break;
            case 'F':
                System.out.println("Failed");
                break;
            default:
                System.out.println("Unvalid value");

        }

    }
}
