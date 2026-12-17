package zooclub;

public class Main
{
    public static void main(String[] args)
    {
        ZooClub zooClub = new ZooClub();
        Person vikich = new Person("Vikich", 21);
        Person max = new Person("Max", 24);
        Pet cat = new Pet("cat", "Ares");
        Pet dog = new Pet("dog", "Rudolph");
        Pet parrot = new Pet("parrot", "Prosha");

        zooClub.addPerson(vikich);
        zooClub.addPerson(max);
        zooClub.addPet(vikich, cat);
        zooClub.addPet(vikich, dog);
        zooClub.addPet(max, cat);
        zooClub.addPet(max, parrot);
        zooClub.print();

        zooClub.removePet(vikich, dog);
        zooClub.print();

        zooClub.removePetFromAll(cat);
        zooClub.print();

        zooClub.removePerson(max);
        zooClub.print();
    }
}

