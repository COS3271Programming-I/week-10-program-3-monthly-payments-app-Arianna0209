package week10;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MonthlyPaymentAPP {
	
	// This program calculates the user's monthly mortgage payments.
	
	static Scanner userinput = new Scanner(System.in);
	
	// Method for trapping InputMismatchException error on integers:
	static int intTry(String message) {
		int response;
		while (true) {
			try {
				System.out.print(message);
				response = userinput.nextInt();
				userinput.nextLine();
				return response;
			} 
			catch (InputMismatchException e) {
				System.out.println("Please enter a valid integer number (no decimal point).");
				userinput.nextLine();
				continue;
			}
		}
	}
	
	// Method for trapping InputMismatchException error on doubles:
	static double doubleTry(String message) {
		double response;
		while (true) {
			try {
				System.out.print(message);
				response = userinput.nextDouble();
				return response;
			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid number.");
				userinput.nextLine();
				continue;
			}
		}
	}
	
	// Monthly Payment calculator method:
	static double computeMonthlyPayment(
	                   double loanAmt,
	                   double ratePerYear,
	                   int numYears) {
	     ratePerYear = ratePerYear * 0.01; // Take the rate per year from percentage format to decimal.
		 double ratePerMonth = ratePerYear/12; // Calculate the monthly rate by dividing it by 12.
		 int numPayments = numYears * 12; // Calculate the number of months by dividing the years by 12.
	     double numerator = ratePerMonth * Math.pow((1 + ratePerMonth), numPayments); // Calculate the equation numerator.
	     double denominator = (Math.pow((1 + ratePerMonth), numPayments)) - 1; // Calculate the equation denominator.
	     double answer = loanAmt * (numerator/denominator); // Calculate the answer by multiplying the loan amt by the fraction.
	     return answer; // Return the answer.
	 }

	 public static void main (String[] args) {  
		 // Introduce the program to the user:
		 System.out.println("Welcome to Monthly Mortgage Calculator");
		 
		 // Ask the user to enter the information to calculate their monthly payment:
		 System.out.print ("\nEnter principle: $");
		 double a = userinput.nextDouble();
		 System.out.print ("Enter yearly interest rate without percent sign: ");
		 double b = userinput.nextDouble();
		 System.out.print ("Enter number of years: ");
	     int c = userinput.nextInt();
	     
	     // Print the answer:
	     System.out.format("\nThe monthly payment is $%.2f", computeMonthlyPayment(a,b,c));
	     
	     // Tell the user the program has ended:
	     System.out.println("\n\nProgram Ended.");
	     
	}
}

