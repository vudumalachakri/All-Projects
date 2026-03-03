package com.example;

import java.util.ArrayList;
import java.util.List;

class Buffer {
	List <Integer> buffer =new ArrayList <Integer> ();
	int capacity;
	public Buffer(int capacity) {
		this.capacity=capacity;
	}
	public synchronized void produce(int value) throws InterruptedException {
		if(buffer.size()==capacity) {
			System.out.println("buffer is full producer is waiting");
			wait();
		}
		buffer.add(value);
		System.out.println("producer has put " + value  + "buffer size " + buffer.size());
		notifyAll();
	
	}
	public synchronized void consume(int value) throws InterruptedException {
		if(buffer.size()==0) {
			System.out.println("Buffer is empty,consumer is waiting");
			wait();
		}
		int x = buffer.remove(0);
		System.out.println("consumer has received :" + x + "buffersize :" + buffer.size());
		notifyAll();
	}
	
}
class Producer extends Thread {
	public Buffer bufferobj;
	public Producer (Buffer bufferobj) {
		this.bufferobj = bufferobj;
	}
	@Override
	public void run() {
		for(int i = 1;i<=10;i++) {
			try {
				Thread.sleep(2000);
				bufferobj.produce(i);
			}
			catch(Exception ex) {
				ex.printStackTrace();
			}
		}
	}
	
}
class Consumer extends Thread {
	public Buffer bufferobj;
	public Consumer (Buffer bufferobj) {
		this.bufferobj = bufferobj;
	}
	@Override
	public void run() {
		for(int i = 1;i<=10;i++) {
			try {
				Thread.sleep(3000);
				bufferobj.consume(i);
			}
			catch(Exception ex) {
				ex.printStackTrace();
			}
		}
	}
	
}

public class producerandconsumer {
	public static void main(String[] args) {
		Buffer buffer = new Buffer(5);
		
		Producer producer = new Producer(buffer);
		Consumer consumer = new Consumer(buffer);
		producer.start();
		consumer.start();
		
		
	}

}
