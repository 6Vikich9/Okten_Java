package courses;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main
{
    public static void main(String[] args)
    {
        try
        {
            Map<Integer, Student> students = new HashMap<>();
            for (String line : Files.readAllLines(Path.of("src/courses/students.txt")))
            {
                String[] parts = line.split(";");
                int id = Integer.parseInt(parts[0]);
                students.put(id, new Student(id, parts[1]));
            }

            List<Course> courses = new ArrayList<>();
            for (String line : Files.readAllLines(Path.of("src/courses/courses.txt")))
            {
                String[] parts = line.split(";");
                Course course = new Course(Integer.parseInt(parts[1]), parts[0]);
                for (String studentId : parts[2].split(","))
                {
                    Student student = students.get(Integer.parseInt(studentId));
                    if (student != null)
                    {
                        course.addStudent(student);
                    }
                }
                courses.add(course);
            }

            List<String> result = courses.stream()
                    .map(Course::toString)
                    .toList();
            result.forEach(System.out::println);
            Files.write(Path.of("src/courses/result.txt"), result);
        }
        catch (IOException e)
        {
            System.out.println("Unable to read the file: " + e.getMessage());
        }
    }
}

