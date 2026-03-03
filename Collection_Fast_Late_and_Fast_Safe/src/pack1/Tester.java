package pack1;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

class MyyThread1 extends Thread{
	CopyOnWriteArrayList<Integer> ar;
	public MyyThread1(CopyOnWriteArrayList<Integer> ar) {
		this.ar= ar;
	}
	@Override
	public void run() {
		try {
			//Set<Map.Entry<Integer,Integer>> entries = ar.entrySet();
			Iterator<Integer> itr = ar.iterator();
			while(itr.hasNext()) {
			System.out.println(itr.next());	
			}
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	}

class MyyThread2 extends Thread {
	CopyOnWriteArrayList<Integer> ar;

	public MyyThread2(CopyOnWriteArrayList<Integer> ar) {
		this.ar = ar;
	}
	@Override
	public void run() {
		try {
			ar.add(4);
		
	}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}
	
	
	}

public class Tester {
	public static void main(String[] args) {
		CopyOnWriteArrayList<Integer> ar = new CopyOnWriteArrayList<>();
		ar.add(2);
		ar.add(3);
		ar.add(7);
		//ar.get(ar);
		MyyThread1 t1 = new MyyThread1(ar);
		MyyThread2 t2 = new MyyThread2(ar);
		t1.start();
		t2.start();
		
		
	}

}
