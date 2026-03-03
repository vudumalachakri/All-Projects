import java.util.Scanner;

public class reverseofeachcharacter {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a String");
		String str=scanner.nextLine();
		findreverseofeachcharacter(str);
		scanner.close();
	}

	private static void findreverseofeachcharacter(String str) {
		String [] strings=str.split(" ");
		StringBuffer result=new StringBuffer();
		for(int i=0;i<strings.length;i++) {
			StringBuffer sb=new StringBuffer(strings[i]);
			sb.reverse();
			result.append(sb + " ");
			}
		 System.out.println(result);

	}
	   
}
