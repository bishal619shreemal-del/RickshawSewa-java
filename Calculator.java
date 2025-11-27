import java.util.Scanner;
public class Calculator{
    public static void main(String []args){
        Scanner scanner = new Scanner (System.in);
        
        int number1;
        int number2;
        int sum;
        
        System.out.print("Enter the first number: ");
        number1 = scanner.nextInt();
        
        System.out.print("Enter the second number: ");
        number2 = scanner.nextInt();
        
        sum = number1 + number2;
        
        System.out.print("The sum is: " + sum);
        
        scanner.close();
    }
}