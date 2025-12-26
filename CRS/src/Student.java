import java.util.ArrayList;
import java.util.List;
public class Student extends User {
    private List<Course> enrolledCourses;
    public Student(String username, String password) {
        super(username, password);
        this.enrolledCourses = new ArrayList<>();
    }
    public List<Course> getEnrolledCourses() {
        return new ArrayList<>(enrolledCourses); // Return a copy to prevent external modification
    }
    public void enrollCourse(Course course) {
        if (validateEnrollment(course)) {
            System.out.println("Enrolling in course: " + course.getName());
            enrolledCourses.add(course);
            System.out.println("Enrollment successful!");
        } else {
            System.out.println("Enrollment failed. Check prerequisites or course availability.");
        }
    }
    public void dropCourse(Course course) {
        System.out.println("Dropping course: " + course.getName());
        enrolledCourses.remove(course);
        System.out.println("Course dropped successfully.");
    }
    public Course getCourseDetails(int courseId) {
        System.out.println("Retrieving details for course with ID: " + courseId);
        // Assume there is a method to retrieve course details
        return Course.getCourseById(courseId);
    }
    public List<Grade> getGradesForCourse(Course course) {
        System.out.println("Retrieving grades for course: " + course.getName());
        // Assume there is a method to retrieve grades
        return Grade.getGradesForCourse(course);
    }
    public void viewSchedule() {
        System.out.println("Viewing schedule for student: " + getUsername());
        for (Course course : enrolledCourses) {
            System.out.println(course.getName() + " - " + course.getStartDate() + " to " +
                    course.getEndDate());
        }
    }
    public void calculateGPA() {
        System.out.println("Calculating GPA for student: " + getUsername());
        double totalGradePoints = 0;
        int totalCredits = 0;
        for (Course course : enrolledCourses) {
            List<Grade> grades = getGradesForCourse(course);
            for (Grade grade : grades) {
                totalGradePoints += grade.getGradePoints();
                totalCredits += course.getCredits();
            }
        }
        double gpa = totalCredits > 0 ? totalGradePoints / totalCredits : 0.0;
        System.out.println("GPA: " + gpa);
    }
    public boolean isEnrolledInCourse(Course course) {
        return enrolledCourses.contains(course);
    }
    private boolean validateEnrollment(Course course) {
        return course.isAvailable() && meetPrerequisites(course);
    }
    private boolean meetPrerequisites(Course course) {
        List<Course> prerequisites = new ArrayList<>(course.getPrerequisites());
        prerequisites.retainAll(enrolledCourses); // Intersection of prerequisites and enrolled courses
        if (prerequisites.size() < course.getPrerequisites().size()) {
            System.out.println("Prerequisites not met for course: " + course.getName());
            return false;
        }
        return true;
    }
}


