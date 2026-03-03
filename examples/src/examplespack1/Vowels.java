package examplespack1;

import java.util.Scanner;

public class Vowels {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a String");
		String str = scanner.nextLine();
		countvowelsandconsonants(str);
		scanner.close();

	}

	private static void countvowelsandconsonants(String str) {
		str.toLowerCase();
		int vc=0,cc=0;
		
		for(int i =0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(Character.isLetter(ch)) {
				switch(ch) {
				case 'a':
				case 'e':
				case 'i':
				case 'o':
				case 'u':
					vc++;
					break;
					default:
						cc++;
				}
				
			}
			
			
		}
		System.out.println(cc);
		System.out.println(vc);
		
	}

}
