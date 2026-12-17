package car;

public class Main
{
    public static void main(String[] args)
    {
        Driver driver = new Driver("Vikich", 100);
        Car car = new Car("Audi R8", 2024, 5.2, 620, driver);

        System.out.println(car);
    }
}
