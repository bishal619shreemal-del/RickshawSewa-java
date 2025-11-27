import java.util.Scanner;
public class ForLoopUserInput{
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
        System.out.print("Enter any number: ");
            int tableOf = scanner.nextInt();
    for(int i=1;i<=10;i++){
        System.out.println(tableOf+" x "+i+" = "+(i*tableOf));
        
    }
    scanner.close();
    }
}