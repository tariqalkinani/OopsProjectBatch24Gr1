package ZooEcosystemSimulation;

public class Eagle extends Birds{
    public Eagle(String name, int age, String species) {
        super(name, age, species);
    }

    @Override
    public void eat() {
        System.out.println(name+" eat fish and small animals.");
    }

    @Override
    public void makeSound() {
        System.out.println(name+" screeches sharply");
    }

    @Override
    public void displayInformation() {
        System.out.println("eagle-> Name: " + name + ", Age: " + age + " , Animal: " + species);

    }
}
