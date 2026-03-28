// Mini Project - Student Management System
// Name: [Your Name]
// Sem: 2, Section: A

class Person {
    String name;
    int age;

    // Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Inheritance - Student extends Person
class Student extends Person {
    int rollNo;
    double marks;

    Student(String name, int age, int rollNo, double marks) {
        super(name, age); // calling parent constructor
        this.rollNo = rollNo;
        this.marks = marks;
    }

    // Method overriding
    @Override
    void display() {
        super.display();
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks + "%");
        System.out.println("Grade: " + getGrade());
    }

    // Method overloading
    double getPercentage() {
        return marks;
    }

    double getPercentage(double obtained, double total) {
        return (obtained / total) * 100;
    }

    String getGrade() {
        if (marks >= 90)
            return "O - Outstanding";
        else if (marks >= 75)
            return "A - Excellent";
        else if (marks >= 60)
            return "B - Good";
        else if (marks >= 40)
            return "C - Pass";
        else
            return "F - Fail";
    }
}

public class StudentSystem {
    public static void main(String[] args) {

        System.out.println("=== Student Management System ===\n");

        Student s1 = new Student("Arjun", 19, 101, 88.5);
        Student s2 = new Student("Priya", 20, 102, 45.0);
        Student s3 = new Student("Rahul", 19, 103, 72.0);

        System.out.println("-- Student 1 --");
        s1.display();

        System.out.println("\n-- Student 2 --");
        s2.display();

        System.out.println("\n-- Student 3 --");
        s3.display();

        // Method overloading demo
        System.out.println("\n-- Overloading Demo --");
        System.out.println("Marks directly: " + s1.getPercentage() + "%");
        System.out.println("From 80/100: " + s1.getPercentage(80, 100) + "%");

        System.out.println("\n=== End ===");
    }
}