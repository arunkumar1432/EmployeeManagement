import org.w3c.dom.ls.LSOutput;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class EmployeeManagement {

    static EmployeeDAO dao = new EmployeeDAO();

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int choice = 0;

        while (choice != 6) {
            System.out.println("===== EMPLOYEE MANAGEMENT SYSTEM =====\n"
                    + "\n" + "1. Add Employee\n" + "2. View All Employees\n" +
                    "3. Search Employee\n" + "4. Update Salary\n" +
                    "5. Delete Employee\n" + "6. Exit\n" +
                    "\n" + "Enter your choice:");

            choice = in.nextInt();

            switch (choice) {
                case 1:
                    addEmployee(in);
                    break;
                case 2:
                    disEmployee();
                    break;
                case 3:
                    searchByEmployeeId(in);
                    break;
                case 4:
                    updateEmployee(in);
                    break;
                case 5:
                    deleteEmployee(in);
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }

    }

    static void addEmployee(Scanner in) {

        System.out.print("Enter employee ID: ");
        int id = in.nextInt();

        in.nextLine(); // Consume leftover newline

        System.out.print("Enter employee name: ");
        String name = in.nextLine();

        System.out.print("Enter salary: ");
        double salary = in.nextDouble();

        if(id > 0 && !name.isBlank() && salary > 0){
            boolean result = dao.addEmployee(new Employee(id, name, salary));

            if (result) {
                System.out.println("Employee added successfully!");
            } else {
                System.out.println("Employee was not added!");
            }
        }
        else{
            System.out.println("Invalid input");
        }
    }

    static void disEmployee() {

        List<Employee> employees = dao.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("no employees found");
        } else {
            for (Employee rs : employees) {
                System.out.println("ID: " + rs.getId());
                System.out.println("Name: " + rs.getName());
                System.out.println("Salary: " + rs.getSalary());
                System.out.println("----------------");
            }
        }
    }

    static void searchByEmployeeId(Scanner in) {

        System.out.print("Enter employee ID: ");
        int id = in.nextInt();

        Employee employee = dao.getEmployeeById(id);

        if (employee != null) {
            System.out.println("ID: " + employee.getId());
            System.out.println("Name: " + employee.getName());
            System.out.println("Salary: " + employee.getSalary());
        } else {
            System.out.println("Employee not found!");
        }
    }

    static void updateEmployee(Scanner in) {

        System.out.print("Enter employee ID: ");
        int id = in.nextInt();

        System.out.print("Enter salary to update: ");
        double salary = in.nextDouble();

        boolean result = dao.updateSalary(id, salary);

        if (result) {
            System.out.println("Salary updated successfully!");
        } else {
            System.out.println("Employee not found!");
        }

    }

    static void deleteEmployee(Scanner in) {
        System.out.print("Enter employee ID: ");
        int id = in.nextInt();

        boolean result = dao.deleteEmployee(id);
        if (result) {
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }


    }
}
