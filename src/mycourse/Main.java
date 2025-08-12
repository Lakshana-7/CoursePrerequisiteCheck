package mycourse;
import java.util.List;
class Course {
    String courseName;
    List<String> prerequisites;
    Course(String courseName, List<String> prerequisites) {
        this.courseName = courseName;
        this.prerequisites = prerequisites;
    }
    boolean checkPrerequisites(Student student) {
        for (String prereq : prerequisites) {
            if (!student.completedCourses.contains(prereq)) {
                return false;
            }
        }
        return true;
    }
}

class Student {
    String studentName;
    List<String> completedCourses;
    Student(String studentName, List<String> completedCourses) {
        this.studentName = studentName;
        this.completedCourses = completedCourses;
    }
}
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Alex", List.of("Math 101", "Physics 101"));
        Course c1 = new Course("Physics 102", List.of("Physics 101", "Math 101"));
        if (c1.checkPrerequisites(s1)) {
          System.out.println("Eligible for registration.");
        } else {
        System.out.println("Missing prerequisites.");
        }
    }
}