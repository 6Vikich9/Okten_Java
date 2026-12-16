import java.util.ArrayList;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        List<Post> posts = new ArrayList<>();
        posts.add(new Post(1, 1, "First post", "Text first post"));
        posts.add(new Post(1, 2, "Second post", "Text second post"));
        posts.add(new Post(1, 3, "Third post", "Text third post"));
        posts.add(new Post(2, 4, "Fourth post", "Text fourth post"));
        posts.add(new Post(2, 5, "Fifth post", "Text fifth post"));

        for (Post post : posts)
        {
            System.out.println(post);
        }

        List<Comment> comments = new ArrayList<>();
        comments.add(new Comment(1, 1, "Vasya", "vasya@example.com", "Cool post!"));
        comments.add(new Comment(1, 2, "Petya", "petya@example.com", "Wowwww!"));
        comments.add(new Comment(2, 3, "Oleg", "oleg@example.com", "Good"));
        comments.add(new Comment(2, 4, "Ivan", "ivan@example.com", "I have a question"));
        comments.add(new Comment(3, 5, "Maria", "maria@example.com", "Amazing"));

        for (Comment comment : comments)
        {
            System.out.println(comment);
        }

        Book book = new Book("Oleg and Maria", "Juanfer Habertins", 2018, 350);
        Dog dog = new Dog("Rudolph", "doberman", 7, 48.5);
        Car car = new Car("Audi", "R8", 2025, "black");

        System.out.println(book);
        System.out.println(dog);
        System.out.println(car);
    }
}
