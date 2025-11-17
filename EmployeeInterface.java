public interface EmployeeInterface {

Employee employees[] = new Employee[10];

public int add(Employee e);

public int del(Employee e);

public int update(Employee e);

public Employee display(int id);

public Employee[] display();

public int totalNoOfEmployees();

}