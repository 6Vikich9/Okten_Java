package users;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        List<User> users = new ArrayList<>(List.of(
                new User("Vikich", 21), new User("Max", 24), new User("Oleg", 56),
                new User("Alex", 29), new User("Ivan", 34)));

        users.sort(Comparator.comparingInt(User::getAge));
        print("Age by height", users);

        users.sort(Comparator.comparingInt(User::getAge).reversed());
        print("Age by decreasing", users);

        users.sort(Comparator.comparingInt((User u) -> u.getName().length()));
        print("Name length by height", users);

        users.sort(Comparator.comparingInt((User u) -> u.getName().length()).reversed());
        print("Name length by decreasing", users);
    }

    private static void print(String title, List<User> users)
    {
        System.out.println(title);
        users.forEach(System.out::println);
    }
}
