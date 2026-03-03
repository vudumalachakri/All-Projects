
public class Pangram {
	static boolean pangram(String S) {
		String t = "abcdefghijklmnopqrstuvwxyz";
		S = S.toLowerCase();
		System.out.println(S);
		int count = 0;
		for(int i =0;i<t.length();i++) {
			if(S.indexOf(t.charAt(i))>=0) {
				count++;
			}
			else
				break;
		}
		if (count == 26) {
			return true;
		}
		else {
			return false;
		}
	}
	

	public static void main(String[] args) {
		String S = "The quick brown fox jumps over a lazy dog";
		System.out.println(pangram(S));
		
	}

}
