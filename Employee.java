public class Employee {
    int id;
    String name;
    String address;
    double salary;

    // Constructor to initialize employee data
    Employee(int id, String name, String address, double salary) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.salary = salary;
    }

    // Method to print employee information
    void printInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }

    // Main method to test both parts (Emp1–Emp4)
    public static void main(String[] args) {
        // Part 1: Create multiple objects (Emp1 and Emp2) in the same class
        Employee Emp1 = new Employee(1, "Rana", "Alexandria", 8000);
        Employee Emp2 = new Employee(2, "Sara", "Cairo", 9000);

        System.out.println("---- Employees from Employee class ----");
        Emp1.printInfo();
        Emp2.printInfo();

        // Part 2: Create multiple objects (Emp3 and Emp4) in another class (simulated here)
        System.out.println("---- Employees from TestEmployee class ----");
        TestEmployee.createAndPrintEmployees();
    }
}

// Another class in the same file (no need for a separate file)
class TestEmployee {
    // Static method to simulate creating Emp3 and Emp4 in another class
    public static void createAndPrintEmployees() {
        Employee Emp3 = new Employee(3, "Ali", "Giza", 7000);
        Employee Emp4 = new Employee(4, "Omar", "Borg El Arab", 8500);

        Emp3.printInfo();
        Emp4.printInfo();
    }
}
