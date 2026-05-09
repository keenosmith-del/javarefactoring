/*
 * AnimalFactory Class
 * This class uses the Factory Design Pattern to create Animal objects based on user input.
 */

public class AnimalFactory {

  /*
   * creates and returns an Animal object
   * depending on the provided animal type.
   */
  public Animal createAnimal(String animalType) {

    // check if input is null
    if (animalType == null) {
      return null;
    }

    // create a Kangaroo object
    if (animalType.equalsIgnoreCase("Kangaroo")) {
      return new Kangaroo();
    }

    // create a Cheetah object
    else if (animalType.equalsIgnoreCase("Cheetah")) {
      return new Cheetah();
    }

    // create a Lion object
    else if (animalType.equalsIgnoreCase("Lion")) {
      return new Lion();
    }

    // return null if no match is found
    return null;
  }
}
