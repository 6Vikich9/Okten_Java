package car;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Car
{
    private String model;
    private int year;
    private Engine engine;
    private Driver driver;

    public Car(String model, int year, double volume, int power, Driver driver)
    {
        this.model = model;
        this.year = year;
        this.engine = new Engine(volume, power);
        this.driver = driver;
    }
}


