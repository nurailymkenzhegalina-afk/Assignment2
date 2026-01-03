import java.util.ArrayList;
import java.util.Comparator;

public class School {
    private String schoolName;
    private ArrayList<Student> students;
    private ArrayList<Teacher> teachers;

    public School(String schoolName) {
        this.schoolName = schoolName;
        students = new ArrayList<>();
        teachers = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public void showStudents() {
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void showTeachers() {
        for (Teacher t : teachers) {
            System.out.println(t);
        }
    }

    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public void sortStudentsByGrade() {
        students.sort(Comparator.comparingInt(Student::getGrade));
    }
}

