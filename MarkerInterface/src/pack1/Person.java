package pack1;

public class Person implements Cloneable {
	String name;
	public Person (String name) {
		this.name=name;
	}
	
	public object clone() throws clonenotsupportsException {
		return super.clone();
		
	}

}
