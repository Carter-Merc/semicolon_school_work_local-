import java.util.Scanner; 

public class Sweeter_Cupcakes1 {


	
	public static void main(String[] args){
	
	Scanner input = new Scanner(System.in); 

		System.out.println("Input your kilometer "); 
		double kilometer = input.nextDouble(); 


		double miles = kilometer * 0.621371; 
		System.out.println("The Miles of " + kilometer + " is " + miles);  

		 

	}


}