import java.util.Scanner; 

public class Exercise2_16 {

	public static void main(String[] args){

	   Scanner input = new Scanner(System.in); 
	   int num; 
	   int num_square = num * num; 

		System.out.println("Enter a number: ");
		num = input.nextInt(); 

		if ( num < 100 ) {
			System.out.println("The Number is less than 100"); 
		} 
		
		if ( num == 100) {
			System.out.println("The Number is equal to 100"); 
		}
		
		if (num > 100) {
			System.out.println("The Number is greater 100");
		}

		if (num_square == 100) {
			System.out.println("The Square is equal to 100");
		}

		if (num_square > 100) {
			System.out.println("The Sqare is equal to 100"); 
		}
	}


}



	

Is it greater than 100?

Is it equal to 100?

Is it not equal to 100?

Or is it less than 100? 


The number is less than 100”

“The number is equal to 100”

“The number is greater than 100”

“The square is greater than 100”

“The square is not equal to 100”