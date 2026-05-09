/*
 * Main Class
 * This program demonstrates the Factory Design Pattern by creating different Animal objects at runtime.
 */

public class Main {

  public static void main(String[] args) {

    // create factory object
    AnimalFactory animalFactory = new AnimalFactory();

    // create Kangaroo object
    Animal kangaroo = animalFactory.createAnimal("Kangaroo");
    kangaroo.create();

    // create Cheetah object
    Animal cheetah = animalFactory.createAnimal("Cheetah");
    cheetah.create();

    // create Lion object
    Animal lion = animalFactory.createAnimal("Lion");
    lion.create();
  }
}
