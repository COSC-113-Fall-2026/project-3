package project3;

public class CourseSection {

    private String sectionId;
    private Course course;
    private Faculty faculty;
    private Classroom classroom;
    private String semester;
    private Schedule schedule;
    private int capacity;

    private Student[] students;
    private int studentCount;

    public CourseSection(String sectionId, Course course,
                         Faculty faculty, Classroom classroom,
                         String semester, Schedule schedule, int capacity) {

        this.sectionId = sectionId;
        this.course = course;
        this.faculty = faculty;
        this.classroom = classroom;
        this.semester = semester;
        this.schedule = schedule;
        this.capacity = capacity;

        students = new Student[100];
        studentCount = 0;
    }

    public String getSectionId() {
        return sectionId;
    }

    public Course getCourse() {
        return course;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public String getSemester() {
        return semester;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public Student getStudentAt(int index) {
        return students[index];
    }

    public boolean hasStudent(String studentId) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId().equalsIgnoreCase(studentId)) {
                return true;
            }
        }

        return false;
    }

    public boolean addStudent(Student student) {
        if (student == null || studentCount >= capacity
                || studentCount >= students.length
                || hasStudent(student.getId())) {
            return false;
        }

        students[studentCount] = student;
        studentCount++;

        return true;
    }

    public void display() {
        System.out.println(sectionId
                + " | " + course.getCourseId()
                + " - " + course.getCourseName()
                + " | Faculty: " + faculty.getName()
                + " | Room: " + classroom.getRoomId()
                + " | " + semester
                + " | " + schedule.getDays()
                + " " + schedule.getStartTime()
                + "-" + schedule.getEndTime()
                + " | Enrolled: " + studentCount
                + "/" + capacity);
    }

    public void displayRoster() {
        System.out.println("Roster for " + sectionId + ":");

        if (studentCount == 0) {
            System.out.println("No students enrolled.");
        }

        for (int i = 0; i < studentCount; i++) {
            students[i].display();
        }
    }
}
