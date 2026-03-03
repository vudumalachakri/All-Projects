package pack2;

import pack1.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeRepository {
    List<Employee> employees = new ArrayList<>();

    public EmployeeRepository(){
        employees.add(new Employee(101,"simon",5000));
        employees.add(new Employee(102,"deva",7000));
        employees.add(new Employee(103,"robin",6000));
    }
    public Optional<Employee>getEmployeeById(int empno){
        for(Employee employee : employees){
            if(employee.getEmpno()==empno){
               return Optional.of(employee);
            }
        }
        return Optional.empty();

    }
}
