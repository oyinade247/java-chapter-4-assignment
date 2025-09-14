import java.util.Scanner;

public class CommissionCalculator{
   public static void main(String[] args){
	
    Scanner input = new Scanner(System.in);

	System.out.print("Enter the amount of goods you sold for this week: ");
	int sold = input.nextInt();


	int earnings = (sold * 9) / 100;

	int bonus = earnings + 200;

	System.out.printf("Your total earning for the %d good you sold is %d", sold, bonus);
   }
}