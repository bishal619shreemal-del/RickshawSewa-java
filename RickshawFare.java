import java.util.Scanner;
public class RickshawFare {
    public static void main(String[] args){
        
        Scanner scanner = new Scanner (System.in);
        
        System.out.println("====================================================================================================");
        System.out.println("                                    RICKSHAW-SEWA Travel Details                          ");
        System.out.println("====================================================================================================");
        System.out.println();
        
        System.out.print("\tEnter the total distance travelled (in km)\t:");
            double distance = scanner.nextDouble();
        
        System.out.print("\tEnter the time taken (in minutes)\t\t:");
            int ridingTime = scanner.nextInt();
        
        System.out.print("\tIs the customer local? (Y/N)\t\t\t:");
            char choice1 = scanner.next().toUpperCase().charAt(0);
            boolean local = (choice1=='Y');
            
        System.out.print("\tIs the travel during the night? (Y/N)\t\t:");
            char choice2 = scanner.next().toUpperCase().charAt(0);
            boolean night = (choice2=='Y');
            
            int baseFare = 25;
            int perKmCharge = 15;
            int perMinuteCharge = 5;
            double travelDistanceCharge = perKmCharge * distance;
            double travelTimeCharge = perMinuteCharge * ridingTime;
            double localDiscount=(distance>=5 && local==true)? 0.15 * baseFare : 0;
            double nightSurcharge = (night==true)? 0.25 * baseFare : 0;
            double totalFare = baseFare + travelDistanceCharge + travelTimeCharge - localDiscount + nightSurcharge;
                
                System.out.println();
                System.out.println();
                System.out.println("====================================================================================================");
                System.out.println("                                        RICKSHAW-SEWA BILL"                                  );
                System.out.println("====================================================================================================");
                System.out.println();
                System.out.println("\tBase Fare\t\t\t\t\t: \t\t\t +Rs."+baseFare);
                System.out.println("\tLocal Discount(15%)\t\t\t\t: \t\t\t -Rs.("+localDiscount+")");
                System.out.println("\tNight Surcharge(25%)\t\t\t\t: \t\t\t +Rs."+nightSurcharge);
                System.out.println("\tDistance Travelled (Charge per km=Rs.15)\t\t:\t"+distance+" km  \t +Rs."+ travelDistanceCharge);
                System.out.println("\tRiding Time (Charge per minute=Rs.5)\t\t:\t"+ridingTime+" min  \t +Rs."+ travelTimeCharge);
                System.out.println("----------------------------------------------------------------------------------------------------");
                System.out.println("\tThe TOTAL FARE is\t\t\t\t: \t\t\t =Rs." + totalFare);
                System.out.println();
                System.out.println();
                System.out.println("----------------------------------------------------------------------------------------------------");
                System.out.println("                                    THANK YOU FOR RIDING WITH US !                             ");
                System.out.println("-----------------------------------------------------------------------------------------------------");
        
        scanner.close();
        
    }
}