package zooclub;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ZooClub
{
    private Map<Person, List<Pet>> club = new HashMap<>();

    public void addPerson(Person person)
    {
        club.putIfAbsent(person, new ArrayList<>());
    }

    public void addPet(Person person, Pet pet)
    {
        addPerson(person);
        club.get(person).add(pet);
    }

    public void removePet(Person person, Pet pet)
    {
        List<Pet> pets = club.get(person);
        if (pets != null)
        {
            pets.remove(pet);
        }
    }

    public void removePerson(Person person)
    {
        club.remove(person);
    }

    public void removePetFromAll(Pet pet)
    {
        club.values().forEach(pets -> pets.removeIf(p -> p.equals(pet)));
    }

    public void print() {
        System.out.println("Zoo club");
        club.forEach((person, pets) -> System.out.println(person + " - " + pets));
    }
}

