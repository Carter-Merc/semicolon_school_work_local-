import java.util.Scanner; 
public class Sweeter_Cupcakes6 {

	public static void main(String[] args){
	Scanner input = new Scanner(System.in); 
	
	System.out.print("Enter number of seconds: ");
        int totalSeconds = input.nextInt();

        // Convert seconds
        int hours = totalSeconds / 3600;              
        int remainingSeconds = totalSeconds % 3600;   

        int minutes = remainingSeconds / 60;          
        int seconds = remainingSeconds % 60;          

        // Output
        System.out.println("Hours: " + hours);
        System.out.println("Minutes: " + minutes);
        System.out.println("Seconds: " + seconds);

	}

}