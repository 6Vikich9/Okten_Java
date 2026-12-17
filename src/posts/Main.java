package posts;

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

        List<Comment> comments = new ArrayList<>();
        comments.add(new Comment(1, 1, "Vasya", "vasya@example.com", "Cool post!"));
        comments.add(new Comment(1, 2, "Petya", "petya@example.com", "Wowwww!"));
        comments.add(new Comment(2, 3, "Oleg", "oleg@example.com", "Good"));
        comments.add(new Comment(2, 4, "Ivan", "ivan@example.com", "I have a question"));
        comments.add(new Comment(3, 5, "Maria", "maria@example.com", "Amazing"));

        for (Post post : posts)
        {
            for (Comment comment : comments)
            {
                if (comment.getPostId() == post.getId())
                {
                    post.addComment(comment);
                }
            }
        }

        for (Post post : posts) {
            System.out.println(post);
        }
    }
}

