import java.util.Scanner;

public class SumCube{
   public static void main(String[] args){
	
    Scanner input = new Scanner(System.in);

	System.out.print("Enter any number");
	 int number = input.nextInt();

	   int store = number;
 	int multiply = 1;
       int sum = 1;
	while(number > 0){
         int count  = 1;
         int remainder = number % 10;
          
	   while(count <= 2){
        multiply += remainder * remainder;
           count++;
	   }
           number = number / 10;

         	 }	
 System.out.print(multiply);

	 
	}
}