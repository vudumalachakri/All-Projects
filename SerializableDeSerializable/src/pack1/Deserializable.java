package pack1;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Deserializable {

	public static void main(String[] args) throws Exception{
		FileInputStream fis = new FileInputStream("employee.ser");
		ObjectInputStream ois = new ObjectInputStream(fis);
		//Employee emp = (Employee) ois.readObject();
		Object obj = ois.readObject();
		Employee emp = (Employee) obj;
		ois.close();
		fis.close();
		System.out.println(emp);


	}

}
