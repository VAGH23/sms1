public class Employee {

private int empId;
private String empName;
private String empEmail;
private long empMobileNo;
private double empSalary;
private double empBonus;

public static int totalNoOfEmployees = 0;

public Employee(int empId, String empName, String empEmail, long empMobileNo, double empSalary, double empBonus) {
    this.empId = empId;
    this.empName = empName;
    this.empEmail = empEmail;
    this.empMobileNo = empMobileNo;
    this.empSalary = empSalary;
    this.empBonus = empBonus;
}

public int getEmpId() {
    return empId;
}

public String getEmpName() {
    return empName;
}

public String getEmpEmail() {
    return empEmail;
}

public long getEmpMobileNo() {
    return empMobileNo;
}

public double getEmpSalary() {
    return empSalary;
}

public double getEmpBonus() {
    return empBonus;
}

public void setEmpName(String empName) {
    this.empName = empName;
}

public void setEmpEmail(String empEmail) {
    this.empEmail = empEmail;
}

public void setEmpMobileNo(long empMobileNo) {
    this.empMobileNo = empMobileNo;
}

public void setEmpSalary(double empSalary) {
    this.empSalary = empSalary;
}

public void setEmpBonus(double empBonus) {
    this.empBonus = empBonus;
}

public void display() {
    System.out.println("Employee ID: " + empId);
    System.out.println("Name: " + empName);
    System.out.println("Email: " + empEmail);
    System.out.println("Mobile No: " + empMobileNo);
    System.out.println("Salary: " + empSalary);
    System.out.println("Bonus: " + empBonus);
    System.out.println("Total Compensation: " + (empSalary + empBonus));
}

public static void incTotalNoOfEmployees() {
    totalNoOfEmployees++;
}

public static void decTotalNoOfEmployees() {
    totalNoOfEmployees--;
}

}