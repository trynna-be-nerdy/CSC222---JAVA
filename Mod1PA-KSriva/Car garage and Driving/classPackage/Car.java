package classPackage;

/*
 * Car class for the Car / Garage project.
 *
 * Constants (final): make, model, year, fuel tank size, best fuel economy,
 * optimal speed. Everything else (color, fuel level, odometers, trip data)
 * changes while the car is used.
 */
public class Car {

  private static double FUEL_EPSILON = 0.1;
  private static double MINIMUM_MPG = 3.0;

  // Used by the no-argument constructor to build a random car.
  private static final String[] COLORS = {
      "Red", "Blue", "Yellow", "Gold", "Magenta", "Green", "Black", "White" };
  private static final String[] MAKES = {
      "Ford", "Chevrolet", "Opel", "Lotus" };
  // MODELS[i] holds the models that belong to MAKES[i].
  private static final String[][] MODELS = {
      { "F350", "Mustang", "Focus" },
      { "El Camino", "SSR", "Corvette" },
      { "Kaddet", "Tigra", "Astra" },
      { "Evija", "Evora", "Elise" } };

  // Constants
  private String make;
  private String model;
  private int year;
  private double fuelTankSize;
  private double bestFuelEconomy;
  private double optimalSpeed;

  // State that changes
  private String color;
  private double fuelLevel;
  private double odometer;
  private double tripOdometer;
  private double tripSpeed;
  private double tripDistance;

  // Random car.
  public Car() {
    int makeIndex = (int) (Math.random() * MAKES.length);

    make = MAKES[makeIndex];
    model = MODELS[makeIndex][(int) (Math.random() * MODELS[makeIndex].length)];
    color = COLORS[(int) (Math.random() * COLORS.length)];
    year = 1920 + (int) (Math.random() * 102); // 1920 - 2021
    fuelTankSize = randomHundredths(800, 3499); // 8.00 - 34.99
    bestFuelEconomy = randomHundredths(1500, 5499); // 15.00 - 54.99
    optimalSpeed = randomHundredths(4500, 6499); // 45.00 - 64.99

    setStartingState();
  }

  // NOTE: the argument order matches how CarTester calls it:
  // (color, make, model, year, fuelEconomy, tankSize, optimalSpeed)
  public Car(String pColor, String pMake, String pModel, int pYear,
      double pFuelEconomy, double pTankSize, double pOptimalSpeed) {
    color = pColor;
    make = pMake;
    model = pModel;
    year = pYear;
    bestFuelEconomy = pFuelEconomy;
    fuelTankSize = pTankSize;
    optimalSpeed = pOptimalSpeed;

    setStartingState();
  }

  // Random odometer (0.0 - 5.99), random fuel in the tank, trip odometer 0.
  private void setStartingState() {
    odometer = randomHundredths(0, 599);
    tripOdometer = 0.0;
    fuelLevel = Math.round(Math.random() * fuelTankSize * 100.0) / 100.0;
    tripSpeed = 0.0;
    tripDistance = 0.0;
  }

  /**
   * Adds fuel to the tank.
   *
   * @return negative number = room still left in the tank,
   *         positive number = fuel that did not fit,
   *         0 = the tank was just filled
   */
  public double addFuelToTank(double pFuelToAdd) {
    double combined = fuelLevel + pFuelToAdd;
    double difference = combined - fuelTankSize;

    if (Math.abs(difference) < FUEL_EPSILON) {
      fuelLevel = fuelTankSize;
      return 0.0;
    }

    if (difference > 0.0) {
      fuelLevel = fuelTankSize;
      return difference;
    }

    fuelLevel = combined;
    return difference;
  }

  public void setUpTrip(double pSpeed, double pDistance) {
    tripSpeed = pSpeed;
    tripDistance = pDistance;
  }

  /**
   * Drives the trip set up with setUpTrip().
   * Gas mileage is best at the optimal speed and drops the further the
   * speed is from it (never below MINIMUM_MPG).
   *
   * @return true if the car finished the trip, false if it ran out of fuel
   */
  public boolean driveCar() {
    double speedDifference = Math.abs(tripSpeed - optimalSpeed);
    double actualMpg = 0.0;

    // Piecewise: slower than optimal loses efficiency more gently than faster.
    if (tripSpeed < optimalSpeed) {
      actualMpg = bestFuelEconomy / (1.0 + speedDifference / 30.0);
    } else {
      actualMpg = bestFuelEconomy / (1.0 + speedDifference / 20.0);
    }

    if (actualMpg < MINIMUM_MPG) {
      actualMpg = MINIMUM_MPG;
    }

    double fuelNeeded = tripDistance / actualMpg;
    double distanceDriven = 0.0;
    boolean didNotRunOutOfFuel = true;

    if (fuelNeeded <= fuelLevel) {
      distanceDriven = tripDistance;
      fuelLevel = fuelLevel - fuelNeeded;
    } else {
      distanceDriven = fuelLevel * actualMpg;
      fuelLevel = 0.0;
      didNotRunOutOfFuel = false;
    }

    odometer = odometer + distanceDriven;
    tripOdometer = tripOdometer + distanceDriven;

    tripSpeed = 0.0;
    tripDistance = 0.0;

    return didNotRunOutOfFuel;
  }

  public double getTripOdometer() {
    return Math.round(tripOdometer * 10.0) / 10.0;
  }

  public void clearTripOdometer() {
    tripOdometer = 0.0;
  }

  public double getOdometer() {
    return Math.round(odometer * 10.0) / 10.0;
  }

  public double getFuelLevel() {
    return fuelLevel;
  }

  public double getFuelTankSize() {
    return fuelTankSize;
  }

  public String getMake() {
    return make;
  }

  public String getModel() {
    return model;
  }

  public int getYear() {
    return year;
  }

  public String getColor() {
    return color;
  }

  public void setColor(String pColor) {
    color = pColor;
  }

  public double getFuelEconomy() {
    return bestFuelEconomy;
  }

  public double getOptimalSpeed() {
    return optimalSpeed;
  }

  // Overload (not override) of equals: same year, make and model.
  // equals(Object) is inherited and still compares references.
  public boolean equals(Car pCarObject) {
    boolean sameCar = false;

    if (pCarObject != null) {
      if (year == pCarObject.year
          && make.equals(pCarObject.make)
          && model.equals(pCarObject.model)) {
        sameCar = true;
      }
    }

    return sameCar;
  }

  @Override
  public String toString() {
    return String.format(
        "%d, %s, %s, %s, with %.2f gallons of gas in the tank, "
            + "%.2f miles on the odometer, and %.2f miles on the trip odometer.",
        year, color, make, model, fuelLevel, odometer, tripOdometer);
  }

  // Example: 800 through 3499 produces 8.00 through 34.99.
  private static double randomHundredths(int pMinimum, int pMaximum) {
    int randomNumber = pMinimum
        + (int) (Math.random() * (pMaximum - pMinimum + 1));

    return randomNumber / 100.0;
  }
}
