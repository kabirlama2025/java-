import java.util.Scanner;
public class Comparision {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double a = input.nextDouble();
        if (a > 0) {
            System.out.println("Positive number");
        } 
        else if (a < 0) {
            System.out.println("Negative number");
        } 
        else {
            System.out.println("Zero");
        }
         input.close();
    }
}