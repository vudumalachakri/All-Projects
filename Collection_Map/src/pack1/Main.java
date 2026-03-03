package pack1;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Main {

	public static void main(String[] args) {
           Map<String, String> countryMap = new HashMap<>();
	
		countryMap.put("IND", "India");
		countryMap.put("AFG", "Afghanistan");
		countryMap.put("UK", "United Kingdom");
		countryMap.put("RS", "Russia");
		countryMap.put("US", "United States of America");
		countryMap.put("NZ", "Newzeland");
		
		// fetch the only keys of this map object
		Set<String> keys = countryMap.keySet();
		System.out.println("The keys of this map object : ");
		System.out.println(keys);
		
		// fetch the only values of this map object
		Collection<String> values = countryMap.values();
		System.out.println("The values of this map object : ");
		System.out.println(values);
		
		// fetch the key-value pairs of this map object
		Set<Map.Entry<String, String>> entries = countryMap.entrySet();
		System.out.println("The key-value pairs of this map object : ");
		for (Map.Entry<String, String> me : entries) {
			System.out.println(me.getKey() + " , " + me.getValue().toUpperCase());
		}


	}

}
