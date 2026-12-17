package instrument;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Guitar implements Instrument
{
    private int stringCount;

    @Override
    public void play()
    {
        System.out.println("The guitar is playing, number of strings: " + stringCount);
    }
}

