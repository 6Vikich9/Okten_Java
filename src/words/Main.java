package words;

import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main
{
    public static void main(String[] args)
    {
        List<String> words = new ArrayList<>(List.of(
                "apple", "cat", "house", "sun", "river", "hedgehog", "forest", "window", "banana",
                "button", "peace", "cloud", "book", "juice", "pencil", "raccoon", "beetle"));

        words.sort(Collator.getInstance(Locale.ENGLISH));
        System.out.println("Alphabetical order: " + words);

        List<String> shortWords = words.stream()
                .filter(word -> word.length() < 4)
                .toList();
        System.out.println("Shorter than 4 characters: " + shortWords);
    }
}


