package entity;
//Student Class Inherits the properties and methods of the parent class Person
public class Student extends Person{
    //Student Specific Fields
    private String batch;
    //using active as a soft delete
    private boolean active;

    //Constructor with email
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    //Constructor without email showcasing function overloading
    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, null);
        this.batch = batch;
        this.active = true;
    }

    //Getters and Setters for Fields
    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
    //Polymorphism concept of having multiple behaviors of the same method
    @Override
    public String getDisplayName(){
        return "Student: " + firstName + " " + lastName;
    }
}
