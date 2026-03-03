package pack2;

public class Main {

	public static void main(String[] args) throws CloneNotSupportedException{
		ClassA ca  = new ClassA(10,20);
		ClassA clonedA = (ClassA) ca.clone();
		System.out.println("original Object :" + ca);
		System.out.println("Cloned Object :" + clonedA);
		System.out.println("=========================================");
		ca.getClassb().setA(101);
		ca.getClassb().setB(102);
		System.out.println("Original object :" + ca);
		System.out.println("Cloned Object :" + clonedA);
			

	}

}