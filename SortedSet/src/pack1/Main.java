package pack1;

import java.util.NavigableSet;
import java.util.TreeSet;

public class Main {

	public static void main(String[] args) {
		NavigableSet<Integer> ns = new TreeSet<Integer> ();
		ns.add(1);
		ns.add(2);
		ns.add(3);
		ns.add(4);
		ns.add(5);
		
		Integer a = ns.lower(4);
		System.out.println(a);
		Integer b = ns.floor(4);
		System.out.println(b);
		Integer c = ns.higher(4);
		System.out.println(c);
		Integer d = ns.ceiling(4);
		System.out.println(d);
		Integer e = ns.pollFirst();
		System.out.println(e);
		Integer f = ns.pollLast();
		System.out.println(f);
		NavigableSet<Integer> g = ns.descendingSet();
		System.out.println(g);
		System.out.println("============================");
		for(Integer x: ns) {
			System.out.println(x);
		}
		

	}

}
