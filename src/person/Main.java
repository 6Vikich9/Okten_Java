package person;

import java.util.ArrayList;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        List<Skill> skills = new ArrayList<>();
        skills.add(new Skill("java", 10));
        skills.add(new Skill("js", 10));
        skills.add(new Skill("c++", 10));

        Car car = new Car("toyota", 2021, 250);
        Person person = new Person(1, "vasya", "pupkin", "asd@asd.com", 31, Gender.MALE, skills, car);

        System.out.println(person);
    }
}
