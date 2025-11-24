import java.util.Scanner;

public class Numbers{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	int counter = 0;
	int end = -1;
		System.out.print("Enter any number(enter -1 to end)");
	int number = input.nextInt();
	int largest = number;
	int smallest = number;


	while(counter != end){
		System.out.print("Enter any number(enter -1 to end)");
	number = input.nextInt();
	

	if (number < smallest){
		number = smallest;
	}else if(number > largest){
		number = largest;
	}counter ++;
	
	}
	System.out.print("Largest number:" + largest);
	System.out.print("Smallest number: + smallest");

	}

}