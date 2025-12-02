// A program that ask for the length and width of a rectangle, then print its area.

import java.util.Scanner; 

public class Sweeter_Cupcakes5 {


	public static void main(String[] args){
	Scanner input = new Scanner(System.in); 

		System.out.println("Input the length of your Triangle: "); 
		int length = input.nextInt(); 
		
		System.out.println("Input the width of your Triangle: "); 
		int width = input.nextInt();

	
		double area =  length * width; 

		System.out.println("The Area of your Triangle: " + area);  
		 

	}

} 