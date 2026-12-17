package cars;

import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        List<Car> cars = List.of(
                new Car("Toyota", 130, new Driver("Olya", 27, 3), 20000, 2020),
                new Car("BMW", 250, new Driver("Maksym", 35, 12), 45000, 2022),
                new Car("Audi", 190, new Driver("Iryna", 22, 2), 33000, 2019),
                new Car("Ford", 120, new Driver("Petro", 41, 20), 15000, 2017),
                new Car("Mazda", 165, new Driver("Anna", 30, 4), 24000, 2021),
                new Car("Honda", 150, new Driver("Oleh", 26, 6), 22000, 2020),
                new Car("Kia", 100, new Driver("Vika", 19, 1), 14000, 2018),
                new Car("Skoda", 110, new Driver("Taras", 45, 4), 18000, 2023));

        System.out.println("Repairing half of the car fleet");
        cars.stream()
                .limit(cars.size() / 2)
                .forEach(car -> car.setPower((int) Math.round(car.getPower() * 1.1)));
        cars.forEach(System.out::println);

        System.out.println("Professional development courses");
        cars.stream()
                .map(Car::getOwner)
                .filter(d -> d.getExperience() < 5 && d.getAge() > 25)
                .forEach(d -> d.setExperience(d.getExperience() + 1));
        cars.stream().map(Car::getOwner).forEach(System.out::println);

        int total = cars.stream().mapToInt(Car::getPrice).sum();
        System.out.println("Total value of all cars: " + total);
    }
}

