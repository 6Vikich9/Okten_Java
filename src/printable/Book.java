package printable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Book implements Printable
{
    private String title;
    private String author;

    @Override
    public void print()
    {
        System.out.println("Book: " + title + ", author: " + author);
    }
}

