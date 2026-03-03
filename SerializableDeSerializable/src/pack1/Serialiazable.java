package pack1;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Serialiazable {

	public static void main(String[] args) throws Exception{
		Employee emp = new Employee();
		emp.setEmpno(1786);
		emp.setEname("Rock");
		emp.setSal(6000);
		emp.setEmpno(5566);
		emp.setEname("Roman");
		emp.setSal(4000);
		
		FileOutputStream fos = new FileOutputStream("employee.ser");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(emp);
		oos.close();
		fos.close();
		System.out.println("seriliazation is completed");
		
		
	}

}
