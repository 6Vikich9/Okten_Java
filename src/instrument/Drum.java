package instrument;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Drum implements Instrument
{
    private double size;

    @Override
    public void play()
    {
        System.out.println("The drum is playing, size: " + size + " inches");
    }
}

