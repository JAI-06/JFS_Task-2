//1.1) Create a class Person with properties (name and age) with following features.
public class Person {
    //properties
    String name;
    int age;
    // Default constructor (sets default age = 18)
    Person() {
        this.name = "Unknown";
        this.age = 18;
    }

    // Parameterized constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    // Method to display person details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        // Using default constructor
        Person p1 = new Person();
        p1.display();

        System.out.println();

        // Using parameterized constructor
        Person p2 = new Person("Jai", 25);
        p2.display();
    }
}
