package read;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main
{
    public static void main(String[] args)
    {
        try
        {
            String text = Files.readString(Path.of("src/read/text.txt"));
            System.out.println(text);
        }
        catch (IOException e)
        {
            System.out.println("Unable to read the file: " + e.getMessage());
        }
    }
}
