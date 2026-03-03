import java.util.Scanner;

public class Duplicates {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a String");
		String str=scanner.nextLine();
		findduplicates(str);
		scanner.close();
	}

	private static void findduplicates(String str) {
		str=str.toLowerCase();
		char ch[]=str.toCharArray();
		StringBuffer sb=new StringBuffer();
		for(int i=0;i<ch.length;i++) {
			if(sb.indexOf(String.valueOf(ch[i]))== -1) {	
				sb.append(ch[i]);
			}
		}
		System.out.println(sb);
		
	}
	

}
