package project3;

public class Student extends Person {

    private String major;

    public Student(String id, String name, String major) {
        super(id, name);
        this.major = major;
    }

    public String getMajor() {
        return major;
    }

    @Override
    public void display() {
        System.out.println("Student: " + getName()
                + " (ID: " + getId()
                + "), Major: " + major);
    }
}
