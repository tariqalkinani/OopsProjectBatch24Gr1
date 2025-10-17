package ZooEcosystemSimulation;

public class Birds extends Animal{

    public Birds(String name, int age, String species) {
        super(name, age, species);
    }

    @Override
    public void eat() {
        System.out.println("Birds eat flesh.");
    }

    @Override
    public void makeSound() {
        System.out.println("Birds make sound like chichi chi");
    }

    @Override
    public void displayInformation() {
        System.out.println("Name: "+name+", Age: "+age+" , Animal: "+species);

    }
}
