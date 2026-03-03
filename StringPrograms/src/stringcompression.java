import java.util.Scanner;

public class stringcompression {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a String");
		String str=scanner.nextLine();
		findstringcompress(str);
		scanner.close();
		}

	private static void findstringcompress(String str) {
		char []ch=str.toCharArray();
		StringBuilder builder=new StringBuilder();
		int count=1;
		for(int i=0;i<ch.length;i++) {
			if(i+1<ch.length && ch[i]==ch[i+1]) {
				count++;
			}
			else {
				builder.append(ch[i]).append(count);
				count=1;
			}
		}
		System.out.println(builder);

		}

}
