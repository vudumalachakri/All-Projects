package pack1;

public class ClassA implements Cloneable {
	private int x;

	public ClassA(int x) {
		this.x = x;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	@Override 
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

}
