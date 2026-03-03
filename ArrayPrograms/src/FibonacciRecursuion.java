import java.util.Scanner;

public class FibonacciRecursuion {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the number of terms to display fibonacci series");
		int n=scanner.nextInt();
		for(int i=0;i<n;i++) {
			int t=fibonacci(i);
			System.out.println(t+" ");
		}
		scanner.close();
		}
	private static int fibonacci(int i) {
		if(i==0)
			return 0;
		else if(i==1)
			return 1;
		else
			return fibonacci(i-1)+fibonacci(i-2);
	}
}



