import java.util.Scanner;
public class WaterLevelMonitor
{
    public static void main(String []args){
        
        Scanner scanner = new Scanner(System.in);
        
        
            System.out.print("Enter the water level: ");
            int waterLevel = scanner.nextInt();
        
        
        /*
        while (waterLevel<= 1000) {
            System.out.print("\n");
            System.out.print("--------------------");
            System.out.print(" ✅✅  Status: Normal  ✅✅ ");
            System.out.print("--------------------");
            System.out.print("\n");
            System.out.print("\nEnter the water level again: ");
            waterLevel = scanner.nextInt();
        }
            System.out.print("\n");
            System.out.print("--------------------");
            System.out.print(" 💀💀 WARNING: THE WATER LEVEL HAS EXCEEDED THE LIMIT 💀💀 ");
            System.out.print("--------------------");
            System.out.print("\n");
        */
           System.out.print(waterLevel >1000 ? "Status : Alert : water level has exceeded the limit." : "Status:Normal");
        scanner.close();
    
        
        
        
        
         
        
        
    }
}