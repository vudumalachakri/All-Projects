package pack3;

public class Main {

	public static void main(String[] args) throws CloneNotSupportedException {
		ClassA ca = new ClassA(10,20);
		ClassA clonedca = (ClassA) ca.clone();
		System.out.println("Original Object :" + ca);
		System.out.println("Cloned Object :" + clonedca);
		System.out.println("===================================================");
		
		ca.getClassb().setA(101);
		ca.getClassb().setB(102);
		System.out.println("Original Object :" + ca);
		System.out.println("Clone Object :" + clonedca);
		
		

	}

}
