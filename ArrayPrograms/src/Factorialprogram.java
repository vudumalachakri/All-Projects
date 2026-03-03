import java.util.Scanner;

public class Factorialprogram {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=scanner.nextInt();
		int t=factorial(n);
		System.out.println(t+" ");
		scanner.close();
	}

	private static int factorial(int n) {
		if(n==0 || n==1)
				return 1;
		else
			return n*factorial(n-1);
	}
	

}
