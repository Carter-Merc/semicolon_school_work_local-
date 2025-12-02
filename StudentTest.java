public class StudentTest {

   public static void main(String[] args) {

	Student account1 = new Student("Cart Merc", 90); 
	Student account2 = new Student("Carmel Merc", 30.7);


	System.out.printf("%s's letter grade is %s%n",
	   account1.getName(), account1.getletterGrade());

	System.out.printf("%s's letter grade is %s%n",
	   account2.getName(), account2.getletterGrade());
   }
}