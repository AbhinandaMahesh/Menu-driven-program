import java.util.*;
public class Project {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Choice 1) To print Hello 2) Multiplication Table 3) Max of Numbers");
		System.out.println("Enter your choice: -");
		int choice = sc.nextInt();
		
		
		switch(choice) {
		case 1:
			System.out.println("Hello World");
			break;
		case 2:
			System.out.println("Enter a number to be multiplied");
			int a = sc.nextInt();
			for(int i = 1 ; i<= 10; i++) {
				System.out.println(a + " x " + i + " = " + (a * i));
			}
			break;
		case 3:
			System.out.println("Enter the two values to know the max");
			int x = sc.nextInt(), y = sc.nextInt();
			System.out.println("Max:- " + Math.max(x, y));
			break;
			
			default:
				System.out.println("invalid choice");
		}
		
	}

}
