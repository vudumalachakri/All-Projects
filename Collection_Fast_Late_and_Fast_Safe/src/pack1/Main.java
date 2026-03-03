package pack1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

class MyThread1 extends Thread{
	ArrayList<Integer> ar;
	public MyThread1(ArrayList<Integer> ar) {
		this.ar= ar;
	}
	@Override
	public void run() {
		try {
			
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

class MyThread2 extends Thread {
	ArrayList<Integer> ar;

	public MyThread2(ArrayList<Integer> ar) {
		this.ar = ar;
	}
	@Override
	public void run() {
		try {
			ar.add(800);
		
	}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}
	
	
	}



public class Main {

	public static void main(String[] args) {
		ArrayList<Integer> ar = new ArrayList<>();
		ar.add( 100);
		ar.add( 200);
		ar.add( 300);
		MyThread1 t1 = new MyThread1(ar);
		MyThread2 t2 = new MyThread2(ar);
		ar.get(0);
		t1.start();
		t2.start();
		
	}

}
