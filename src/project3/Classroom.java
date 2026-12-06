package project3;

public class Classroom {

    private String roomId;
    private int capacity;
    private String equipment;

    public Classroom(String roomId, int capacity, String equipment) {
        this.roomId = roomId;
        this.capacity = capacity;
        this.equipment = equipment;
    }

    public String getRoomId() {
        return roomId;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getEquipment() {
        return equipment;
    }

    public void display() {
        System.out.println(roomId
                + " | Capacity: " + capacity
                + " | Equipment: " + equipment);
    }
}