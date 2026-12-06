package project3;

public class Administrator extends Person {

    public Administrator(String id, String name) {
        super(id, name);
    }

    @Override
    public void display() {
        System.out.println("Administrator: " + getName()
                + " (ID: " + getId() + ")");
    }
}
