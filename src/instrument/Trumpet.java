package instrument;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Trumpet implements Instrument
{
    private double diameter;

    @Override
    public void play()
    {
        System.out.println("The trumpet is playing, diameter: " + diameter + " sm");
    }
}

