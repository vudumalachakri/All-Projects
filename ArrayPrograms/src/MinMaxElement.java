import java.util.Scanner;

public class MinMaxElement {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size=scanner.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<size;i++) {
		System.out.println("Enter the value for index" + i);
		arr[i]=scanner.nextInt();
		}
		findminmax(arr);
		scanner.close();		
	}

	private static void findminmax(int[] arr) {
		int min=Integer.MAX_VALUE;
		int max=Integer.MIN_VALUE;
		for(int k :arr) {
			if (k < min)
				min = k;
			if(k > max)
				max = k;
		}
		System.out.println("min="+min);
		System.out.println("max="+max);
			}

}
