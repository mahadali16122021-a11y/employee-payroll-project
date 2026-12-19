import java.util.*;

class Employee{
    int id;
    String name;
    String department;
    double salary;

    static Scanner sc = new Scanner(System.in);
    static Employee[] emp = new Employee[100];
    static int count = 0;
    static Stack<Employee> empStack = new Stack<>();

    // constructor
    Employee(int id,String name,String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // add new employee ///
    public static void addEmployees() {
        System.out.println("Number of employee to add = ");
        int x = sc.nextInt();

        if (count + x <= emp.length) {
            for(int i=0; i<x; i++) {

                System.out.println("\nEnter details for Employee " + (i + 1));

                System.out.println("Enter id = ");
                int id = sc.nextInt();

                System.out.println("Enter name = ");
                String name = sc.next();

                System.out.println("Enter department = ");
                String department = sc.next();

                System.out.println("Enter salary = ");
                double salary = sc.nextDouble();
                emp[count] = new Employee(id, name, department, salary);
                empStack.push(emp[count]);
                count++;
            }
        }
        else {
            System.out.println("Employee limit reached!");
        }
    }

    //search employee (linear search, works even if the array is not sorted)////

    public static void searchEmployee() {

        System.out.print("Enter Employee ID: ");
        int searchId = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (emp[i].id == searchId) {

                System.out.println("Employee Found!");
                emp[i].display();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Employee not found!");
        }
    }

    //update employee///

    public static void updateEmployee() {

        System.out.print("Enter employee ID to update = ");
        int searchId = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (searchId == emp[i].id) {

                System.out.println("Employee found!");

                System.out.println("1. Update Name");
                System.out.println("2. Update Department");
                System.out.println("3. Update Salary");

                System.out.print("Enter your choice = ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter new name = ");
                        emp[i].name = sc.next();
                        break;

                    case 2:
                        System.out.print("Enter new department = ");
                        emp[i].department = sc.next();
                        break;

                    case 3:
                        System.out.print("Enter new salary = ");
                        emp[i].salary = sc.nextDouble();
                        break;

                    default:
                        System.out.println("Invalid choice!");
                        return;
                }

                System.out.println("Employee updated successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Employee not found!");
        }
    }

    public static void deleteEmployee() {

        if (empStack.isEmpty()) {
            System.out.println("No employees to delete!");
            return;
        }

        // Remove the most recently added employee
        Employee deleted = empStack.pop();

        // Remove employee from array
        for (int i = 0; i < count; i++) {

            if (emp[i] == deleted) {

                for (int j = i; j < count - 1; j++) {
                    emp[j] = emp[j + 1];
                }

                emp[count - 1] = null;
                count--;

                break;
            }
        }

        System.out.println("Employee deleted successfully!");
        System.out.println("Deleted employee: " + deleted.name);
    }

    //Sorting by the employee ID//

    public static void sortEmployees() {

        if (count == 0) {
            System.out.println("No employees available!");
            return;
        }

        System.out.println("\n1. Ascending Order");
        System.out.println("2. Descending Order");

        System.out.print("Enter your choice = ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:

                // Ascending order
                for (int i = 0; i < count - 1; i++) {

                    for (int j = 0; j < count - i - 1; j++) {

                        if (emp[j].id > emp[j + 1].id) {

                            Employee temp = emp[j];
                            emp[j] = emp[j + 1];
                            emp[j + 1] = temp;
                        }
                    }
                }

                System.out.println("Employees sorted in ascending order!");
                break;

            case 2:

                // Descending order
                for (int i = 0; i < count - 1; i++) {

                    for (int j = 0; j < count - i - 1; j++) {

                        if (emp[j].id < emp[j + 1].id) {

                            Employee temp = emp[j];
                            emp[j] = emp[j + 1];
                            emp[j + 1] = temp;
                        }
                    }
                }

                System.out.println("Employees sorted in descending order!");
                break;

            default:
                System.out.println("Invalid choice!");
                return;
        }
    }

    // display ONE employee (instance method)
    public void display(){
        System.out.println("Employee id = " + id);
        System.out.println("Employee name = " + name);
        System.out.println("Employee department = " + department);
        System.out.println("Employee salary = " + salary);
        System.out.println("------------------------------");
        System.out.println();
    }

    // display ALL employees (static method)
    public static void displayAll() {

        if (count == 0) {
            System.out.println("No employees available!");
            return;
        }

        System.out.println("\n===== EMPLOYEE LIST =====");
        for (int i = 0; i < count; i++) {
            emp[i].display();
        }
    }
}   // <-- this is the ONLY closing brace for class Employee

