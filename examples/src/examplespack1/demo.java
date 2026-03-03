package examplespack1;

//import org.w3c.dom.ls.LSOutput;

public class demo {

	public static void main(String[] args) {
		String str = "THE SKY IS BLUE AND SOME SKY IS BLUE";
		System.out.println(str.charAt(1));
		int [] arr = {2,4,6,8};
		System.out.println(arr.length);
		System.out.println(str.indexOf("blue"));
		System.out.println(str.lastIndexOf("blue"));
		System.out.println(str.substring(8));
		System.out.println(str.toUpperCase());
		System.out.println(str.toLowerCase());
		System.out.println(str.replace("BLUE", "RED"));
		System.out.println(str.trim());
		String [] parts = str.split("k");
		System.out.println(parts[0]);
		
		
	}

}
