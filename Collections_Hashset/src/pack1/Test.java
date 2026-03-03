package pack1;

import java.util.HashSet;

public class Test {

	public static void main(String[] args) {
		HashSet<String> hs = new HashSet<>();
		
		hs.add("spring");
		hs.add("Hibernate");
		hs.add("Java");
		hs.add("Oracle");
		hs.add("database");
		for(String x : hs) {
			
		int Hashcode = "spring".hashCode();
		System.out.println(Hashcode  );
		//int Hashvalue = Hashcode ^ (Hashcode >>> 16);
	
		//System.out.println(Hashvalue);
		//int bucketindex = Hashvalue & (16-1);
		//System.out.println(bucketindex);
			//System.out.println(x);
		}
	}

}
