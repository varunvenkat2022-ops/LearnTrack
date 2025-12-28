package entity;
//Base Class as further student and trainer class contain common variables
public class Person {
    //Fields
    //Using protector access modifier so that the common fields can be accessed by sub classes
    protected int id;
    protected String firstName;
    protected String lastName;
    protected String email;

    //Default Constructor
    public Person() {
    }

    //Parameterized Constructor
    public Person(int id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    //Getters & Setters for fields
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //Common Method
    public String getDisplayName(){
        return firstName+" "+lastName;
    }
}
