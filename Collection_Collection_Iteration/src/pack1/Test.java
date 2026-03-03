package pack1;

import java.util.ArrayList;
import java.util.Iterator;

class Thread1 extends Thread{
	ArrayList<Integer> ar;
	public Thread1(ArrayList<Integer> ar) {
		this.ar= ar;
	

	try {
		Iterator<Integer> itr = new ar.iterator();
		while(itr.hasNext());
		System.out.println(itr.next());
	}
	catch(Exception ex) {
		ex.printStackTrace();
	}
	}
}
	
class Thread2 extends Thread {
	ArrayList<Integer> ar;

	public Thread2(ArrayList<Integer> ar) {
		super();
		this.ar = ar;
	
	try {
		ar.add(800);
	
}
	catch(Exception ex) {
		ex.printStackTrace();
	}
	}

public class Test {
	public static void main(String[] args) {
		ArrayList<Integer> ar = new ArrayList<Integer> ();
		ar.add(100);
		ar.add(200);
		ar.add(300);
		Thread1 t1 = new Thread1(ar);
		Thread2 t2 = new Thread2(ar);
		t1.start();
		t2.start();
	}
}
}
