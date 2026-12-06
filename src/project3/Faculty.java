package project3;

public class Faculty extends Person {

    private String department;

    public Faculty(String id, String name, String department) {
        super(id, name);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public void display() {
        System.out.println("Faculty: " + getName()
                + " (ID: " + getId()
                + "), Department: " + department);
    }
}