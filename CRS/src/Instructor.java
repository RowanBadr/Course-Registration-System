import java.util.ArrayList;
import java.util.List;
public class Instructor extends User{
    private List<Course> assignedCourses;
    public Instructor(String username, String password) {
        super(username, password);
        this.assignedCourses = new ArrayList<>();
    }
    public List<Course> getAssignedCourses() {
        return new ArrayList<>(assignedCourses); // Return a copy to prevent external modification
    }
    public void addAssignedCourse(Course course) {
        assignedCourses.add(course);
    }
    public void removeAssignedCourse(Course course) {
        assignedCourses.remove(course);
    }
    public void viewCourseDetails(Course course) {
        System.out.println("Viewing details for course: " + course.getCourseName());
        System.out.println(course.toString());
    }
    public void editCourseDetails(Course course, String newName, String newDescription, String
            newStartDate, String newEndDate) {
        System.out.println("Editing details for course: " + course.getCourseName());
        course.editCourseDetails(newName, newDescription, newStartDate, newEndDate);
        System.out.println("Course details updated.");
    }
    public List<Student> getEnrolledStudents(Course course) {
        System.out.println("Retrieving enrolled students for course: " + course.getCourseName());
        return course.getEnrolledStudents();
    }
    public void enrollStudent(Course course, Student student) {
        System.out.println("Enrolling student " + student.getUsername() + " in course: " +
                course.getCourseName());
        if (course.isAvailable() && course.meetsPrerequisites(student)) {
            course.enrollStudent(student);
            System.out.println("Student enrolled successfully!");
        } else {
            System.out.println("Enrollment failed. Check prerequisites or course availability.");
        }
    }
    public void dropStudent(Course course, Student student) {
        System.out.println("Dropping student " + student.getUsername() + " from course: " +
                course.getCourseName());
        course.dropStudent(student);
        System.out.println("Student dropped successfully.");
    }
    public void addGrade(Student student, Course course, Grade grade) {
        System.out.println("Adding grade for student " + student.getUsername() + " in course: " +
                course.getCourseName());
        course.addGrade(student, grade);
        System.out.println("Grade added successfully.");
    }
    public void viewTeachingSchedule() {
        System.out.println("Viewing teaching schedule for instructor: " + getUsername());
        for (Course course : assignedCourses) {
            System.out.println(course.getCourseName() + " - " + course.getSchedule());
        }
    }
    public void sendAnnouncementToCourse(Course course, String announcement) {
        System.out.println("Sending announcement to enrolled students in course: " +
                course.getCourseName());
        for (Student student : course.getEnrolledStudents()) {
            System.out.println("Announcement sent to " + student.getUsername() + ": " + announcement);
        }
    }
}
