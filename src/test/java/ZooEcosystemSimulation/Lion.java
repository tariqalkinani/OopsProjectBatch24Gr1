package ZooEcosystemSimulation;

public  class Lion extends Mammal {

    public Lion(String name, int age, String species) {
        super(name, age, species);
    }

    public void eat() {
        System.out.println(name + " are carnivorous.");
    }

    public void makeSound() {
        System.out.println(name + " roars loudly.");
    }

    public void displayInformation() {
        System.out.println("Lion-> Name: " + name + ", Age: " + age + " , Animal: " + species);
    }
}
