import java.util.Scanner;

public class LeftAngleStar {

	public static void main(String[] args) {
		Scanner scanner =new Scanner(System.in);
		System.out.println("Enter the number of rows");
		int n = scanner.nextInt();
		printpattern(n);
		scanner.close();
	}

	private static void printpattern(int n) {
		for(int i=1;i<=n;i++) {
			for(int k=1;k<=2*(n-i);k++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("*"+" ");
			}
			System.out.println();
		}
	
	}
	}



