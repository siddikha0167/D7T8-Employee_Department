import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        int choice;

        do {

            System.out.println("\n===== EMPLOYEE DEPARTMENT MANAGEMENT =====");

            System.out.println("1. Add Department");
            System.out.println("2. Add Developer");
            System.out.println("3. Add Tester");
            System.out.println("4. Add Manager");
            System.out.println("5. Display Employees Department-wise");
            System.out.println("6. Search Employee");
            System.out.println("7. Display Employee and Department Names");
            System.out.println("8. Calculate Employee Bonuses");
            System.out.println("9. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Department ID: ");
                    int did = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Department Name: ");
                    String dname = sc.nextLine();

                    Department d = new Department(did, dname);

                    dao.addDepartment(d);
                    break;

                case 2:
                case 3:
                case 4:

                    System.out.print("Enter Employee ID: ");
                    int eid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String ename = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    System.out.print("Enter Department ID: ");
                    int departmentId = sc.nextInt();

                    Department department =
                        dao.getDepartmentById(departmentId);

                    if (department == null) {
                        System.out.println("Department Not Found!");
                        break;
                    }

                    Employee emp = null;

                    if (choice == 2) {
                        emp = new Developer(
                            eid, ename, salary, department
                        );
                    } else if (choice == 3) {
                        emp = new Tester(
                            eid, ename, salary, department
                        );
                    } else if (choice == 4) {
                        emp = new Manager(
                            eid, ename, salary, department
                        );
                    }

                    dao.addEmployee(emp);
                    break;

                case 5:

                    dao.displayEmployeesDepartmentWise();
                    break;

                case 6:

                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    dao.searchEmployee(searchId);
                    break;

                case 7:

                    dao.displayEmployeeDepartments();
                    break;

                case 8:

                    dao.displayBonuses();
                    break;

                case 9:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}