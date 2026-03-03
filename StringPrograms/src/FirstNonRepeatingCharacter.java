import java.util.Arrays;
import java.util.Scanner;
import java.util.Scanner;
public class FirstNonRepeatingCharacter {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
	    System.out.println("Enter a String");
	    String str=scanner.nextLine();
	    findnonrepeatingcharacter(str);
	    scanner.close();
	}
	private static void findnonrepeatingcharacter(String str) {
		//str=str.toLowerCase();
		char[] ch=str.toCharArray();
	//	Arrays.sort(ch);
		
     
		for(int i=0;i<ch.length;i++) {
			int count=0;
			for(int j=i;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					count++;
					//i=j;
				}
			}
			if(count==0) {
				System.out.println(ch[i]);
				return;
			}
    }
		System.out.println("there is no non repeating character");
		
 }
}


