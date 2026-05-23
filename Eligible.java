import java.util.Scanner;

public class Eligible {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        boolean isCitizen = true;
        if (age >= 18 && isCitizen) {
            System.out.println("Eligible to vote");
        } else {
            System.out.println("Not eligible to vote");
        }
        input.close(); 
    }
}

