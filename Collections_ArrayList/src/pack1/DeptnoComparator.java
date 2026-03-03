package pack1;

import java.util.Comparator;

public class DeptnoComparator implements Comparator<Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
		if(o1.getDeptno() < o2.getDeptno()) {
			return -1;
		}
		else if (o1.getDeptno() > o2.getDeptno()) {
			return 1;
		}
		else {
			return 0;	
		}
		
	}
	
	

}
