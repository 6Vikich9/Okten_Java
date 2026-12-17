package instrument;

public class Main
{
    public static void main(String[] args)
    {
        Instrument[] instruments =
        {
                new Guitar(6),
                new Drum(14),
                new Trumpet(12.3)
        };

        for (Instrument instrument : instruments)
        {
            instrument.play();
        }
    }
}
