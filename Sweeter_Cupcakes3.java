// 3. A program that asks the user to enter two numbers and prints the larger one.

import java.util.Scanner; 

public class Sweeter_Cupcakes3 {

	public static void main(String[] args){
	Scanner input = new Scanner(System.in); 

	System.out.println("Enter First Number: "); 
	int first_number = input.nextInt(); 
	
	System.out.println("Enter Second Number: "); 
	int second_number = input.nextInt(); 

	
	if(first_number > second_number){
		System.out.println("Your First number is Greater!");
	} 

	else if(second_number > first_number){
		System.out.println("Your Second Number is Greater!");
	
	} else {
		System.out.println("The Numbers are Equal!");
	}	

	}

}