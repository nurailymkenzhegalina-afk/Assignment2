import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        School school = new School("High School");

        System.out.print("Enter student name: ");
        String sName = sc.nextLine();

        System.out.print("Enter student ID: ");
        int sId = sc.nextInt();

        System.out.print("Enter student grade: ");
        int grade = sc.nextInt();
        sc.nextLine();

        school.addStudent(new Student(sName, sId, grade));

        System.out.print("Enter teacher name: ");
        String tName = sc.nextLine();

        System.out.print("Enter teacher ID: ");
        int tId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter subject: ");
        String subject = sc.nextLine();

        school.addTeacher(new Teacher(tName, tId, subject));

        System.out.println("\n--- STUDENTS ---");
        school.showStudents();

        System.out.println("\n--- TEACHERS ---");
        school.showTeachers();

        System.out.print("\nEnter student ID to search: ");
        int searchId = sc.nextInt();

        Student found = school.findStudentById(searchId);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Student not found");
        }

        System.out.println("\nStudents sorted by grade:");
        school.sortStudentsByGrade();
        school.showStudents();

        sc.close();
    }
}

