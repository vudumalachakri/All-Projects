
public class main {

	public static void main(String[] args) {
		System.out.println("String[]");
		
		int[] x= {1,2,3};
		main(x);
		
		main(args,10);
	}
	public static void main(int[] args) {
		System.out.println("int[]");
	}
	public static void main(String[] args,int number) {
		System.out.println("String[],int");
	}
		
}
