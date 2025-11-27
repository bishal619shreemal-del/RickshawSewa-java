import java.util.Scanner;
public class FizzBizz {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter any number");
        int num = scanner.nextInt();
        String result;
        if (num%3==0 && num%5==0){
            result = "The given number is FizzBizz";
        }
        else if (num%5==0){
            result = "The given number is Fizz";
        }
        else if (num%3==0){
            result = "The given number is Bizz";
        }
        else {
             result = "The given number is not FizzBizz";   
        }
        System.out.print(result);
        scanner.close();
        
    }
    
}