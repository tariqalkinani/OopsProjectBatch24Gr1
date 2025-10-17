package ZooEcosystemSimulation;

public class Parrot extends Birds{

    public Parrot(String name, int age, String species) {
        super(name, age, species);
    }

    @Override
    public void eat() {
        System.out.println(name+" eat seeds and fruits.");
    }

    @Override
    public void makeSound() {
        System.out.println(name+ " mimics human speech");
    }

    @Override
    public void displayInformation() {
        System.out.println("parrot-> Name: " + name + ", Age: " + age + " , Animal: " + species);
    }
}
