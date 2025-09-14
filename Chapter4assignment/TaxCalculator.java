import java.util.Scanner;

public class TaxCalculator{
   public static void main(String[] args){
	
    Scanner input = new Scanner(System.in);

	System.out.print("Enter your name as the first citizen: ");
        String nameOne = input.nextLine();
	System.out.print("Enter your earnings in a year: ")
	int earnOne = input.nextInt();

	System.out.println("Enter your name as the second citizen: ");
        String nameTwo = input.nextLine();
	System.out.print("Enter your earnings in a year: ")
	int earnTwo = input.nextInt();


	System.out.println("Enter your name as the third citizen: ");
        String nameThree = input.nextLine();
	System.out.print("Enter your earnings in a year: ")
	int earnThree = input.nextInt();

	   int earning = 0;

 	 if(earnOne <= 300000){
	    earning = earnOne * 0.15; 
	  }


  }
}
