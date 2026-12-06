package project3;
import java.util.Scanner;

public class Main {

    public static Scanner input = new Scanner(System.in);

    // arrays of objects
    public static Student[] students = new Student[100];
    public static Faculty[] faculty = new Faculty[50];
    public static Course[] courses = new Course[100];
    public static Classroom[] classrooms = new Classroom[50];
    public static CourseSection[] sections = new CourseSection[100];

    // variable counter initializers
    public static int studentCount = 0;
    public static int facultyCount = 0;
    public static int courseCount = 0;
    public static int classroomCount = 0;
    public static int sectionCount = 0;

    // beginning of main class
    public static void main(String[] args) {

        FileManager.loadFiles();

        // polymorphism
        Person[] people = new Person[2];
        people[0] = new Student("DEMO1", "Sample Student", "Undeclared");
        people[1] = new Administrator("ADMIN1", "School Administrator");

        for (int i = 0; i < people.length; i++) {
            people[i].display();
        }

        // enables users to choose between different menus
        int choice;
        do {
            System.out.println("\n===== SEMESTER CLASS SCHEDULING SYSTEM =====");
            System.out.println("1. Administrator");
            System.out.println("2. Faculty");
            System.out.println("3. Exit");

            choice = readInt("Choose an option (enter an integer): ");

            if (choice == 1) {
                administratorMenu();
            } else if (choice == 2) {
                facultyMenu();
            } else if (choice == 3) {
                FileManager.saveFiles();
                System.out.println("Shutting down...");
            } else {
                System.out.println("Invalid choice.");
            }
        } while (choice != 3);
    }

