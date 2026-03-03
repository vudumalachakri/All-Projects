package pack1;

//import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.lang.Iterable;
import java.util.concurrent.ConcurrentHashMap;

class Thread1 extends Thread{
	ConcurrentHashMap<Integer,Integer> ar;
	public Thread1(ConcurrentHashMap<Integer,Integer> ar) {
		this.ar= ar;
	}
	@Override
	public void run() {
		try {
			Set<Map.Entry<Integer,Integer>> entries = ar.entrySet();
			Iterator<Map.Entry<Integer, Integer>> itr = entries.iterator();
			while(itr.hasNext()) {
			System.out.println(itr.next());	
			
			}
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	}

class Thread2 extends Thread {
	ConcurrentHashMap<Integer,Integer> ar;

	public Thread2(ConcurrentHashMap<Integer,Integer> ar) {
		this.ar = ar;
	}
	@Override
	public void run() {
		try {
			ar.put(4,800);
		
	}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}
	
	
	}

public class Test {
	public static void main(String[] args) {
		ConcurrentHashMap<Integer,Integer> ar = new ConcurrentHashMap<>();
		ar.put(2, 100);
		ar.put(3, 200);
		ar.put(7, 300);
		Integer w =ar.get(3);
		System.out.println(w);
		Thread1 t1 = new Thread1(ar);
		Thread2 t2 = new Thread2(ar);
		
		t1.start();
		t2.start();
		
		
	}
		
	}



