import java.util.Scanner;
public class celsiustofarenheit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the value of celsius");
		double c=scan.nextDouble();
		double f=(c * 9/5)+32;
		System.out.println("farenheitvalue:"+f);
		scan.close();

	}

}
