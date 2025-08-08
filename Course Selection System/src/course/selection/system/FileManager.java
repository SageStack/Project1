/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package course.selection.system;

/**
 *
 * @author shalukahewapatha
 */
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileManager {
    private static final String DATA_DIR = "data";
    private static final Path COURSES = Paths.get(DATA_DIR, "courses.txt");
    private static final Path ENROLLMENTS = Paths.get(DATA_DIR, "enrollments.txt");

    public static void ensureDataFiles() throws IOException {
        if (!Files.exists(Paths.get(DATA_DIR))) Files.createDirectory(Paths.get(DATA_DIR));

        if (!Files.exists(COURSES)) {
            // Created sample courses using chatgpt
            try (BufferedWriter bw = Files.newBufferedWriter(COURSES)) {
                bw.write("COMP501|Programming 1|15|None\n");
                bw.write("COMP502|Programming 2|15|COMP501\n");
                bw.write("STAT501|Statistics 1|15|None\n");
                bw.write("DATA601|Intro to Data Science|15|STAT501\n");
                bw.write("COMP611|Algorithms & Data Structures|15|COMP502\n");
            }
        }
        if (!Files.exists(ENROLLMENTS)) {
            try (BufferedWriter bw = Files.newBufferedWriter(ENROLLMENTS)) {
                // sample enrollments (can be empty)
                bw.write("S001|COMP501\n");
                bw.write("S001|STAT501\n");
                bw.write("S002|COMP502\n");
            }
        }
    }

    public static Map<String, Course> readCourses() throws IOException {
        Map<String, Course> map = new TreeMap<>();
        try (BufferedReader br = Files.newBufferedReader(COURSES)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank() || line.startsWith("#")) continue;
                // format: CODE|NAME|CREDITS|PREREQS
                String[] parts = line.split("\\|");
                if (parts.length < 4) continue;

                String code = parts[0].trim();
                String name = parts[1].trim();
                int credits;
                try {
                    credits = Integer.parseInt(parts[2].trim());
                } catch (NumberFormatException e) {
                    continue; // skip bad line
                }
                String prereqRaw = parts[3].trim();
                List<String> prereqs = new ArrayList<>();
                if (!prereqRaw.equalsIgnoreCase("None") && !prereqRaw.isBlank()) {
                    for (String p : prereqRaw.split(",")) prereqs.add(p.trim());
                }
                Course c = new Course(code, name, credits, prereqs);
                map.put(c.getCode(), c);
            }
        }
        return map;
    }

    public static void readEnrollments(Map<String, Course> coursesByCode,
                                       Map<String, Student> studentsById) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(ENROLLMENTS)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank() || line.startsWith("#")) continue;
                // format: STUDENT_ID|COURSE_CODE
                String[] parts = line.split("\\|");
                if (parts.length < 2) continue;
                String sid = parts[0].trim().toUpperCase();
                String code = parts[1].trim().toUpperCase();

                Course c = coursesByCode.get(code);
                if (c == null) continue; // ignore unknown course code in file

                Student s = studentsById.computeIfAbsent(sid, k -> new Student(k, "Unknown Name"));
                s.enroll(c);
            }
        }
    }

    public static void writeEnrollments(Collection<Student> students) throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(ENROLLMENTS)) {
            for (Student s : students) {
                for (Course c : s.getEnrolled()) {
                    bw.write(s.getId() + "|" + c.getCode());
                    bw.newLine();
                }
            }
        }
    }
}
