package printable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Magazine implements Printable
{
    private String title;
    private int issue;

    @Override
    public void print()
    {
        System.out.println("Magazine: " + title + ", Release № " + issue);
    }
}

