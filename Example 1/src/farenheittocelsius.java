import java.util.Scanner;
public class farenheittocelsius {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the value of farenheit");
		double f=scan.nextDouble();
		double c=(f-32)*5/9;
		System.out.println("celsiusvalue:"+c);
		scan.close();
	}

}
