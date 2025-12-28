package services;

import entity.Student;
import exception.EntityNotFoundException;
import util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    //Array List to store Students
    private List<Student> students = new ArrayList<>();
    //Adding student
    public Student addStudent(String firstName, String lastName, String email, String batch){
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id,firstName,lastName,email,batch);
        students.add(student);
        return student;
    }
    //Method Overloading
    //Adding a student without email
    public Student addStudent(String firstName, String lastName, String batch){
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id,firstName,lastName,batch);
        students.add(student);
        return student;
    }
    //Method to get List of all the students
    public List<Student> getAllStudents(){
        return students;
    }
    //Method to Find Student by ID
    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student not found with ID: " + id);
    }
    //Method to Deactivate Student
    public boolean deactivateStudent(int id){
        Student student = findStudentById(id);
        if(student != null && student.isActive()){
            student.setActive(false);
            return true;
        }
        return false;
    }
}
