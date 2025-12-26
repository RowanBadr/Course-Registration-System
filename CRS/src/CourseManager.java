import java.util.ArrayList;
import java.util.List;
public class CourseManager {
    private List<Course> availableCourses = new ArrayList<>();
    private List<Course> registeredCourses = new ArrayList<>();
    private List<Student> students = new ArrayList<>();
    private List<Instructor> instructors = new ArrayList<>();
    public CourseManager(List<Course> availableCourses, List<Student> students, List<Instructor>
            instructors) {
        this.availableCourses = availableCourses;
        this.students = students;
        this.instructors = instructors;
    }
    public void initializeSampleData() {
        // Initialize sample data (replace this with actual data or database connection)
        availableCourses.add(new Course(1, "Course A", "Instructor A", "Description A", "2024-01-01",
                "2024-01-30"));
        availableCourses.add(new Course(2, "Course B", "Instructor B", "Description B", "2024-02-01",
                "2024-02-28"));
    }
    public List<Course> getAvailableCourses() {
        return availableCourses;
    }
    public List<Course> getRegisteredCourses() {
        return registeredCourses;
    }
    public Course getCourseById(int courseId) {
        return availableCourses.stream().filter(course -> course.getId() == courseId).findFirst().orElse(null);
    }
    public void registerCourse(int courseId) {
        Course course = getCourseById(courseId);
        if (course != null && !registeredCourses.contains(course)) {
            registeredCourses.add(course);
            System.out.println("Course added successfully!");
        } else {
            System.out.println("Course not found or already registered.");
        }
    }
    public void dropCourse(int courseId) {
        registeredCourses.removeIf(course -> course.getId() == courseId);
        System.out.println("Course dropped successfully!");
    }
    public List<Student> getStudents() {
        return students;
    }
    public List<Instructor> getInstructors() {
        return instructors;
    }
}


