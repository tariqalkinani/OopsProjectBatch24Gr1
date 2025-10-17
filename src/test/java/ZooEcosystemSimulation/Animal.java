package ZooEcosystemSimulation;

public abstract class Animal implements AnimalBehavior {

    public String name;
    public int age;
    public String species;

    public Animal(String name, int age, String species) {
        this.name = name;
        this.age = age;
        this.species = species;
    }

    @Override
    public void sleep() {
        System.out.println(name + "  is sleeping  peacefully.");
    }

    public abstract void displayInformation();
}
