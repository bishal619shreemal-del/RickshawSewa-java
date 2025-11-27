public class AushadhiPasal {
    public static void main (String [] Args ) {
        
        // Storing medicine names in english language using array of String
        String[] medicineNamesEng = {
            "Paracetamol",
            "Chlordiazep",
            "Clonazepam",
            "Doxycycline",
            "Amoxicillin"};
           
            
        
        // Storing medicine names in nepali language using array of String
            String[] medicineNamesNep = {
             "प्यारासिटामोल",
             "क्लोर्डियाजेप",
             "क्लोनाजेपाम",
             "डोक्सिसाइक्लिन",
             "एमोक्सिसिलिन"};
             
             
        //Storing medicine prices using array of double
             double[] pricesPerTab = {
             5,
             7,
             30,
             45,
             50};
             
             
        //Storing total stock of medicine using array of int
         int[] stock = {
             500,
             300,
             450,
             95,
             25};
             
             
        //Storing information about whether the given medicine requires prescription.
        boolean[] prescriptionRequired = {
             false,
             true,
             true,
             false,
             false};
             
             
        /* Using margins.
           Separating lines to creating headings and subheadings to make a fair format for our mecicine inventory menu.
           Using printf statement instead of print because printf enables width padding in a simple way.
         */
            System.out.print("========================================================================================================================================");
            System.out.print("\n");
            System.out.print("--------------------------------------------------");
            System.out.print(" ✅✅ Aushadhi Pasal Inventory ✅✅ ");
            System.out.print("--------------------------------------------------");
            System.out.print("\n");
            System.out.print("========================================================================================================================================");
            System.out.printf("\n %-5s %-30s %-30s %-26s %-15s %-30s","S.N","Medicine Name(EN)","Medicine Name(Np)","Price per tab(NPR)","Stock","Prescription Requirement");
            System.out.print("\n========================================================================================================================================");
            
            /*using "FOR LOOP" to print all the medicine names and its prices, stock, prescription requirement
             * stored earlier in String array, double array, int array and boolean array respectively.
             * and separating each lines using margins.
             */
            for (int i=0 ; i<medicineNamesEng.length ; i++) {
                
            System.out.printf("\n %-5s %-30s %-65s NPR: %-20s %-25s %-30s",(i + 1),medicineNamesEng[i], medicineNamesNep[i], pricesPerTab[i], stock[i], prescriptionRequired[i]? "YES" : "NO");  
            System.out.print("\n----------------------------------------------------------------------------------------------------------------------------------------");
         }
            
         
         
         // Generating a simple, formatted inventory report that can be easily read and understood. 
            System.out.print("\n==========================");
            System.out.print("\n INVENTORY SUMMARY :- ");
            System.out.print("\n==========================");
            
            /*using "For loop" and "if...else" statement together
             * to analyze the remaining stock of each medicines stored in the String array.
            */
           
         for (int i=0 ; i<medicineNamesEng.length ; i++) {
             
             if (stock[i]<=50){
                 
                 
                 //providing alert message for low stock.
                 
                 System.out.print("\n ❌💀 ATTENTION-ALERT 💀❌: The stock of " + " (\"" + medicineNamesEng[i].toUpperCase() + "\") "+ " is CRITICALLY LOW. Please restock it promptly. Thank you! ");
                 System.out.print("\n------------------------------------------------------------------------------------------------------------------------------");
             }
             else if (stock[i]<=100) {
                 
                 
                 //proving warning message for critically low stock.
                 
                 System.out.print(" \n      ATTENTION-ALERT    : The stock of " + " (\""+ medicineNamesEng[i].toUpperCase() +"\") "+ " is getting low. Please restock it promptly. Thank you! ");
                 System.out.print("\n------------------------------------------------------------------------------------------------------------------------------");
             }
             
             
                    
                 }
                 
             }
                
        }     
      
    
