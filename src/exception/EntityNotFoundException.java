package exception;

public class EntityNotFoundException extends RuntimeException{
    public EntityNotFoundException(String message) {
        super(message);
    }
    //Student ID doesn’t exist
    // Course ID doesn’t exist
}
