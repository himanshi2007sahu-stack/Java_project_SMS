// STEP 1: Import Scanner
import java.util.Scanner;

// STEP 2: Base Class (Person)
class Person {
    String name;
    int age;

    // Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to show role
    void showRole() {
        System.out.println("👤 Role: Person");
    }

    
    // Method to display info
    void displayInfo() {
        System.out.println("Name: " + name + " | Age: " + age);
    }
}

// STEP 3: Teacher Class
class Teacher extends Person {
    String subject;
    double salary;

    Teacher(String name, int age, String subject, double salary) {
        super(name, age);
        this.subject = subject;
        this.salary = salary;
    }

    @Override
    void showRole() {
        System.out.println("👨‍🏫 Role: Teacher");
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Subject: " + subject + " | Salary: ₹" + salary);
    }
}

// STEP 4: Student Class
class Student extends Person {
    int rollNo;
    String course;

    Student(String name, int age, int rollNo, String course) {
        super(name, age);
        this.rollNo = rollNo;
        this.course = course;
    }

    @Override
    void showRole() {
        System.out.println("🎓 Role: Student");
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Roll No: " + rollNo + " | Course: " + course);
    }
}

// STEP 5: Main Class
public class SchoolManagement {
    public static void main(String[] args) {

        // STEP 6: Scanner for user input
        Scanner sc = new Scanner(System.in);

        System.out.println("=======================================");
        System.out.println("   📚 SCHOOL ADMINISTRATION SYSTEM");
        System.out.println("=======================================\n");

        // STEP 7: Teacher Input
        System.out.println("Enter Teacher Details:");
        System.out.print("Name: ");
        String tName = sc.nextLine();

        System.out.print("Age: ");
        int tAge = sc.nextInt();
        sc.nextLine(); // buffer clear

        System.out.print("Subject: ");
        String subject = sc.nextLine();

        System.out.print("Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        // STEP 8: Student Input
        System.out.println("\nEnter Student Details:");
        System.out.print("Name: ");
        String sName = sc.nextLine();

        System.out.print("Age: ");
        int sAge = sc.nextInt();

        System.out.print("Roll No: ");
        int rollNo = sc.nextInt();
        sc.nextLine(); // buffer clear

        System.out.print("Course: ");
        String course = sc.nextLine();

        // STEP 9: Create Objects using Polymorphism
        Person[] people = new Person[2];
        people[0] = new Teacher(tName, tAge, subject, salary);
        people[1] = new Student(sName, sAge, rollNo, course);

        // STEP 10: Display Output
        System.out.println("\n========== DETAILS ==========\n");

        for (Person p : people) {
            System.out.println("-----------------------------------");
            p.showRole();       // Runtime polymorphism
            p.displayInfo();    // Dynamic method call
            System.out.println("-----------------------------------\n");
        }

        System.out.println("✅ System Execution Completed Successfully!");

        // STEP 11: Close Scanner
        sc.close();
    }
}