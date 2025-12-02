import java.util.Scanner; 

public class Spicy_Snack3 {


	public static void main(String[] args){
	Scanner input = new Scanner (System.in); 
		
	System.out.println("Enter your passwprd: "); 
	char password = input.next().charAt(0); 

		if (password > 6 && password <= 10){
			System.out.println("medium"); 
		} else if (password < 6 ) {
			System.out.println("weak");
		} else if (password < 1) {
			System.out.println("Invalid"); 
		}
	}
}