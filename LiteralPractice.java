public class LiteralPractice {
    public static void main (String [] Args) {
         
         //long variable with L suffix.
         long longNum = 100000000000L;
         
         //float variable with f suffix.
         float floatNum = 2.5f;
         
         /* char variable using Unicode escape sequence
          * (copyright symbol © is \u00A9)
          */
         char charLetter = '\u00A9';
     
         System.out.println("Long number = " + longNum);
         System.out.println("Float number = " + floatNum);
         System.out.println("Char letter = " + charLetter);
     
        }
}