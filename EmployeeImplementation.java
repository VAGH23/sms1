public class EmployeeImplementation implements EmployeeInterface {

@Override
public int add(Employee e) {
    employees[Employee.totalNoOfEmployees] = e;
    Employee.incTotalNoOfEmployees();
    return 1;
}

@Override
public int del(Employee e) {
    for (int i = 0; i < Employee.totalNoOfEmployees; i++) {
        if (e.getEmpId() == employees[i].getEmpId()) {
            for (int j = i; j < Employee.totalNoOfEmployees - 1; j++) {
                employees[j] = employees[j + 1];
            }
            employees[Employee.totalNoOfEmployees - 1] = null;
            Employee.decTotalNoOfEmployees();
            return 1;
        }
    }
    return 0;
}

@Override
public int update(Employee e) {
    for (int i = 0; i < Employee.totalNoOfEmployees; i++) {
        if (e.getEmpId() == employees[i].getEmpId()) {
            employees[i] = e;
            return 1;
        }
    }
    return 0;
}

@Override
public Employee display(int id) {
    for (int i = 0; i < Employee.totalNoOfEmployees; i++) {
        if (id == employees[i].getEmpId()) {
            return employees[i];
        }
    }
    return null;
}

@Override
public Employee[] display() {
    return employees;
}

@Override
public int totalNoOfEmployees() {
    return Employee.totalNoOfEmployees;
}

}