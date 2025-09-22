import java.util.Scanner;
public class NumericalScore{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter any score in numerical value: ");	
	int score = input.nextInt();

	if(score >= 90){
	 System.out.print("A");
	}
	
	else if(score >= 80 && score <= 89){
	 System.out.print("B");
	}
	
	else if(score >= 70 && score <= 79){
	 System.out.print("C");
	}

	else if(score >= 60 && score <= 69){
	 System.out.print("D");
	}

	else{
	 System.out.print("F");
	}
	}
}