import java.util.Scanner;

public class Mileage{
   public static void main(String[] args){
	
    Scanner input = new Scanner(System.in);

	 double totalMile = 0;
	 double totalGallon = 0;
	 int count = 0;
 

	System.out.print("Enter the miles driven: ");
	double miles = input.nextDouble();

	
	System.out.print("Enter the gallons used: ");
	double gallon = input.nextDouble();
 
	 System.out.print("Enter -1 to end your trip records: ");
	    int trip = input.nextInt();

	
	if (trip == -1){
	double eachTrip = miles / gallon;
System.out.printf("for each trip your miles per gallon is %.2f %n", eachTrip);
		}


	while(trip != -1){
	
	 totalMile += miles;
	   
	  totalGallon += gallon;
	   count++;

      System.out.print("Enter -1 to end your trip records: ");
	   trip = input.nextInt();

	if (trip == -1){
	double eachTrip = miles / gallon;
System.out.printf("for each trip your miles per gallon is %.2f %n", eachTrip);
		}
		
		else{
		  System.out.println("Continue");
		}


	  System.out.print("Enter the miles driven: ");
	  miles = input.nextDouble();

	   System.out.print("Enter the gallons used: ");
	    gallon = input.nextDouble();	


	}

	
		if(trip != -1){
		double averageTotal = totalMile / totalGallon;
		System.out.printf("The mile per gallon for the %d trip is %.2f", count, averageTotal);
		}

		else{
		   System.out.print("no miles and gallons were entered");
		}	  

	
  }
}