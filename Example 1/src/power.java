import java.util.Scanner;
public class power {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number");
		int a=sc.nextInt();
		System.out.println("Enter second number");
		int b=sc.nextInt();
		double c=Math.pow(a, b);
		System.out.println("result="+c);
		sc.close();
	}

}
