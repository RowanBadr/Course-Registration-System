import java.time.LocalDate;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Course {
    private int id;
    private String name;
    private Instructor instructor;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private Set<Course> prerequisites = new HashSet<>();
    private Set<Student> enrolledStudents = new HashSet<>();
    public Course(int id, String name, Instructor instructor, String description, LocalDate startDate,
                  LocalDate endDate) {
        if (id <= 0) {
            throw new IllegalArgumentException("Course ID must be positive.");
        }
        this.id = id;
        this.name = name;
        this.instructor = instructor;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Instructor getInstructor() {
        return instructor;
    }
    public String getDescription() {
        return description;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }
    public void addPrerequisite(Course prerequisite) {
        prerequisites.add(prerequisite);
    }
    public Set<Course> getPrerequisites() {
        return Collections.unmodifiableSet(prerequisites);
    }
    public boolean isAvailable() {
        return enrolledStudents.size() < 20;
    }
    public int calculateDurationInDays() {
        return (int) startDate.until(endDate).getDays();
    }
    public void enrollStudent(Student student) {
        if (isAvailable() && meetPrerequisites(student)) {
            enrolledStudents.add(student);
            System.out.println("Student " + student.getUsername() + " enrolled in course " + name);
        } else {
            System.out.println("Enrollment failed for student " + student.getUsername() + " in course " +
                    name);
        }
    }
    public void unenrollStudent(Student student) {
        enrolledStudents.remove(student);
        System.out.println("Student " + student.getUsername() + " unenrolled from course " + name);
    }
    public Set<Student> getEnrolledStudents() {
        return Collections.unmodifiableSet(enrolledStudents);
    }
    private boolean meetPrerequisites(Student student) {
        Set<Course> studentCourses = student.getEnrolledCourses();
        return studentCourses.containsAll(prerequisites);
    }
}
