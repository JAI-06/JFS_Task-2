//1.4) Define a base class Person with attributes name and age. Create a subclass Employee that inherits from Person and adds attributes like employeeID and salary.
public class Person1 {
    String name;
    int age;

    // Constructor
    public Person1(String name, int age) {
        this.name = name;
        this.age = age;
    }
    // Method to display Person details
    public void displayPersonDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
// Subclass
class Employee extends Person1 {
    int employeeID;
    double salary;

    // Constructor using super() to call Person constructor
    public Employee(String name, int age, int employeeID, double salary) {
        super(name, age); // initialize name and age of Person
        this.employeeID = employeeID;
        this.salary = salary;
    }

    // Method to display Employee details
    public void displayEmployeeDetails() {
        displayPersonDetails(); // call base class method
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        // Create Employee object
        Employee emp = new Employee("Jai", 28, 1001, 55000.0);
        emp.displayEmployeeDetails();
    }
}