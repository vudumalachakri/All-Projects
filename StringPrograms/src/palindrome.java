import java.util.Scanner;

public class palindrome {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=scanner.nextLine();
		boolean flag=checkpalindromes(str);
		if(flag==true) {
			System.out.println("String is palindrome");
		}
		else {
			System.out.println(" string is not palindrome");
		}
		scanner.close();
	}

	private static boolean checkpalindromes(String str) {
		str=str.toLowerCase();
		char [] ch=str.toCharArray();
		int n=ch.length;
		boolean flag=true;
		for(int i=0,j=n-1;i<j;i++,j--) {
			if(ch[i]!=ch[j]) {
				flag=false;
				break;
			}
			
		}
		return flag;
		}
		
		
		
		
	}

	
