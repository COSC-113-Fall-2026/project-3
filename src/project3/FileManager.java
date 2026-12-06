package project3;

import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileManager {

    // Create text files if they do not exist
    public static void createFiles() {
        createFile("students.txt",
                "S1001|Jordan Lee|Computer Science\n"
                        + "S1002|Taylor Morgan|Biology\n"
                        + "S1003|Casey Rivera|Mathematics\n");

        createFile("faculty.txt",
                "F001|Dr. Avery Smith|Computer Science\n"
                        + "F002|Prof. Morgan Chen|Biology\n"
                        + "F003|Dr. Riley Johnson|Mathematics\n");

        createFile("courses.txt",
                "CSC101|Introduction to Programming|3\n"
                        + "BIO110|General Biology|4\n"
                        + "MAT120|College Algebra|3\n");

        createFile("classrooms.txt",
                "Science-101|30|Projector, Computers\n"
                        + "Science-205|24|Smart Board\n"
                        + "Technology-310|20|Computers, Laboratory\n");

        createFile("sections.txt",
                "CSC101-01|CSC101|F001|Science-101|Fall 2026|MW|09:00|10:15|30|S1001\n"
                        + "BIO110-01|BIO110|F002|Science-205|Fall 2026|TR|11:00|12:15|24|S1002\n"
                        + "MAT120-01|MAT120|F003|Technology-310|Fall 2026|MWF|13:00|13:50|20|S1003\n");
    }

    // Create one file and add starter information
    private static void createFile(String fileName, String starterData){
        try {
            File file = new File(fileName);

            if (file.createNewFile()) {
                FileWriter writer = new FileWriter(file);
                writer.write(starterData);
                writer.close();

                System.out.println(fileName + " was created.");
            }

        } catch (IOException e) {
            System.out.println("Could not create " + fileName
                    + ": " + e.getMessage());
        }
    }

    // load all information
    public static void loadFiles() {
        createFiles();

        loadStudents();
        loadFaculty();
        loadCourses();
        loadClassrooms();
        loadSections();
    }
    private static String[] splitLine(String line) {
        return line.split("\\|", -1);
    }

    // load students
    public static void loadStudents() {
        try {
            Scanner scan = new Scanner(new File("students.txt"));
            while (scan.hasNextLine() && Main.studentCount < Main.students.length){
                String[] d = splitLine(scan.nextLine());
                if (d.length == 3) {
                    Main.students[Main.studentCount++] = new Student(d[0], d[1], d[2]);
                }
            }
            scan.close();
        } catch (FileNotFoundException e) {
            System.out.println("students.txt could not be found.");
        }
    }

    // load faculty
    public static void loadFaculty() {
        try {
            Scanner scan = new Scanner(new File("faculty.txt"));
            while (scan.hasNextLine()&&Main.facultyCount<Main.faculty.length){
                String[] d = splitLine(scan.nextLine());
                if (d.length == 3) {
                    Main.faculty[Main.facultyCount++] = new Faculty(d[0], d[1], d[2]);
                }
            }
            scan.close();
        } catch (FileNotFoundException e) {
            System.out.println("faculty.txt could not be found.");
        }
    }

    // load courses
    public static void loadCourses() {
        try {
            Scanner scan = new Scanner(new File("courses.txt"));
            while (scan.hasNextLine()&& Main.courseCount<Main.courses.length){
                String[] d = splitLine(scan.nextLine());
                if (d.length == 3) {
                    try {
                        Main.courses[Main.courseCount++] = new Course(d[0], d[1],
                                Integer.parseInt(d[2]));
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid course row: "
                                + d[0]);
                    }
                }
            }
            scan.close();
        } catch (FileNotFoundException e) {
            System.out.println("courses.txt could not be found.");
        }
    }

    // load classrooms
    public static void loadClassrooms() {
        try {
            Scanner scan = new Scanner(new File("classrooms.txt"));
            while (scan.hasNextLine()&& Main.classroomCount<Main.classrooms.length){

                String[] d = splitLine(scan.nextLine());

                if (d.length == 3) {
                    try {
                        Main.classrooms[Main.classroomCount++]
                                = new Classroom(d[0],
                                Integer.parseInt(d[1]), d[2]);

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid classroom row: "
                                + d[0]);
                    }
                }
            }

            scan.close();

        } catch (FileNotFoundException e) {
            System.out.println("classrooms.txt could not be found.");
        }
    }

    // Load course sections
    public static void loadSections() {
        try {
            Scanner scan = new Scanner(new File("sections.txt"));

            while (scan.hasNextLine()
                    && Main.sectionCount < Main.sections.length) {

                String[] d = splitLine(scan.nextLine());

                if (d.length >= 9) {
                    try {
                        Course course = Main.findCourse(d[1]);
                        Faculty faculty = Main.findFaculty(d[2]);
                        Classroom room = Main.findClassroom(d[3]);

                        if (course != null && faculty != null
                                && room != null) {

                            Schedule schedule
                                    = new Schedule(d[5], d[6], d[7]);

                            int capacity = Integer.parseInt(d[8]);

                            if (capacity > room.getCapacity()) {
                                capacity = room.getCapacity();
                            }

                            CourseSection section
                                    = new CourseSection(
                                    d[0],
                                    course,
                                    faculty,
                                    room,
                                    d[4],
                                    schedule,
                                    capacity
                            );

                            for (int i = 9; i < d.length; i++) {
                                Student student
                                        = Main.findStudent(d[i]);

                                if (student != null) {
                                    section.addStudent(student);
                                }
                            }

                            Main.sections[Main.sectionCount++] = section;
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid section row: "
                                + d[0]);
                    }
                }
            }

            scan.close();

        } catch (FileNotFoundException e) {
            System.out.println("sections.txt could not be found.");
        }
    }

    // Save all information
    public static void saveFiles() {
        saveStudents();
        saveFaculty();
        saveCourses();
        saveClassrooms();
        saveSections();
    }

    // Save students
    public static void saveStudents() {
        try {
            FileWriter writer = new FileWriter("students.txt");

            for (int i = 0; i < Main.studentCount; i++) {
                Student s = Main.students[i];

                writer.write(s.getId() + "|"
                        + s.getName() + "|"
                        + s.getMajor() + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving students: "
                    + e.getMessage());
        }
    }

    // Save faculty
    public static void saveFaculty() {
        try {
            FileWriter writer = new FileWriter("faculty.txt");

            for (int i = 0; i < Main.facultyCount; i++) {
                Faculty f = Main.faculty[i];

                writer.write(f.getId() + "|"
                        + f.getName() + "|"
                        + f.getDepartment() + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving faculty: "
                    + e.getMessage());
        }
    }

    // Save courses
    public static void saveCourses() {
        try {
            FileWriter writer = new FileWriter("courses.txt");

            for (int i = 0; i < Main.courseCount; i++) {
                Course c = Main.courses[i];

                writer.write(c.getCourseId() + "|"
                        + c.getCourseName() + "|"
                        + c.getCredits() + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving courses: "
                    + e.getMessage());
        }
    }

    // Save classrooms
    public static void saveClassrooms() {
        try {
            FileWriter writer = new FileWriter("classrooms.txt");

            for (int i = 0; i < Main.classroomCount; i++) {
                Classroom c = Main.classrooms[i];

                writer.write(c.getRoomId() + "|"
                        + c.getCapacity() + "|"
                        + c.getEquipment() + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving classrooms: "
                    + e.getMessage());
        }
    }

    // Save course sections and enrolled students
    public static void saveSections() {
        try {
            FileWriter writer = new FileWriter("sections.txt");

            for (int i = 0; i < Main.sectionCount; i++) {
                CourseSection s = Main.sections[i];

                writer.write(s.getSectionId() + "|"
                        + s.getCourse().getCourseId() + "|"
                        + s.getFaculty().getId() + "|"
                        + s.getClassroom().getRoomId() + "|"
                        + s.getSemester() + "|"
                        + s.getSchedule().getDays() + "|"
                        + s.getSchedule().getStartTime() + "|"
                        + s.getSchedule().getEndTime() + "|"
                        + s.getCapacity());

                for (int j = 0; j < s.getStudentCount(); j++) {
                    writer.write("|" + s.getStudentAt(j).getId());
                }

                writer.write("\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving sections: "
                    + e.getMessage());
        }
    }
}
