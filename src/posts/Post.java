package posts;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Post
{
    private int userId;
    private int id;
    private String title;
    private String body;
    private List<Comment> comments;

    public Post(int userId, int id, String title, String body)
    {
        this.userId = userId;
        this.id = id;
        this.title = title;
        this.body = body;
        this.comments = new ArrayList<>();
    }

    public void addComment(Comment comment)
    {
        comments.add(comment);
    }
}

