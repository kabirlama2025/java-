import java.util.Scanner;
public class Compare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int x = input.nextInt();
        System.out.print("Enter second number: ");
        int y = input.nextInt();
        if (x > y) {
            System.out.println(x + " is greater");
        } else if (x < y) {
            System.out.println(y + " is greater");
        } else {
            System.out.println("Both numbers are equal");
        }

        input.close();
    }
}