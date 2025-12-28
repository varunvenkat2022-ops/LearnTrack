package ui;

import entity.Course;
import entity.Enrollment;
import entity.Student;
import exception.EntityNotFoundException;
import services.CourseService;
import services.EnrollmentService;
import services.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    //Instantiating the Services
    StudentService studentService = new StudentService();
    CourseService courseService = new CourseService();
    EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

    boolean state = true;

    while (state) {
        printMainMenu();
        try {
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    addStudent(scanner, studentService);
                    break;

                case 2:
                    viewStudents(studentService);
                    break;

                case 3:
                    addCourse(scanner, courseService);
                    break;

                case 4:
                    viewCourses(courseService);
                    break;

                case 5:
                    enrollStudent(scanner, enrollmentService);
                    break;

                case 6:
                    viewEnrollments(scanner, enrollmentService);
                    break;
                case 7:
                    updateCourseStatus(scanner, courseService);
                    break;

                case 8:
                    updateEnrollmentStatus(scanner, enrollmentService);
                    break;
                case 9:
                    deactivateStudent(scanner, studentService);
                    break;
                case 0:
                    state = false;
                    System.out.println("Exiting LearnTrack");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }

        }
        //For Input other than a number
        catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
        //If entered number outside the given options
        catch (EntityNotFoundException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    scanner.close();
}

    // Method to Print the Menu
    private static void printMainMenu() {
        System.out.println("\n----- LearnTrack Menu -----");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Add Course");
        System.out.println("4. View Courses");
        System.out.println("5. Enroll Student");
        System.out.println("6. View Enrollments by Student");
        System.out.println("7. Activate / Deactivate Course");
        System.out.println("8. Update Enrollment Status");
        System.out.println("9. Deactivate Student");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    //Menu Action methods

    //Add Student
    private static void addStudent(Scanner scanner, StudentService service) {
        System.out.print("First name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Batch: ");
        String batch = scanner.nextLine();

        Student student = service.addStudent(firstName, lastName, email, batch);
        System.out.println("Student added with ID: " + student.getId());
    }

    //View Students
    private static void viewStudents(StudentService service) {
        List<Student> students = service.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println(
                    student.getId() + " | " +
                            student.getDisplayName() +
                            " | Batch: " + student.getBatch() +
                            " | Active: " + student.isActive()
            );
        }
    }

    //Deactivate Student
    private static void deactivateStudent(Scanner scanner, StudentService service) {
        System.out.print("Student ID: ");
        int studentId = Integer.parseInt(scanner.nextLine());

        boolean deactivated = service.deactivateStudent(studentId);

        if (deactivated) {
            System.out.println("Student deactivated successfully.");
        } else {
            System.out.println("Student not found or already inactive.");
        }
    }

    //Add Course
    private static void addCourse(Scanner scanner, CourseService service) {
        System.out.print("Course name: ");
        String name = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        System.out.print("Duration (weeks): ");
        int duration = Integer.parseInt(scanner.nextLine());

        Course course = service.addCourse(name, description, duration);
        System.out.println("Course added with ID: " + course.getId());
    }

    //View Courses
    private static void viewCourses(CourseService service) {
        List<Course> courses = service.getAllCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        for (Course course : courses) {
            System.out.println(
                    course.getId() + " | " +
                            course.getCourseName() +
                            " | Duration: " + course.getDurationInWeeks() +
                            " | Active: " + course.isActive()
            );
        }
    }

    //Deactivate Course
    private static void updateCourseStatus(
            Scanner scanner,
            CourseService service
    ) {
        System.out.print("Course ID: ");
        int courseId = Integer.parseInt(scanner.nextLine());

        System.out.print("Set Active? (true / false): ");
        boolean active = Boolean.parseBoolean(scanner.nextLine());

        boolean updated = service.setCourseActiveStatus(courseId, active);

        if (updated) {
            System.out.println("Course status updated successfully.");
        } else {
            System.out.println("Course not found.");
        }
    }

    //Enroll Student
    private static void enrollStudent(Scanner scanner, EnrollmentService service) {
        System.out.print("Student ID: ");
        int studentId = Integer.parseInt(scanner.nextLine());

        System.out.print("Course ID: ");
        int courseId = Integer.parseInt(scanner.nextLine());

        Enrollment enrollment = service.enrollStudent(studentId, courseId);
        System.out.println("Enrollment successful. ID: " + enrollment.getId());
    }

    //Update Enrollment status
    private static void updateEnrollmentStatus(Scanner scanner, EnrollmentService service) {
        System.out.print("Enrollment ID: ");
        int enrollmentId = Integer.parseInt(scanner.nextLine());

        System.out.print("New Status (ACTIVE / COMPLETED / CANCELLED): ");
        String status = scanner.nextLine().toUpperCase();

        boolean updated = service.updateEnrollmentStatus(enrollmentId, status);

        if (updated) {
            System.out.println("Enrollment status updated successfully.");
        } else {
            System.out.println("Enrollment not found.");
        }
    }

    //View Enrollments
    private static void viewEnrollments(Scanner scanner, EnrollmentService service) {
        System.out.print("Student ID: ");
        int studentId = Integer.parseInt(scanner.nextLine());

        List<Enrollment> enrollments =
                service.getEnrollmentsByStudentId(studentId);

        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        for (Enrollment enrollment : enrollments) {
            System.out.println(
                    "Enrollment ID: " + enrollment.getId() +
                            " | Course ID: " + enrollment.getCourseId() +
                            " | Status: " + enrollment.getStatus()
            );
        }
    }
}
