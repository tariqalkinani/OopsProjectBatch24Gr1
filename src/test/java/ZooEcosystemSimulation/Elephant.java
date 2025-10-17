package ZooEcosystemSimulation;

public class Elephant extends Mammal{

    public Elephant(String name, int age, String species) {
        super(name,age,species);
    }

    public void eat(){
        System.out.println(name+" eat plants.");
    }

    public void makeSound(){
        System.out.println(name+" trumpets loudly!");
    }
    public void displayInformation(){
        System.out.println("elephant-> Name: " + name + ", Age: " + age + " , Animal: " + species);
    }
}
