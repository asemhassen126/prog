import java.util.HashMap;
import java.util.Map;

public class Course {
    private String courseCode;
    private String title;
    private int courseCreditHours;
    private Map<Student, Double> enrolledStudents;
    private String courseInstructor;

    public Course(String courseCode, String title, int courseCreditHours, String courseInstructor) {
        this.courseCode = courseCode;
        this.title = title;
        this.courseCreditHours = courseCreditHours;
        this.courseInstructor = courseInstructor;
        this.enrolledStudents = new HashMap<>();
    }

    public void setTitle(Person person, String title) {
        if (person == null || person.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can change the course title.");
            return;
        }
        this.title = title;
    }

    public void setCourseCreditHours(Person person, int courseCreditHours) {
        if (person == null || person.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can change credit hours.");
            return;
        }
        this.courseCreditHours = courseCreditHours;
    }

    public void setInstructor(Person person, String instructor) {
        if (person == null || person.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can assign an instructor.");
            return;
        }
        this.courseInstructor = instructor;
    }

    public void addStudents(Person person, Student student, double grade) {
        if (person == null || person.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can add students.");
            return;
        }
        enrolledStudents.put(student, grade);
    }

    public void removeStudent(Person person, Student student) {
        if (person == null || person.getRole() != Role.ADMINISTRATOR) {
            System.out.println("Only an administrator can remove students.");
            return;
        }
        enrolledStudents.remove(student);
    }

    public void courseGrade(Person person, Student student, double grade) {
        if (person == null || person.getRole() != Role.INSTRUCTOR) {
            System.out.println("Only an instructor can set grades.");
            return;
        }
        enrolledStudents.put(student, grade);
    }

    public String getCode() {
        return courseCode;
    }

    public String getTitle() {
        return title;
    }

    public int getCourseCreditHours() {
        return courseCreditHours;
    }

    public Map<Student, Double> getEnrolledStudents() {
        return enrolledStudents;
    }

    public String getInstructor() {
        return courseInstructor;
    }
}