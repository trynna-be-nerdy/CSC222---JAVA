package classPackage;

import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/*
 * Required Garage members:
 *
 * public Garage(int numberOfSpaces)
 * public void displayCars()
 * public boolean hasCar(int spaceNumber)
 * public Car getCar(int spaceNumber)
 * public boolean parkCar(Car car)
 * public double addFuelToCar(int spaceNumber, double gallons)
 *
 * Parking spaces are numbered starting at 1.
 * getCar() removes and returns the selected car.
 * getCar() returns null when the selected space is empty.
 * parkCar() returns false when the garage is full.
 */
public class CarGarageDriver {

    private static final Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            String yesOrNo;

            do {
                System.out.println(
                        "Welcome to the Car and Garage program!");

                int parkingSize = readInt(
                        "Enter the number of parking spaces (1 to 10): ",
                        1, 10);

                Garage garage = new Garage(parkingSize);
                String menuChoice;

                do {
                    System.out.println();
                    garage.displayCars();
                    displayOptions();

                    System.out.print("Please select an option: ");
                    menuChoice = keyboard.nextLine()
                            .trim().toUpperCase(Locale.ROOT);

                    switch (menuChoice) {
                        case "A":
                            refuelCar(garage, parkingSize);
                            break;

                        case "B":
                            driveCar(garage, parkingSize);
                            break;

                        case "C":
                            if (garage.isFull()) {
                                System.out.println("Parking is full.");
                            } else if (garage.parkCar(createCar())) {
                                System.out.println(
                                        "The car was added to the garage.");
                            }
                            break;

                        case "Q":
                            System.out.println(
                                    "Thank you for using this garage!");
                            break;

                        default:
                            System.out.println("Invalid menu choice.");
                    }

                } while (!menuChoice.equals("Q"));

                yesOrNo = readChoice(
                        "Would you like to repeat this program? (y/n): ",
                        "YN");

            } while (yesOrNo.equals("Y"));

            System.out.println("Good-bye!");

        } catch (NoSuchElementException exception) {
            System.out.println("\nInput ended. Good-bye!");
        } finally {
            keyboard.close();
        }
    }

    private static void displayOptions() {
        System.out.println("A) Refuel a car");
        System.out.println("B) Get a car to drive");
        System.out.println("C) Add a car");
        System.out.println("Q) Quit this garage");
    }

    private static void refuelCar(Garage garage, int parkingSize) {
        int spaceNumber = readInt(
                "Enter the parking space number: ",
                1, parkingSize);

        if (!garage.hasCar(spaceNumber)) {
            System.out.println(
                    "There is no car in that parking space.");
            return;
        }

        double fuelToAdd = readPositiveDouble(
                "Enter the gallons of fuel to add (greater than 0): ");

        // Only Garage refuels the parked Car.
        double remainingFuel =
                garage.addFuelToCar(spaceNumber, fuelToAdd);

        if (remainingFuel < 0.0) {
            System.out.printf(
                    "The tank can take %.2f more gallons of fuel.%n",
                    -remainingFuel);

        } else if (remainingFuel > 0.0) {
            System.out.printf(
                    "The tank is full. You have %.2f gallons left.%n",
                    remainingFuel);

        } else {
            System.out.println(
                    "The tank is full and all the supplied fuel was used.");
        }
    }

    private static void driveCar(Garage garage, int parkingSize) {
        int spaceNumber = readInt(
                "Enter the parking space number: ",
                1, parkingSize);

        // getCar() also removes the car from its parking space.
        Car currentCar = garage.getCar(spaceNumber);

        if (currentCar == null) {
            System.out.println(
                    "There is no car in that parking space.");
            return;
        }

        double driveDistance = readPositiveDouble(
                "Enter the round-trip distance in miles (greater than 0): ");

        double driveSpeed = readPositiveDouble(
                "Enter the average speed in mph (greater than 0): ");

        currentCar.setUpTrip(driveSpeed, driveDistance);

        boolean returnedSafely = currentCar.driveCar();

        if (returnedSafely) {
            if (garage.parkCar(currentCar)) {
                System.out.printf(
                        "The car completed %.2f miles and returned to the garage.%n",
                        driveDistance);
            } else {
                System.out.println(
                        "The trip finished, but the garage is full.");
            }

        } else {
            System.out.println(currentCar);
            System.out.println(
                    "The car ran out of gas and was lost.");
        }
    }

    private static Car createCar() {
        String choice = readChoice(
                "Enter c to enter car information or r for a random car: ",
                "CR");

        if (choice.equals("R")) {
            return new Car();
        }

        int year = readInt(
                "Enter the year (1920 to 2021): ",
                1920, 2021);

        String make = readText("Enter the make: ");
        String model = readText("Enter the model: ");
        String color = readText("Enter the color: ");

        double fuelTankSize = readDoubleInRange(
                "Enter the tank size in gallons (8.0 to 34.99): ",
                8.0, 34.99);

        double optimalSpeed = readDoubleInRange(
                "Enter the optimal speed in mph (45.0 to 64.99): ",
                45.0, 64.99);

        double fuelEconomy = readDoubleInRange(
                "Enter the best fuel economy in MPG (15.0 to 54.99): ",
                15.0, 54.99);

        return new Car(
                color, make, model, year,
                fuelEconomy, fuelTankSize, optimalSpeed);
    }

    private static int readInt(
            String prompt, int minimum, int maximum) {

        while (true) {
            System.out.print(prompt);

            try {
                int value = Integer.parseInt(
                        keyboard.nextLine().trim());

                if (value >= minimum && value <= maximum) {
                    return value;
                }

            } catch (NumberFormatException exception) {
                // Invalid input: ask again.
            }

            System.out.printf(
                    "Enter a whole number from %d to %d.%n",
                    minimum, maximum);
        }
    }

    private static double readDoubleInRange(
            String prompt, double minimum, double maximum) {

        while (true) {
            System.out.print(prompt);

            try {
                double value = Double.parseDouble(
                        keyboard.nextLine().trim());

                if (Double.isFinite(value)
                        && value >= minimum
                        && value <= maximum) {

                    return value;
                }

            } catch (NumberFormatException exception) {
                // Invalid input: ask again.
            }

            System.out.printf(
                    "Enter a number from %.2f to %.2f.%n",
                    minimum, maximum);
        }
    }

    private static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                double value = Double.parseDouble(
                        keyboard.nextLine().trim());

                if (Double.isFinite(value) && value > 0.0) {
                    return value;
                }

            } catch (NumberFormatException exception) {
                // Invalid input: ask again.
            }

            System.out.println(
                    "Enter a number greater than zero.");
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);

            String value = keyboard.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Please enter a value.");
        }
    }

    private static String readChoice(
            String prompt, String allowedChoices) {

        while (true) {
            String choice = readText(prompt)
                    .toUpperCase(Locale.ROOT);

            if (choice.length() == 1
                    && allowedChoices.contains(choice)) {

                return choice;
            }

            System.out.println(
                    "Please enter one of these choices: "
                            + allowedChoices);
        }
    }
}