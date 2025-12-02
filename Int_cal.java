import java.util.Scanner; 

public class Int_cal{

   public static void main(String args []){

   Scanner cal = new Scanner(System.in); 
   int number1, number2, number3, result; 
   int ace, axe; 

   
       
   System.out.println("Enter your first number: "); 
   number1 = cal.nextInt(); 

   System.out.println("Enter your Second number: "); 
   number2 = cal.nextInt(); 
  
   System.out.println("Enter your third number: "); 
   number3 = cal.nextInt(); 

   result = number1 + number2 + number3; 
   ace = number1 + number2 + number3 / 4; 
   axe = (number3 / 4) + number1 + number2; 
   System.out.printf("The Sum of %d, %d, and %d is %d%n ", number1, number2, number3, result); 
   System.out.printf("Ace = %d%n, axe = %d", ace, axe); 

}

}

