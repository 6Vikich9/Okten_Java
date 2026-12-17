package courses;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Course
{
    private int id;
    private String name;
    private List<Student> students;

    public Course(int id, String name)
    {
        this.id = id;
        this.name = name;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student)
    {
        students.add(student);
    }
}

