package students;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        List<Student> students = List.of(
                new Student("Olya", 21, 3),
                new Student("Maksym", 18, 1),
                new Student("Iryna", 23, 5),
                new Student("Petro", 19, 2));
        Path file = Path.of("src/students/students.txt");

        try
        {
            List<String> lines = students.stream()
                    .map(s -> s.getName() + ";" + s.getAge() + ";" + s.getYear())
                    .toList();
            Files.write(file, lines);

            Files.readAllLines(file).stream()
                    .map(line -> line.split(";"))
                    .map(p -> new Student(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2])))
                    .sorted(Comparator.comparingInt(Student::getAge))
                    .forEach(System.out::println);
        }
        catch (IOException e)
        {
            System.out.println("Unable to read the file: " + e.getMessage());
        }
    }
}

