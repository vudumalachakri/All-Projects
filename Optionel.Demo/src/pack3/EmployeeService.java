package pack3;

import pack1.Employee;
import pack2.EmployeeRepository;

import java.util.Optional;

public class EmployeeService {
    EmployeeRepository repo= new EmployeeRepository();
    public void displayEmployee(int empno){
        Optional<Employee> opt = repo.getEmployeeById(empno);
        if(opt.isPresent()){
            Employee emp = opt.get();
            System.out.println(emp);
        }
        else {
            System.out.println("No Such Element exist");
        }
    }

}
