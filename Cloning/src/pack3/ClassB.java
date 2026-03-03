package pack3;

public class ClassB implements Cloneable{
	private int a;
	private int b;
	
	public ClassB (int a,int b) {
		this.a= a;
		this.b = b;
	}

	public int getA() {
		return a;
	}

	public void setA(int a) {
		this.a = a;
	}

	public int getB() {
		return b;
	}

	public void setB(int b) {
		this.b = b;
	}

	@Override
	public String toString() {
		return "ClassB [a=" + a + ", b=" + b + "]";
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		
		return(ClassB) super.clone();
	}
	
	

}
