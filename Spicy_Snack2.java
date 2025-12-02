import java.util.Scanner; 

public class Spicysnack2 {
	public static void main(String[] args){
	Scanner input = new Scanner(System.in); 

	int first_number; 
	int second_number; 
	char operator; 

	System.out.println("Welcome to your My Java Calculator,\nLets Perform some Simple Calculations"); 

	System.out.println("Enter your first number: ");
	first_number = input.nextInt();  

	System.out.println("Enter your operator: ");
	operator = input.next().charAt(0);

	System.out.println("Enter your second number: ");
	second_number = input.nextInt(); 

	

		if(operator == '+'){
			int answer = first_number + second_number; 
			System.out.println("Your Answer is: " + answer); 

		} else if (operator == '-') {
			int answer = first_number - second_number; 
			System.out.println("Your answer is: " + answer); 
		} else if (operator == '*') {
			int answer = first_number * second_number; 
			System.out.println("Your answer is: " + answer); 
		} else if(operator == '/') {
			int answer = first_number / second_number; 
			System.out.println("Your answer is: " + answer);
		}
  


	 

	}

}