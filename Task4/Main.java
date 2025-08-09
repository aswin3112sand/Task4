// Custom Exception for Age
class AgeNotWithinRangeException extends Exception {
    public AgeNotWithinRangeException(String message) {
        super(message);
    }
}

// Custom Exception for Name
class NameNotValidException extends Exception {
    public NameNotValidException(String message) {
        super(message);
    }
}

class Student {
    int rollNo;
    String name;
    int age;
    String course;

    // Parameterized Constructor
    public Student(int rollNo, String name, int age, String course)
            throws AgeNotWithinRangeException, NameNotValidException {

        // Age validation
        if (age < 15 || age > 21) {
            throw new AgeNotWithinRangeException("Age is not between 15 and 21.");
        }

        // Name validation (Only alphabets allowed)
        if (!name.matches("[a-zA-Z ]+")) {
            throw new NameNotValidException("Name contains numbers or special characters.");
        }

        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            // Valid Student
            Student s1 = new Student(101, "Karthik", 18, "B.Sc Computer Science");
            s1.display();

            // Invalid Age Example
            Student s2 = new Student(102, "Praveen", 25, "B.A History");

            // Invalid Name Example
            Student s3 = new Student(103, "R@mesh", 19, "B.Com");

        } catch (AgeNotWithinRangeException e) {
            System.out.println("Age Exception: " + e.getMessage());
        } catch (NameNotValidException e) {
            System.out.println("Name Exception: " + e.getMessage());
        }
    }
}
