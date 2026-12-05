package project3;

public class Schedule {

    private String days;
    private String startTime;
    private String endTime;

    public Schedule(String days, String startTime, String endTime) {
        this.days = days;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getDays() {
        return days;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public boolean conflictsWith(Schedule other) {
        boolean sameDay = false;

        for (int i = 0; i < days.length(); i++) {
            if (other.days.indexOf(days.charAt(i)) >= 0) {
                sameDay = true;
            }
        }
        if (!sameDay) {
            return false;
        }
        return startTime.compareTo(other.endTime) < 0
                && other.startTime.compareTo(endTime) < 0;
    }

    public void display() {
        System.out.println(days + " " + startTime
                + "-" + endTime);
    }
}
