package pack1;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Test {

	public static void main(String[] args) {
		Map<Integer,String> m = new HashMap<>();
		m.put(1, "Blake");
		m.put(2, "simon");
		m.put(3, "deva");
		m.put(4, "robin");
		m.put(5, "surya");
		m.put(6, "vikram");
		m.put(7, "ramu");
		m.put(8, "krishna");
	    String k=m.get(6);
	    System.out.println(k);
	   
	
		Set<Integer> s = m.keySet();
		System.out.println("All the Keys in the Set");
		for(Integer x : s) {
			System.out.println(x);
		}
		
		Collection<String> c = m.values();
		System.out.println("All the values in the set");
		for(String v : c) {
			System.out.println(v);
		}
		Set<Map.Entry<Integer, String>> entries = m.entrySet();
		System.out.println("All the entry objects");
		for(Map.Entry<Integer,String> e :entries) {
			System.out.println(e);
		}
		
	}
	
}
