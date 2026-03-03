package pack3;

import pack2.ClassB;

public class ClassA implements Cloneable{
	private int x;
	private int y;
	private ClassB classb;
	
	public ClassA(int x,int y) {
		this.x = x;
		this.y = y;
		classb = new ClassB(100,200);
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public ClassB getClassb() {
		return classb;
	}

	public void setClassb(ClassB classb) {
		this.classb = classb;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		ClassB clonedB =(ClassB) classb.clone();
		ClassA clonedA = (ClassA) super.clone();
		clonedA.setClassb(clonedB);
		return clonedA;
	}

	@Override
	public String toString() {
		return "ClassA [x=" + x + ", y=" + y + ", classb=" + classb + "]";
	}
	

}
