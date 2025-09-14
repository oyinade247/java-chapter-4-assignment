import java.util.Scanner;

public class CreditLimit{
   public static void main(String[] args){
	
    Scanner input = new Scanner(System.in);

	System.out.print("Enter your account number: ");
	int account = input.nextInt();

	System.out.print("Enter your balance at the beginning of the month: ");
	int balance  = input.nextInt();

	
	System.out.print("Enter the total all items charged from you  this month: ");
	int charged  = input.nextInt();

	System.out.print("Enter the total credit or discount  applied to your account this month: ");
	int discount  = input.nextInt();

	
	System.out.print("Enter allowed credit limit: ");
	int limit  = input.nextInt();

        int newBalance = (balance + charged ) - discount ;

		if(newBalance > limit){
	 System.out.println("credit limit exceeded");
	}

	else{
	 System.out.printf("Your new balance is %d",remain);
	}

	}
}




