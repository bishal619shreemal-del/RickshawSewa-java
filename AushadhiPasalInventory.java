public class AushadhiPasalInventory {
    public static void main (String [] args ) {
                
                //medicine one details:
                String medNameEn1 = "Paracetamol";
                String medNameNp1 = "प्यारासिटामोल";
                int medStock1 = 800;
                double price1 = 25;
                boolean prescriptionRequirement1 = false;
                
                //medicine two details:
                String medNameEn2 = "Brufen";
                String medNameNp2 = "ब्रुफेन";
                int medStock2 = 700;
                double price2 = 40;
                boolean prescriptionRequirement2 = false;
                
                //medicine three details:
                String medNameEn3 = "Flexon";
                String medNameNp3 = "फ्लेक्सन";
                int medStock3 = 850;
                double price3 = 55;
                boolean prescriptionRequirement3 = false;
                
                //medicine four details:
                String medNameEn4 = "Aceclofenac";
                String medNameNp4 = "एसिक्लोफेनेक";
                int medStock4 = 0;
                double price4 = 65;
                boolean prescriptionRequirement4 = false;
                
                //medicine five details:
                String medNameEn5 = "Tramadol";
                String medNameNp5 = "ट्रामाडोल";
                int medStock5 = 90;
                double price5 = 120;
                boolean prescriptionRequirement5 = true;
                
                //medicine six details:
                String medNameEn6 = "Amoxicillin";
                String medNameNp6 = "एमोक्सिसिलिन";
                int medStock6 = 650;
                double price6 = 80;
                boolean prescriptionRequirement6 = true;
                
                //medicine seven details:
                String medNameEn7 = "Azithromycin";
                String medNameNp7 = "एजिथ्रोमाइसिन";
                int medStock7 = 500;
                double price7 = 120;
                boolean prescriptionRequirement7 = true;
                
                int lowmedStock = 100;

                System.out.println("=================================================================================================================================");
                System.out.println("|                                                Dharan Aushadhi Pasal ");
                System.out.println("                                                                                                                     धरान औषधि पसल ");
                System.out.println("=================================================================================================================================");
                System.out.println();
                System.out.println();
                System.out.println("---------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("SN " + "Medicine Name" + "\t\t" + "औषधिको नाम" + "\t" + "   Price per 10 Tabs" + "\t" + "Prescription?" + "\t\t" + "medStock");
                System.out.println("---------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("1. " + medNameEn1 + "\t\t" 
                                         + medNameNp1 + "\t\t" 
                                         + price1 + "\t\t" 
                                         + (prescriptionRequirement1 ? "   YES" : "   NO") + "\t\t\t" 
                                         + medStock1 + " " 
                                         + (medStock1>0 && medStock1<lowmedStock ? "--> Alert : Low medStock" : "")
                                         +(medStock1 == 0 ? " --> not available" : ""));
                System.out.println();
                System.out.println("2. " + medNameEn2 + "\t\t" 
                                         + medNameNp2 + "\t\t\t" 
                                         + price2 + "\t\t" 
                                         + (prescriptionRequirement2 ? "   YES" : "   NO") + "\t\t\t" 
                                         + medStock2 + " "
                                         + (medStock2>0 && medStock2<lowmedStock ? "--> Alert : Low medStock" : "")
                                         +(medStock2 == 0 ? " --> not available" : ""));
                System.out.println();                  
                System.out.println("3. " + medNameEn3 + "\t\t" 
                                         + medNameNp3 + "\t\t\t" 
                                         + price3 + "\t\t" 
                                         + (prescriptionRequirement3 ? "   YES" : "   NO") + "\t\t\t" 
                                         + medStock3 + " " 
                                         +(medStock3>0 && medStock3<lowmedStock ? "--> Alert : Low medStock" : "")
                                         +(medStock3 == 0 ? " --> not available" : ""));
                System.out.println();                  
                System.out.println("4. " + medNameEn4 + "\t\t" 
                                         + medNameNp4 + "\t\t" 
                                         + price4 + "\t\t" 
                                         + (prescriptionRequirement4 ? "   YES" : "   NO") + "\t\t\t" 
                                         + medStock4 + " " 
                                         + (medStock4>0 && medStock4<lowmedStock ? "--> Alert : Low medStock" : "")
                                         +(medStock4 == 0 ? " --> not available" : ""));
                System.out.println();                  
                System.out.println("5. " + medNameEn5 + "\t\t" 
                                         + medNameNp5 + "\t\t\t" 
                                         + price5 + "\t\t" 
                                         + (prescriptionRequirement5 ? "   YES" : "   NO") + "\t\t\t" 
                                         + medStock5 + " " 
                                         + (medStock5>0 && medStock5<lowmedStock ? "--> Alert : Low medStock" : "")
                                         +(medStock5 == 0 ? " --> not available" : ""));
                System.out.println();                  
                System.out.println("6. " + medNameEn6 + "\t\t" 
                                         + medNameNp6 + "\t\t" 
                                         + price6 + "\t\t" 
                                         + (prescriptionRequirement6 ? "   YES" : "   NO") + "\t\t\t" 
                                         + medStock6 + " " 
                                         + (medStock6>0 && medStock6<lowmedStock ? "--> Alert : Low medStock" : "")
                                         +(medStock6 == 0 ? " --> not available" : ""));
                System.out.println();                  
                System.out.println("7. " + medNameEn7 + "\t\t" 
                                         + medNameNp7 + "\t\t" 
                                         + price7 + "\t\t" 
                                         + (prescriptionRequirement7 ? "   YES" : "   NO") + "\t\t\t"
                                         + medStock7 + " " 
                                         + (medStock7>0 && medStock7<lowmedStock ? "--> Alert : Low medStock" : "")
                                         +(medStock7 == 0 ? " --> not available" : ""));
                System.out.println();
                System.out.println("---------------------------------------------------------------------------------------------------------------------------------");
                System.out.println();
                System.out.println();
                System.out.println("=================================================================================================================================");
                System.out.println("                                                    Inventory Report");
                System.out.println("=================================================================================================================================");
                System.out.println();
                System.out.println();
                
                int totalKinds=0;
                totalKinds +=(medNameEn1.isEmpty() ? 0:1)
                            +(medNameEn2.isEmpty() ? 0:1)
                            +(medNameEn3.isEmpty() ? 0:1)
                            +(medNameEn4.isEmpty() ? 0:1)
                            +(medNameEn5.isEmpty() ? 0:1)
                            +(medNameEn6.isEmpty() ? 0:1)
                            +(medNameEn7.isEmpty() ? 0:1);
                System.out.println("1. " + "Total kinds of medicine available : " + totalKinds);
                System.out.println();
                
                
                int totalPrescription=0;
                totalPrescription += (prescriptionRequirement1 ? 1 : 0)
                                   + (prescriptionRequirement2 ? 1 : 0)
                                   + (prescriptionRequirement3 ? 1 : 0)
                                   + (prescriptionRequirement4 ? 1 : 0)
                                   + (prescriptionRequirement5 ? 1 : 0)
                                   + (prescriptionRequirement6 ? 1 : 0)
                                   + (prescriptionRequirement7 ? 1 : 0);
                System.out.println("2. " + "Medicine that require doctor's prescription : " + totalPrescription);
                System.out.println();
                
                int withoutPrescription = totalKinds - totalPrescription;
                System.out.println("3. " + "Over the counter : " + withoutPrescription);
                System.out.println();
                
                String notAvailable = (medStock1==0 ? medNameEn1 + "* " : "")
                                     +(medStock2==0 ? medNameEn2 + "* " : "")
                                     +(medStock3==0 ? medNameEn3 + "* " : "")
                                     +(medStock4==0 ? medNameEn4 + "* " : "")
                                     +(medStock5==0 ? medNameEn5 + "* " : "")
                                     +(medStock6==0 ? medNameEn6 + "* " : "")
                                     +(medStock7==0 ? medNameEn7 + "* " : "");                     
                System.out.println("4. " + "Medicines not available : " + notAvailable);
                System.out.println();
                
                String lowMed = (medStock1>0 && medStock1<=lowmedStock ? medNameEn1 + "(" + medStock1 + ")*" + " " : "")
                               +(medStock2>0 && medStock2<=lowmedStock ? medNameEn2 + "(" + medStock2 + ")*" + " " : "")
                               +(medStock3>0 && medStock3<=lowmedStock ? medNameEn3 + "(" + medStock3 + ")*" + " " : "")
                               +(medStock4>0 && medStock4<=lowmedStock ? medNameEn4 + "(" + medStock4 + ")*" + " " : "")
                               +(medStock5>0 && medStock5<=lowmedStock ? medNameEn5 + "(" + medStock5 + ")*" + " " : "")
                               +(medStock6>0 && medStock6<=lowmedStock ? medNameEn6 + "(" + medStock6 + ")*" + " " : "")
                               +(medStock7>0 && medStock7<=lowmedStock ? medNameEn7 + "(" + medStock7 + ")*" + " " : "");
                System.out.println("5. " + "Medicines low on medStock : " + lowMed);
                System.out.println();
                System.out.println();
                                
                System.out.println("---------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("                                      Thank You! For visiting Dharan Aushadhi Pasal ");
                System.out.println("                                                                                                 धरान औषधि पसलमा आउनु भएकोमा धन्यवाद ।");
                System.out.println("---------------------------------------------------------------------------------------------------------------------------------");
                System.out.println();
                System.out.println();
    }
}        
