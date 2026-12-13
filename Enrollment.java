import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Enrollment links ONE Student to ONE Course and is the single source of
 * truth for that student's marks and grade in that course.
 *
 * UML:
 *   Enrollment --> Student        (association, 1)
 *   Enrollment --> Course         (association, 1)
 *   Enrollment <>-- Mark          (composition, 0..*)
 *   Mark       --> Assessment     (association, 1)
 *
 * Assumed methods in the other classes:
 *   Mark:       Mark(Assessment, double), double getMark(), Assessment getAssessment()
 *   Assessment: double getWeight()  (percentage, e.g. 40 for 40%), String getTitle()
 *   Student:    String getID()
 *   Course:     String getCode()
 *   InvalidMarkException: constructor taking a String message
 */
public class Enrollment {

    private final Student student;
    private final Course course;
    private final LocalDate enrollmentDate;
    private final ArrayList<Mark> marks;

    // ---------- Constructors ----------

    public Enrollment(Student student, Course course) {
        this(student, course, LocalDate.now());
    }

    public Enrollment(Student student, Course course, LocalDate enrollmentDate) {
        if (student == null || course == null) {
            throw new IllegalArgumentException("Student and course must not be null.");
        }
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate;
        this.marks = new ArrayList<>();
    }

    // ---------- Getters ----------

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public String getStudentID() {
        return student.getID();
    }

    public String getCourseCode() {
        return course.getCode();
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    /** Read-only view, so outside code cannot bypass addMark() validation. */
    public List<Mark> getMarks() {
        return Collections.unmodifiableList(marks);
    }

    // ---------- Recording marks (overloaded) ----------

    /** Adds a ready-made Mark. Replaces any existing mark for the same assessment. */
    public void addMark(Mark mark) throws InvalidMarkException {
        if (mark == null) {
            throw new InvalidMarkException("Mark must not be null.");
        }
        validate(mark.getMark());
        marks.removeIf(m -> m.getAssessment() == mark.getAssessment());
        marks.add(mark);
    }

    /** Overloaded: builds the Mark from an assessment and a score (0 to 100). */
    public void addMark(Assessment assessment, double score) throws InvalidMarkException {
        validate(score);
        addMark(new Mark(assessment, score));
    }

    private void validate(double score) throws InvalidMarkException {
        if (score < 0 || score > 100) {
            throw new InvalidMarkException("Mark must be between 0 and 100, got " + score);
        }
    }

    // ---------- Grade calculation ----------

    /**
     * Weighted final grade out of 100.
     * Each mark is a score out of 100, scaled by its assessment weight (percent).
     * Assessments with no mark yet contribute 0.
     */
    public double calculateGrade() {
        double total = 0;
        for (Mark m : marks) {
            total += m.getMark() / 100.0 * m.getAssessment().getWeight();
        }
        return total;
    }

    /** Same as calculateGrade(); matches the getGrade() in the diagram. */
    public double getGrade() {
        return calculateGrade();
    }

    // ---------- Withdrawal bonus ----------

    /** True if today is on or before enrollmentDate + allowedDays. */
    public boolean canWithdraw(int allowedDays) {
        return !LocalDate.now().isAfter(enrollmentDate.plusDays(allowedDays));
    }

    @Override
    public String toString() {
        return String.format("Enrollment[student=%s, course=%s, grade=%.2f]",
                getStudentID(), getCourseCode(), calculateGrade());
    }
}