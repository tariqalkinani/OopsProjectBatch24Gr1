package ZooEcosystemSimulation;

public class AnimalTester {
    public static void main(String[] args) {

        Animal lion = new Lion("Simba",12,"lion");
        Animal elephant = new Elephant("dumbo",10,"elephant");
        Animal parrot = new Parrot("Polly", 2,"parrot");
        Animal eagle = new Eagle("Aquila", 4,"eagle");

        Animal [] animals = {lion,elephant,parrot,eagle};
        for (Animal animal:animals){
            animal.displayInformation();
            animal.sleep();
            animal.makeSound();
            animal.eat();
            System.out.println();
        }
    }
}

