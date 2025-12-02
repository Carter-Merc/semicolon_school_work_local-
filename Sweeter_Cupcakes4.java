// A program that asks the user for the base and height of a triangle and prints its area. (Area =0.5 × base × height)

import java.util.Scanner; 

public class Sweeter_Cupcakes4 {


	public static void main(String[] args){
	Scanner input = new Scanner(System.in); 

		System.out.println("Input the height of your Triangle: "); 
		int height = input.nextInt(); 
		
		System.out.println("Input the base of your Triangle: "); 
		int base = input.nextInt();

	
		double area = 0.5 * base * height; 

		System.out.println("The Area of your Triangle: " + area);  
		 

	}

} 