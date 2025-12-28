package services;

import entity.Course;
import entity.Enrollment;
import entity.Student;
import util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    //Array List to store Enrollments
    private List<Enrollment> enrollments = new ArrayList<>();

    private StudentService studentService;
    private CourseService courseService;

    //Constructor Injection to prevent  having a different student/course lists
    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    //Enroll a Student
    public Enrollment enrollStudent(int studentId, int courseId) {

        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);

        // Check to see if student is active
        if (!student.isActive()) {
            throw new IllegalStateException("Student is inactive");
        }
        //Check to see course is present
        if (!course.isActive()) {
            throw new IllegalStateException("Course is inactive");
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId);
        enrollments.add(enrollment);
        return enrollment;
    }

    //Retrieves Enrollments by Student
    public List<Enrollment> getEnrollmentsByStudentId(int studentId) {
        List<Enrollment> result = new ArrayList<>();

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }
        return result;
    }

    //Update Enrollment Status
    public boolean updateEnrollmentStatus(int enrollmentId, String status) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == enrollmentId) {
                enrollment.setStatus(status);
                return true;
            }
        }
        return false;
    }


}
