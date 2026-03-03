package pack2;

import pack1.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class EmployeeService {
    public static List<Employee> getEmployees(){
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101,"simon","male",5000,10));
        employees.add(new Employee(102,"sruthi","female",3000,20));
        employees.add(new Employee(103,"Deva","male",6000,30));
        employees.add(new Employee(104,"Robin","male",4500,40));
        employees.add(new Employee(105,"Amrutha","female",3900,10));
        employees.add(new Employee(106,"Devaki","female",7000,70));
        employees.add(new Employee(107,"Arjun","male",8000,20));
        employees.add(new Employee(108,"Sheelavathi","female",6000,30));
        employees.add(new Employee(109,"Samara","male",5000,30));
        employees.add(new Employee(110,"Bharathi","female",5500,20));
        return employees;
    }
/*
    public List<Employee> getEmployeeSalgreaterthansal(double salary){

        Stream<Employee> empStream=getEmployees().stream();
        Stream<Employee>filteredStream=empStream.filter((e)->e.getSalary()>salary);
        List<Employee> filteredEmployees=filteredStream.toList();
        return filteredEmployees;


        return getEmployees()
                .stream()
                .filter(e-> e.getSalary()>salary)
                .toList();
                */

/*
        public List<String> getEmployeesNames(){
            return getEmployees()
                    .stream()
                    .map(Employee::getEname)
                    .toList();

 */

    public List<Employee> getFemaleEmployees(){
        return getEmployees()
                .stream()
                .filter(e-> e.getGender().equalsIgnoreCase("FEMALE"))
                .toList();




        }
    }

