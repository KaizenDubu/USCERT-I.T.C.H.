package application;

public class Person {
    private String id;
    private String lastName;
    private String firstName;
    private String phoneNumber;
    private String program;
    private String school;
    
    
    public Person(String id, String lastName) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = "";
        this.phoneNumber = "";
        this.program = "";
        this.school = "";
    }

    public Person(String id, String lastName, String firstName, String phoneNumber, String program, String school) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.phoneNumber = phoneNumber;
        this.program = program;
        this.school = school;
    }
    
    

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public String getSchool() { return school; }
    public void setSchool(String school) { this.school = school; }
}
