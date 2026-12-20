package classPackage;

/*
 * Garage holds Car objects in a Car[] (not an ArrayList).
 * Parking spaces are numbered starting at 1 for the user.
 * User talks to Garage, Garage talks to Car.
 */
public class Garage {

  private final Car[] parking;

  public Garage(int pNumberOfSpaces) {
    parking = new Car[pNumberOfSpaces];
  }

  public int getNumberOfSpaces() {
    return parking.length;
  }

  private boolean isValidSpace(int pSpaceNumber) {
    return pSpaceNumber >= 1 && pSpaceNumber <= parking.length;
  }

  public boolean hasCar(int pSpaceNumber) {
    return isValidSpace(pSpaceNumber) && parking[pSpaceNumber - 1] != null;
  }

  public boolean isFull() {
    for (Car car : parking) {
      if (car == null) {
        return false;
      }
    }
    return true;
  }

  public boolean isEmpty() {
    for (Car car : parking) {
      if (car != null) {
        return false;
      }
    }
    return true;
  }

  // Shows every parked car, or a message if the garage is empty.
  public void displayCars() {
    if (isEmpty()) {
      System.out.println("There are no cars currently in the garage.");
      return;
    }

    for (int i = 0; i < parking.length; i++) {
      if (parking[i] != null) {
        System.out.printf("Space %d: %s%n", i + 1, parking[i]);
      }
    }
  }

  // Parks the car in the first empty space. Returns false if full or null.
  public boolean parkCar(Car pCar) {
    if (pCar == null) {
      return false;
    }

    for (int i = 0; i < parking.length; i++) {
      if (parking[i] == null) {
        parking[i] = pCar;
        return true;
      }
    }
    return false;
  }

  // Removes the car from its space and hands it to the caller.
  // Returns null if the space number is invalid or the space is empty.
  public Car getCar(int pSpaceNumber) {
    if (!hasCar(pSpaceNumber)) {
      return null;
    }

    Car car = parking[pSpaceNumber - 1];
    parking[pSpaceNumber - 1] = null;
    return car;
  }

  // Refuels the car in the given space (see Car.addFuelToTank for the
  // meaning of the return value). Returns 0.0 if there is no car there.
  public double addFuelToCar(int pCarSpace, double pFuelToAdd) {
    if (!hasCar(pCarSpace)) {
      return 0.0;
    }

    return parking[pCarSpace - 1].addFuelToTank(pFuelToAdd);
  }
}
