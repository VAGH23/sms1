import java.util.Scanner;

public class EmployeeMain {

public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    EmployeeInterface empi = new EmployeeImplementation();
    int choice = 0;

    do {
    	System.out.println("Employee Management System\n"
                + "\n"
                + "1. Add Employee\n"
                + "2. Delete Employee\n"
                + "3. Update Employee\n"
                + "4. Display particular Employee\n"
                + "5. Display all Employees\n"
                + "6. No of Employees\n"
                + "7. Exit\n"
                + "\n");
    	
    	 System.out.println("Select your choice :"); 
    	 choice = sc.nextInt();
        switch (choice) {
            case 1: {
                System.out.println("Enter employee id : ");
                int id = sc.nextInt();
                System.out.println("Enter employee name : ");
                String name = sc.next();
                System.out.println("Enter employee email : ");
                String email = sc.next();
                System.out.println("Enter employee mobile no : ");
                long mobileno = sc.nextLong();
                System.out.println("Enter employee salary : ");
                double salary = sc.nextDouble();
                System.out.println("Enter employee bonus : ");
                double bonus = sc.nextDouble();

                Employee e1 = new Employee(id, name, email, mobileno, salary, bonus);

                int result = empi.add(e1);

                if (result > 0) {
                    System.out.println("Employee added successfully!!!!");
                } else {
                    System.out.println("Employee added unsuccessfully!!!!");
                }
                break;
            }
            case 2: {
                System.out.println("Enter employee id : ");
                int id = sc.nextInt();
                Employee e = empi.display(id);
                if (e == null) {
                    System.out.println("Given id does not exist");
                } else {
                    int result = empi.del(e);
                    if (result > 0) {
                        System.out.println("Employee deleted successfully!!!");
                    } else {
                        System.out.println("Employee deleted unsuccessfully!!!");
                    }
                }
                break;
            }
            case 3: {
                System.out.println("Enter employee id : ");
                int id = sc.nextInt();
                Employee e = empi.display(id);
                if (e == null) {
                    System.out.println("Given id does not exist");
                } else {
                    System.out.println("Enter employee name : ");
                    String name = sc.next();
                    System.out.println("Enter employee email : ");
                    String email = sc.next();
                    System.out.println("Enter employee mobile no : ");
                    long mob = sc.nextLong();
                    System.out.println("Enter employee salary : ");
                    double salary = sc.nextDouble();
                    System.out.println("Enter employee bonus : ");
                    double bonus = sc.nextDouble();

                    Employee e1 = new Employee(id, name, email, mob, salary, bonus);

                    int result = empi.update(e1);
                    if (result > 0) {
                        System.out.println("Employee updated successfully!!!");
                    } else {
                        System.out.println("Employee update unsuccessfully!!!");
                    }
                }
                break;
            }
            case 4: {
                System.out.println("Enter employee id : ");
                int id = sc.nextInt();
                Employee e = empi.display(id);
                if (e == null) {
                    System.out.println("Given id does not exist");
                } else {
                    e.display();
                }
                break;
            }
            case 5: {
                Employee emps[] = empi.display();
                for (int i = 0; i < Employee.totalNoOfEmployees; i++) {
                    emps[i].display();
                }
                break;
            }
            case 6: {
                System.out.println("Total number of employees : " + empi.totalNoOfEmployees());
                break;
            }
            case 7: {
                System.out.println("Thank you, BYE BYE");
                break;
            }
            default: {
                System.out.println("Invalid choice, please re-enter");
                break;
            }
        }

    } while (choice != 7);

}

}