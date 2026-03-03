package pack1;

import java.util.HashSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class Test {

	public static void main(String[] args) {
		SortedSet<Integer> ss = new TreeSet<> ();
		ss.add(1);
		ss.add(2);
		ss.add(3);
		ss.add(4);
		ss.add(5);
		ss.add(6);
		
		Integer x=ss.last();
		System.out.println(x);
		SortedSet<Integer> y = ss.headSet(6);
		System.out.println(y);
		SortedSet<Integer> a = ss.tailSet(1);
		System.out.println(a);
		SortedSet<Integer> b = ss.subSet(2, 4);
		System.out.println(b);
		
		
		
		for(Integer i : ss) {
			System.out.println(i);
		}
		
	
		
	}

}
