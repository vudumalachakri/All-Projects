import java.util.LinkedHashMap;
import java.util.Scanner;

public class Frequency {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a String");
		String str=scanner.nextLine();
		findfrequency(str);
		scanner.close();
	}

	private static void findfrequency(String str) {
		str=str.toLowerCase();
		char[] ch = str.toCharArray();
		LinkedHashMap<Character,Integer> lhs=new LinkedHashMap<Character,Integer>();
		for(int i=0;i<ch.length;i++) {
			char c=ch[i];
			if(lhs.containsKey(c)) {
				int count=lhs.get(c);
				count++;
				lhs.put(c, count);
			}
			else {
			       lhs.put(c, 1);
			}
		}
		System.out.println(lhs);
			}
	

}
