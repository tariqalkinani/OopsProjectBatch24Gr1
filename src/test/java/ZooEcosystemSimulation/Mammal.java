package ZooEcosystemSimulation;

public class Mammal extends Animal {

    public Mammal(String name, int age, String species) {
        super(name, age, species);
    }

    @Override
    public void eat() {
        System.out.println("mammals eat grasses.");
    }

    @Override
    public void makeSound() {
        System.out.println("Mammals are making low bit sound.");
    }

    @Override
    public void displayInformation() {
        System.out.println("Name: " + name + ", Age: " + age + " , Animal: " + species);
    }
}
