import java.util.HashMap;
import java.util.Scanner;

public class StudentGrades {
    private HashMap<String, Integer> gradesMap = new HashMap<>();

    // Method to add student
    public void addStudent(String name, int grade) {
        gradesMap.put(name, grade);
        System.out.println("Added: " + name + " with grade " + grade);
    }

    // Method to remove student
    public void removeStudent(String name) {
        if (gradesMap.containsKey(name)) {
            gradesMap.remove(name);
            System.out.println("Removed: " + name);
        } else {
            System.out.println("Student not found.");
        }
    }

    // Method to display student grade
    public void displayGrade(String name) {
        if (gradesMap.containsKey(name)) {
            System.out.println(name + "'s grade: " + gradesMap.get(name));
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void main(String[] args) {
        StudentGrades sg = new StudentGrades();
        Scanner sc = new Scanner(System.in);

        // Adding initial students
        sg.addStudent("Arun", 85);
        sg.addStudent("Kumar", 92);
        sg.addStudent("Priya", 78);

        // Display grade
        System.out.print("Enter student name to view grade: ");
        String searchName = sc.nextLine();
        sg.displayGrade(searchName);

        // Remove student
        System.out.print("Enter student name to remove: ");
        String removeName = sc.nextLine();
        sg.removeStudent(removeName);

        // Display all students after removal
        System.out.println("Final Student List: " + sg.gradesMap);

        sc.close();
    }
}
