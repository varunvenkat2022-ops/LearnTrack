package services;

import entity.Course;
import exception.EntityNotFoundException;
import util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
    //Array List to store Students
    private List<Course> courses = new ArrayList<>();
    //Adding Course
    public Course addCourse(String courseName,String description,int durationInWeeks){
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id,courseName,description,durationInWeeks);
        courses.add(course);
        return course;
    }
    //Method Overloading
    //Adding a course without description
    public Course addCourse(String courseName, int durationInWeeks) {
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, durationInWeeks);
        courses.add(course);
        return course;
    }

    //Method to get all courses
    public List<Course> getAllCourses() {
        return courses;
    }
    //Method to find Course by ID
    public Course findCourseById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course not found with ID: " + id);
    }

    //Method to Deactivate Course
    public boolean setCourseActiveStatus(int id, boolean active) {
        Course course = findCourseById(id);
        if (course != null) {
            course.setActive(active);
            return true;
        }
        return false;
    }

}
