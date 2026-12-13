import java.util.Scanner;

/*
 * Sebastian
 * December 13, 2026
 * Energy Needed to Heat Water
 *
 * Purpose: Calculate the energy needed to heat water
 * based on its mass and initial and final temperatures.
 */

public class WaterEnergy {

    public static void main(String[] args) {

        // Create a Scanner to get input from the user.
        Scanner input = new Scanner(System.in);

        // Declare variables for water mass and temperatures.
        double waterMass;
        double initialTemperature;
        double finalTemperature;
        double energy;

        // Ask the user to enter the amount of water.
        System.out.print("Enter the amount of water in kilograms: ");
        waterMass = input.nextDouble();

        // Ask the user for the initial temperature.
        System.out.print("Enter the initial temperature in Celsius: ");
        initialTemperature = input.nextDouble();

        // Ask the user for the final temperature.
        System.out.print("Enter the final temperature in Celsius: ");
        finalTemperature = input.nextDouble();

        // Calculate the energy needed to heat the water.
        energy = waterMass * (finalTemperature - initialTemperature) * 4184;

        // Display the calculated energy in joules.
        System.out.println("The energy needed for heating the water is "
                + energy + " Joules.");

        // Close the Scanner.
        input.close();
    }
}
