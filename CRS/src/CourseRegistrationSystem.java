import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class CourseRegistrationSystem {
    private static CourseManager courseManager;
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        initializeSystem();
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character
            switch (choice) {
                case 1:
                    viewAvailableCourses();
                    break;
                case 2:
                    registerCourse();
                    break;
                case 3:
                    dropCourse();
                    break;
                case 4:
                    viewRegisteredCourses();
                    break;
                case 5:
                    checkCoursePrerequisites();
                    break;
                case 6:
                    assignInstructors();
                    break;
                case 7:
                    modifyCourseOfferings();
                    break;
                case 8:
                    System.out.println("Exiting the program. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    private static void initializeSystem() {
        List<Course> availableCourses = new ArrayList<>();
        availableCourses.add(new Course(1, "Course A", "Instructor A", "Description A", "2024-01-01",
                "2024-01-30"));
        availableCourses.add(new Course(2, "Course B", "Instructor B", "Description B", "2024-02-01",
                "2024-02-28"));
        List<Student> students = new ArrayList<>();
        List<Instructor> instructors = new ArrayList<>();
        courseManager = new CourseManager(availableCourses, students, instructors);
    }
    private static void displayMenu() {
        System.out.println("Course Registration System");
        System.out.println("1. View Available Courses");
        System.out.println("2. Register for a Course");
        System.out.println("3. Drop a Course");
        System.out.println("4. View Registered Courses");
        System.out.println("5. Check Course Prerequisites");
        System.out.println("6. Assign Instructors to Courses");
        System.out.println("7. Modify Course Offerings");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }
    private static void viewAvailableCourses() {
        List<Course> availableCourses = courseManager.getAvailableCourses();
        System.out.println("Available Courses:");
        for (Course course : availableCourses) {
            System.out.println(course.getId() + ". " + course.getName() + " - " + course.getInstructor());
        }
    }
    private static void registerCourse() {
        System.out.print("Enter the ID of the course you want to register for: ");
        int courseId = scanner.nextInt();
        Course selectedCourse = courseManager.getCourseById(courseId);
        if (selectedCourse != null) {
            courseManager.registerCourse(courseId);
        } else {
            System.out.println("Invalid course ID");
        }
    }
    private static void dropCourse() {
        System.out.print("Enter the ID of the course you want to drop: ");
        int courseId = scanner.nextInt();
        courseManager.dropCourse(courseId);
    }
    private static void viewRegisteredCourses() {
        List<Course> registeredCourses = courseManager.getRegisteredCourses();
        System.out.println("Registered Courses:");
        for (Course course : registeredCourses) {
            System.out.println(course.getId() + ". " + course.getName() + " - " + course.getInstructor());
        }
    }
    private static void checkCoursePrerequisites() {
        System.out.print("Enter the ID of the course you want to check prerequisites for: ");
        int courseId = scanner.nextInt();
        Course selectedCourse = courseManager.getCourseById(courseId);
        if (selectedCourse != null) {
            System.out.println("Prerequisites for " + selectedCourse.getName() + ": None (dummy data)");
        } else {
            System.out.println("Invalid course ID");
        }
    }
    private static void assignInstructors() {
        System.out.println("Assigning Instructors (Feature Placeholder)");
    }
    private static void modifyCourseOfferings() {
        System.out.println("Modifying Course Offerings (Feature Placeholder)");
    }
}