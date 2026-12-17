package printable;

public class Main
{
    public static void main(String[] args)
    {
        Printable[] items =
        {
                new Book("Pink Pig", "Zainder Qwertailik"),
                new Magazine("Vogue", 5),
                new Book("Pink Pig 2", "Zainder Qwertailik"),
                new Magazine("The Economist", 12)
        };

        for (Printable item : items)
        {
            item.print();
        }
    }
}