    // Administrator menu
    public static void administratorMenu() {

        int choice;
        do {
            System.out.println("\n--- ADMINISTRATOR MENU ---");
            System.out.println("1. View students");
            System.out.println("2. Add student");
            System.out.println("3. View faculty");
            System.out.println("4. View courses");
            System.out.println("5. Add course");
            System.out.println("6. View classrooms");
            System.out.println("7. View sections");
            System.out.println("8. Create section");
            System.out.println("9. Enroll student");
            System.out.println("10. Return to main menu");

            choice = readInt("Choose an option (enter an integer): ");
            switch (choice) {
                case 1:
                    viewStudents();
                    break;
                case 2:
                    addStudent();
                    break;
                case 3:
                    viewFaculty();
                    break;
                case 4:
                    viewCourses();
                    break;
                case 5:
                    addCourse();
                    break;
                case 6:
                    viewClassrooms();
                    break;
                case 7:
                    viewSections();
                    break;
                case 8:
                    createSection();
                    break;
                case 9:
                    enrollStudent();
                    break;
                case 10:
                    FileManager.saveFiles();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 10);
    }

    // faculty menu
    public static void facultyMenu() {
        String facultyId = readLine("Enter your Faculty ID: ");
        Faculty selectedFaculty = findFaculty(facultyId);
        if (selectedFaculty == null) {
            System.out.println("Faculty member not found.");
            return;
        }
        selectedFaculty.display();
        int choice;
        do {
            System.out.println("\n--- FACULTY MENU ---");
            System.out.println("1. View my sections");
            System.out.println("2. View student roster");
            System.out.println("3. Return");
            choice = readInt("Choose an option (enter an integer): ");
            if (choice == 1) {
                for (int i = 0; i < sectionCount; i++) {
                    if (sections[i].getFaculty().getId()
                            .equalsIgnoreCase(facultyId)) {
                        sections[i].display();
                    }
                }
            } else if (choice == 2) {
                String sectionId = readLine("Enter section ID: ");
                CourseSection section = findSection(sectionId);
                if (section != null
                        && section.getFaculty().getId()
                        .equalsIgnoreCase(facultyId)) {
                    section.displayRoster();
                } else {
                    System.out.println("Your section was not found.");
                }
            } else if (choice != 3) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 3);
    }

    // add a student
    public static void addStudent() {
        if (studentCount >= students.length) {
            System.out.println("Student list is full.");
            return;
        }
        String id = readLine("Student ID: ");
        if (findStudent(id) != null) {
            System.out.println("That student ID already exists.");
            return;
        }
        String name = readLine("Student name: ");
        String major = readLine("Student major: ");
        students[studentCount] = new Student(id, name, major);
        studentCount++;
        FileManager.saveFiles();
        System.out.println("Student added.");
    }

    // implementing the abiility to add a course (overloaded method 1)
    public static void addCourse() {
        if (courseCount >= courses.length) {
            System.out.println("Course list is full.");
            return;
        }
        String id = readLine("Course ID: ");
        if (findCourse(id) != null) {
            System.out.println("That course ID already exists.");
            return;
        }
        String name = readLine("Course name: ");
        int credits = readInt("Credits: ");
        if (credits <= 0) {
            System.out.println("Credits must be greater than zero.");
            return;
        }
        addCourse(new Course(id, name, credits));
    }
    // actually adding the course (overloaded method 2)
    public static void addCourse(Course course) {
        if (courseCount < courses.length
                && findCourse(course.getCourseId()) == null) {
            courses[courseCount] = course;
            courseCount++;
            FileManager.saveFiles();
            System.out.println("Course added.");
        } else {
            System.out.println("Course could not be added.");
        }
    }

    // creating a course section
    public static void createSection() {
        if (sectionCount >= sections.length) {
            System.out.println("Section list is full.");
            return;
        }
        String sectionId = readLine("Section ID: ");
        if (findSection(sectionId) != null) {
            System.out.println("That section ID already exists.");
            return;
        }
        Course course = findCourse(readLine("Course ID: "));
        Faculty instructor = findFaculty(readLine("Faculty ID: "));
        Classroom room = findClassroom(readLine("Classroom ID: "));
        if (course == null || instructor == null || room == null) {
            System.out.println("Course, faculty member, or classroom was not found.");
            return;
        }
        String semester = readLine("Semester (example: Fall 2026): ");
        String days = readLine("Days (use M, T, W, R, F): ").toUpperCase();
        String start = readLine("Start time (HH:mm): ");
        String end = readLine("End time (HH:mm): ");
        if (!validTime(start) || !validTime(end)
                || start.compareTo(end) >= 0) {
            System.out.println("Invalid time. Use 24-hour HH:mm format.");
            return;
        }
        int capacity = readInt("Section capacity: ");
        if (capacity <= 0 || capacity > room.getCapacity()) {
            System.out.println("Capacity must be between 1 and the room capacity ("
                    + room.getCapacity() + ").");
            return;
        }
        Schedule schedule = new Schedule(days, start, end);
        // checking for faculty and classroom conflicts
        for (int i = 0; i < sectionCount; i++) {
            CourseSection existing = sections[i];
            if (existing.getSemester().equalsIgnoreCase(semester)
                    && schedule.conflictsWith(existing.getSchedule())) {
                if (existing.getFaculty().getId()
                        .equalsIgnoreCase(instructor.getId())) {
                    System.out.println("That faculty member has a schedule conflict.");
                    return;
                }
                if (existing.getClassroom().getRoomId()
                        .equalsIgnoreCase(room.getRoomId())) {
                    System.out.println("That classroom is already in use at that time.");
                    return;
                }
            }
        }
        sections[sectionCount] = new CourseSection(sectionId,course,instructor,
                room,semester,schedule,capacity);
        sectionCount++;
        FileManager.saveFiles();
        System.out.println("Section created.");
    }

    // enrolling a student in a section
    public static void enrollStudent() {
        String studentId = readLine("Student ID: ");
        String sectionId = readLine("Section ID: ");
        Student student = findStudent(studentId);
        CourseSection target = findSection(sectionId);
        if (student == null || target == null) {
            System.out.println("Student or section was not found.");
            return;
        }
        if (target.hasStudent(studentId)) {
            System.out.println("Student is already enrolled in this section.");
            return;
        }
        if (target.getStudentCount() >= target.getCapacity()) {
            System.out.println("This section is full.");
            return;
        }
        // checking for student schedule conflicts
        for (int i = 0; i < sectionCount; i++) {
            CourseSection other = sections[i];
            if (other != target
                    && other.getSemester().equalsIgnoreCase(target.getSemester())
                    && other.hasStudent(studentId)
                    && target.getSchedule().conflictsWith(other.getSchedule())) {
                System.out.println("The student has a schedule conflict with "
                        + other.getSectionId());
                return;
            }
        }
        if (target.addStudent(student)) {
            FileManager.saveFiles();
            System.out.println("Student enrolled successfully.");
        } else {
            System.out.println("Student could not be enrolled.");
        }
    }

    // viewing students
    public static void viewStudents() {
        for (int i = 0; i < studentCount; i++) {
            students[i].display();
        }
    }
    // viewing faculty
    public static void viewFaculty() {
        for (int i = 0; i < facultyCount; i++) {
            faculty[i].display();
        }
    }
    // viewing courses
    public static void viewCourses() {
        for (int i = 0; i < courseCount; i++) {
            courses[i].display();
        }
    }
    // viewing classrooms
    public static void viewClassrooms() {
        for (int i = 0; i < classroomCount; i++) {
            classrooms[i].display();
        }
    }
    // viewing sections
    public static void viewSections() {
        for (int i = 0; i < sectionCount; i++) {
            sections[i].display();
        }
    }

    // finding a student
    public static Student findStudent(String id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId().equalsIgnoreCase(id)) {
                return students[i];
            }
        }
        return null;
    }
    // finding faculty
    public static Faculty findFaculty(String id) {
        for (int i = 0; i < facultyCount; i++) {
            if (faculty[i].getId().equalsIgnoreCase(id)) {
                return faculty[i];
            }
        }
        return null;
    }
    // finding a course
    public static Course findCourse(String id) {
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCourseId().equalsIgnoreCase(id)) {
                return courses[i];
            }
        }
        return null;
    }
    // finding a classroom
    public static Classroom findClassroom(String id) {
        for (int i = 0; i < classroomCount; i++) {
            if (classrooms[i].getRoomId().equalsIgnoreCase(id)) {
                return classrooms[i];
            }
        }
        return null;
    }
    // finding a section
    public static CourseSection findSection(String id) {
        for (int i = 0; i < sectionCount; i++) {
            if (sections[i].getSectionId().equalsIgnoreCase(id)) {
                return sections[i];
            }
        }
        return null;
    }

    // checking whether time is valid
    public static boolean validTime(String time) {
        if (time == null || time.length() != 5
                || time.charAt(2) != ':') {
            return false;
        }
        try {
            int hour = Integer.parseInt(time.substring(0, 2));
            int minute = Integer.parseInt(time.substring(3, 5));
            return hour >= 0 && hour <= 23
                    && minute >= 0 && minute <= 59;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    //  method to allow an integer to be read correctly
    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    // method to allow a String input to be read correctly
    public static String readLine(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }
}
