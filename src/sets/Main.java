package sets;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Main
{
    public static void main(String[] args)
    {
        String[] names = {"vasya", "olya", "petya", "ira", "kolya", "anna", "max", "kate", "oleh", "vika"};
        String[] titles = {"java", "js", "c++", "python", "sql"};
        List<Person> people = new ArrayList<>();

        for (int i = 0; i < 10; i++)
        {
            List<Skill> skills = new ArrayList<>();
            for (int j = 0; j <= i % 5; j++)
            {
                skills.add(new Skill(titles[j], j + 1));
            }
            Gender gender = i % 2 == 0 ? Gender.MALE : Gender.FEMALE;
            people.add(new Person(i + 1, names[i], "pupkin", names[i] + "@asd.com", 20 + i,
                    gender, skills, new Car("toyota", 2021, 250)));
        }

        Set<Person> hashSet = new HashSet<>(people);
        for (Person person : hashSet)
        {
            System.out.println(person);
        }

        hashSet.removeIf(person -> person.getGender() == Gender.MALE);
        System.out.println("Without man");
        hashSet.forEach(System.out::println);

        Set<Person> treeSet = new TreeSet<>(
                Comparator.comparingInt((Person p) -> p.getSkills().size())
                        .thenComparingInt(Person::getId));
        treeSet.addAll(people);
        System.out.println("--- TreeSet by number of warehouses");
        treeSet.forEach(System.out::println);
    }
}
