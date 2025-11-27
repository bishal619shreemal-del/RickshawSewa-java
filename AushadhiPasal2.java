
    public class AushadhiPasal2 {
        public static void main (String[] args) {
            
            /*  First Step:
             *  Declare and assign variables of the data types String, int, double, and boolean.
             *  These variables store the medicine name in both English and Nepali,
             *  the stock quantity, the price, and whether a prescription is required.
             */
            
            String medNameEn1 = "Tramadol";
            String medNameNp1 = "ट्रामाडोल";     
            int stock1 = 80;                     //medicine one details
            double price1 = 25;
            boolean presc1 = true;
                
            String medNameEn2 = "Atorvastatin";
            String medNameNp2 = "एटोरभास्टेटिन";
            int stock2 = 600;                    //medicine two details
            double price2 = 40;
            boolean presc2 = false;
                
            String medNameEn3 = "Metformin";
            String medNameNp3 = "मेटफर्मिन";
            int stock3 = 850;                    //medicine three details
            double price3 = 55;
            boolean presc3 = false;
                
            
            String medNameEn4 = "Brufen";
            String medNameNp4 = "ब्रुफेन";
            int stock4 = 475;                    //medicine four details
            double price4 = 65;
            boolean presc4 = false;
                
            
            String medNameEn5 = "Paracetamol";
            String medNameNp5 = "प्यारासिटामोल";
            int stock5 = 900;                    //medicine five details
            double price5 = 120;
            boolean presc5 = false;

            /*  Second Step:
             *  Creating a medicine inventory menu with properly formatted output structure by using escape sequences
             *  to align headings and maintain consistent spacing.
             */  
            System.out.println("=================================================================================================================");
            System.out.println("                                             Aushadhi Pasal ");
            System.out.println("                                                                                                         औषधि पसल ");
            System.out.println("=================================================================================================================");
            System.out.println();
            System.out.println();
            System.out.println("-----------------------------------------------------------------------------------------------------------------");
            System.out.println("SN\t" + "Medicine Name" + "\t\t" + "औषधिको नाम" + "\t" + "Price (per strip) " + "\t" + "Stock" + "\t\t" + "Prescription?");
            System.out.println("-----------------------------------------------------------------------------------------------------------------");
            
            
            System.out.println("i.\t" + medNameEn1 + "\t\t" 
                                      + medNameNp1 + "\t\t\t" 
                                      + price1 + "\t\t"                     //Printing output for medicine 1.
                                      + stock1 + "\t\t" 
                                      + (presc1 ? "   YES" : "   NO"));
                                         
            System.out.println();
            System.out.println("ii.\t" + medNameEn2 + "\t\t" 
                                       + medNameNp2 + "\t\t" 
                                       + price2 + "\t\t"                    //Printing output for medicine 2.
                                       + stock2 + "\t\t" 
                                       + (presc2 ? "   YES" : "   NO"));
                                         
            System.out.println();                  
            System.out.println("iii.\t" + medNameEn3 + "\t\t" 
                                        + medNameNp3 + "\t\t\t" 
                                        + price3 + "\t\t"                   //Printing output for medicine 3.
                                        + stock3 + "\t\t" 
                                        + (presc3 ? "   YES" : "   NO"));
                                         
            System.out.println();                  
            System.out.println("iv.\t" + medNameEn4 + "\t\t\t" 
                                       + medNameNp4 + "\t\t\t" 
                                       + price4 + "\t\t"                    //Printing output for medicine 4.
                                       + stock4 + "\t\t"
                                       + (presc4 ? "   YES" : "   NO"));
                                         
            System.out.println();                  
            System.out.println("v.\t" + medNameEn5 + "\t\t" 
                                      + medNameNp5 + "\t\t" 
                                      + price5 + "\t\t"                     //Printing output for medicine 5.
                                      + stock5 + "\t\t" 
                                      + (presc5 ? "   YES" : "   NO"));
                                      
            
            /*  Third Step:
             *  Creating an inventory report to view total stock quantity, 
             *  total worth of medicine, 
             *  number of medicine that require prescription
             *  and the name of medicine running low on stock (with its value).
             */                            
            System.out.println();
            System.out.println("-----------------------------------------------------------------------------------------------------------------");
            System.out.println();
            System.out.println("                                             INVENTORY REPORT                                                    ");
            System.out.println();
            System.out.println("=================================================================================================================");
            System.out.println();
                
            int totalStock = stock1 + stock2 + stock3 + stock4 + stock5;          
                System.out.println("1. " + "Total stock = " + totalStock + " unit");
                System.out.println();
                
            double totalWorth = (stock1*price1) + (stock2*price2) + (stock3*price3) + (stock4*price4) + (stock5*price5);
                System.out.println("2. " + "Total medicine worth = Rs." + totalWorth);
                System.out.println();
                
            int totalRequirePresc = (presc1 ? 1:0)
                          + (presc2 ? 1:0)
                          + (presc3 ? 1:0)
                          + (presc4 ? 1:0)
                          + (presc5 ? 1:0);
                System.out.println("3. " + "Prescription Required = " + totalRequirePresc);
                System.out.println();
                
            String lowStock = (stock1<100? medNameEn1 + "("+stock1+"),": "")
                             +(stock2<100? medNameEn2 + "("+stock2+"),": "")
                             +(stock3<100? medNameEn3 + "("+stock3+"),": "")
                             +(stock4<100? medNameEn4 + "("+stock4+"),": "")
                             +(stock5<100? medNameEn5 + "("+stock5+"),": "");
                System.out.println("4. " + "Medicines low on stock = " + lowStock);
                System.out.println();
                System.out.println();
                System.out.println("-----------------------------------------------------------------------------------------------------------------");
                System.out.println("                                          End of inventory report                                                ");
                System.out.println("-----------------------------------------------------------------------------------------------------------------");
                                         
     }
}