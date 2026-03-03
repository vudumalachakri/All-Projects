package pack3;

import pack1.Employee;
import pack2.EmployeeService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
                EmployeeService empService = new EmployeeService();
/*
                List<Employee> employees=empService.getEmployeeSalgreaterthansal(5000);
                employees.forEach(System.out::println);

 */
/*
                List<String> employeesnames=empService.getEmployeesNames();
                employeesnames.forEach(System.out::println);

 */

        List<Employee> femaleEmployees=empService.getFemaleEmployees();
        femaleEmployees.forEach(System.out::println);



            }
        }


