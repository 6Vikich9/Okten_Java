package cars;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
public class Car
{
    private String brand;
    private int power;
    private Driver owner;
    private int price;
    private int year;
}

