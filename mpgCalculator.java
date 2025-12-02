import java.util.Scanner; 

public class MpgCalculator{

	public static void main(String[] args){
	Scanner input = new Scanner(System.in); 

	   int milesDriven; 
	   int gallonPerMile;
	   int totalMiles = 0;
	   int totalGallons = 0; 

	   System.out.println("How many miles have you covered(-1 to end): ");
	   milesDriven = input.nextInt();

		while (milesDriven != -1) {
		   System.out.println("How many Gallons have you used(-1 to end): "); 
		   gallonPerMile = input.nextInt(); 

		   totalMiles += milesDriven; 
		   totalGallons += gallonPerMile;

		   double tripMPG = (double) milesDriven / gallonPerMile; 
		   double combinedMPG = (double) totalMiles /totalGallons; 
		   
		   
		   System.out.printf("The Miles per gallon this trip:%.2f%n", tripMPG);
		   System.out.printf("The Combined Miles per gallon so far:%.2f%n", combinedMPG); 	
		   

		   System.out.println("How many miles have you covered(-1 to end): ");
	   	   milesDriven = input.nextInt();

		 
		}


	  	System.out.println("Program Ended!"); 
	       
	}

}