/// Class for processing the payroll
class Payroll {

    static Employee[] payrollQueue = new Employee[100];

    static int front = 0;
    static int rear = -1;
    static int queueSize = 0;

    // Enqueue
    public static void enqueue(Employee e) {

        if (queueSize == payrollQueue.length) {
            System.out.println("Queue is full!");
            return;
        }

        rear = (rear + 1) % payrollQueue.length;

        payrollQueue[rear] = e;

        queueSize++;
    }

    // Dequeue
    public static Employee dequeue() {

        if (queueSize == 0) {
            return null;
        }

        Employee e = payrollQueue[front];

        payrollQueue[front] = null;

        front = (front + 1) % payrollQueue.length;

        queueSize--;

        return e;
    }

    // Calculate salary
    public static double calculateNetSalary(
            double salary, double bonus, double deduction) {

        return salary + bonus - deduction;
    }

    // Process payroll
    public static void processPayroll() {

        if (Employee.count == 0) {
            System.out.println("No employees available!");
            return;
        }

        // Add employees to queue
        for (int i = 0; i < Employee.count; i++) {
            enqueue(Employee.emp[i]);
        }

        System.out.println("\n===== PAYROLL PROCESSING =====");

        while (queueSize > 0) {

            Employee e = dequeue();

            System.out.println("\nEmployee ID = " + e.id);
            System.out.println("Employee Name = " + e.name);
            System.out.println("Basic Salary = " + e.salary);

            System.out.print("Enter Bonus = ");
            double bonus = Employee.sc.nextDouble();

            System.out.print("Enter Deduction = ");
            double deduction = Employee.sc.nextDouble();

            double netSalary = calculateNetSalary(
                    e.salary, bonus, deduction);

            System.out.println("Net Salary = " + netSalary);
            System.out.println("Payroll processed successfully!");
        }

        System.out.println("\nAll payrolls processed!");
    }
}

// main MUST be inside a class
public class Main {

    public static void main(String[] args) {

        Employee.emp[Employee.count] = new Employee(101, "M. Ahmad", "IT", 85000);
        Employee.empStack.push(Employee.emp[Employee.count++]);

        Employee.emp[Employee.count] = new Employee(102, "Hassan Saeed", "HR", 60000);
        Employee.empStack.push(Employee.emp[Employee.count++]);

        Employee.emp[Employee.count] = new Employee(103, "Bilal Zafar", "Finance", 95000);
        Employee.empStack.push(Employee.emp[Employee.count++]);

        Employee.emp[Employee.count] = new Employee(104, "Ayesha Malik", "Marketing", 70000);
        Employee.empStack.push(Employee.emp[Employee.count++]);

        Employee.emp[Employee.count] = new Employee(105, "Usman Tariq", "IT", 78000);
        Employee.empStack.push(Employee.emp[Employee.count++]);

        Employee.emp[Employee.count] = new Employee(106, "Raja Rehan Ali", "Sales", 55000);
        Employee.empStack.push(Employee.emp[Employee.count++]);

        Employee.emp[Employee.count] = new Employee(107, "Hamza tanveer", "Finance", 102000);
        Employee.empStack.push(Employee.emp[Employee.count++]);

        Employee.emp[Employee.count] = new Employee(108, "Zain mustafa", "HR", 64000);
        Employee.empStack.push(Employee.emp[Employee.count++]);

        Employee.emp[Employee.count] = new Employee(109, "Hamid dar", "Sales", 58000);
        Employee.empStack.push(Employee.emp[Employee.count++]);

        Employee.emp[Employee.count] = new Employee(110, "Ezzan Abbas", "Marketing", 72000);
        Employee.empStack.push(Employee.emp[Employee.count++]);

        // ---------- menu (repeats until 0) ----------
        int choice;

        do {
            System.out.println("\n===== EMPLOYEE PAYROLL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employees");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Last Added Employee");
            System.out.println("6. Sort Employees");
            System.out.println("7. Process Payroll");
            System.out.println("0. Exit");
            System.out.print("Enter your choice = ");

            choice = Employee.sc.nextInt();

            switch (choice) {
                case 1:
                    Employee.addEmployees(); break;
                case 2:
                    Employee.displayAll(); break;
                case 3:
                    Employee.searchEmployee(); break;
                case 4:
                    Employee.updateEmployee(); break;
                case 5:
                    Employee.deleteEmployee(); break;
                case 6:
                    Employee.sortEmployees(); break;
                case 7:
                    Payroll.processPayroll(); break;
                case 0:
                    System.out.println("Goodbye!"); break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}