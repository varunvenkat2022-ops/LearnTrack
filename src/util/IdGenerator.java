package util;

public class IdGenerator {
    //These are static fields which remains same across all classes
    //A utility class in Java is a stateless class that provides reusable static methods for common operations.
    // It cannot be instantiated and is typically declared with a private constructor to prevent instantiation.
    private static int studentIdCounter = 0;
    private static int courseIdCounter = 0;
    private static int enrollmentIdCounter = 0;

    //Private Constructor
    private IdGenerator(){

    }
    //Static Methods
    public static int getNextStudentId(){
        return ++studentIdCounter;
    }
    public static int getNextCourseId(){
        return ++courseIdCounter;
    }
    public static int getNextEnrollmentId(){
        return ++enrollmentIdCounter;
    }
}
