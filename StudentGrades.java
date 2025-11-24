import java.util.Scanner;
public  class StudentGrade{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);

	int firstCount = 0;
	int secondCount = 0;
	int thirdCount = 0;
	int fourthCount = 0;
	int fifthCount = 0;

	for(int counter = 1;  counter <= 5; counter++){
	System.out.print("Enter grade for students" + counter + ":";)
	int grade = input.nextInt();;

	switch(grade){
		case"a":
			firstCount++;
			break;
		case"b":
			secondCount++;
			break
		
	System.out.print("invalid please entry" + counter + "please enter a,b,c or d.");

	}
	System.out.print("Grade counts");
	System.out.print("A:" + firstCount)
	}
	}
}