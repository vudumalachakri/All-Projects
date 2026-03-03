import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter first String");
		String str1=scanner.nextLine();
		System.out.println("Enter second String");
		String str2=scanner.nextLine();
		boolean flag=checkAnagram(str1,str2);
		if(flag==true) {
			System.out.println("Both the strings are anagrams");
		}
		else {
			System.out.println("Both the strings are not anagrams");
		}
		scanner.close();
	}

	private static boolean checkAnagram(String str1, String str2) {
		if(str1.length()!=str2.length())
		return false;
		str1=str1.toLowerCase();
		str2=str2.toLowerCase();
		char ch1[]=str1.toCharArray();
		char ch2[]=str2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		boolean flag=true;
		for(int i=0;i<ch1.length;i++) {
			if(ch1[i]!=ch2[i]) {
				flag=false;
				break;
			}
		}
		return flag;
			
		}
		
		
		
	}
	


