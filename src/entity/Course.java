package entity;

public class Course extends Person{
    //Course Specific Fields
    private int id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;

    public Course(int id, String courseName, int durationInWeeks) {
        this.id = id;
        this.courseName = courseName;
        this.durationInWeeks = durationInWeeks;
        this.active = true;
    }

    //Overloading the constructor
    public Course(int id, String courseName, String description, int durationInWeeks) {
        this(id, courseName, durationInWeeks);
        this.description = description;

    }
    // Getters and Setters for Fields
    // Fields which don't have a setter are immutable as a course's identity cannot change post creation
    public int getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDescription() {
        return description;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
