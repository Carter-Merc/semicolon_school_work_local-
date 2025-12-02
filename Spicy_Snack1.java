import java.util.Scanner; 

public class Spicy_Snack1{

	public static void main(String[] args){

	Scanner input = new Scanner(System.in);
	
	int first_semester_score; 
	int second_semester_score; 
	int third_semester_score;

		System.out.println("Enter your First Semester Score: "); 
		first_semester_score = input.nextInt(); 

		System.out.println("Enter your Second Semester Score: "); 
		second_semester_score = input.nextInt(); 

		System.out.println("Enter your third Semester Score: "); 
		third_semester_score = input.nextInt(); 

		int finalGrade = (first_semester_score + second_semester_score + third_semester_score) / 3; 
	
		if (finalGrade >= 90 && finalGrade <= 100) {
			System.out.println("Total Score for this Course: A");
		} 
		else if(finalGrade >= 80 && finalGrade < 90) {
			System.out.println("Total Score for this Course: B");
		} 
		else if(finalGrade >= 70 && finalGrade < 80) {
			System.out.println("Total Score for this Course C");
		} 
		else if(finalGrade >= 60 && finalGrade < 70) {
			System.out.println("Total Score for this Course is: D");
		} else {
			System.out.println("You Failed: F"); 
		}


	

	}

}