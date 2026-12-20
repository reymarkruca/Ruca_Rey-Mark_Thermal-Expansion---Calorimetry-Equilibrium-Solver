/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reymarkrucathermalproject;

import java.util.Scanner;
/**
 *
 * @author Rey Mark S. Ruca
 */
public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println(" THERMAL EXPANSION & CALORIMETRY");
        System.out.println("          REY MARK RUCA");
        System.out.println("====================================");

        System.out.println("\nCALORIMETRY INPUTS");

        System.out.print("Enter hot mass (kg): ");
        double hotMass = input.nextDouble();

        System.out.print("Enter hot specific heat: ");
        double hotHeat = input.nextDouble();

        System.out.print("Enter hot temperature: ");
        double hotTemp = input.nextDouble();

        System.out.print("Enter cold mass (kg): ");
        double coldMass = input.nextDouble();

        System.out.print("Enter cold specific heat: ");
        double coldHeat = input.nextDouble();

        System.out.print("Enter cold temperature: ");
        double coldTemp = input.nextDouble();

        System.out.println("\nTHERMAL EXPANSION INPUTS");

        System.out.print("Enter expansion coefficient: ");
        double alpha = input.nextDouble();

        System.out.print("Enter original length: ");
        double length = input.nextDouble();

        System.out.print("Enter temperature change: ");
        double deltaTemp = input.nextDouble();

        ThermalCalorimetrySolver solver =
            new ThermalCalorimetrySolver(
                hotMass, hotHeat, hotTemp,
                coldMass, coldHeat, coldTemp,
                alpha, length, deltaTemp
            );

        System.out.println("\n===== CALORIMETRY RESULTS =====");

        System.out.printf("Hot heat capacity: %.2f J/°C%n",
            solver.calculateHotHeatCapacity());

        System.out.printf("Cold heat capacity: %.2f J/°C%n",
            solver.calculateColdHeatCapacity());

        System.out.printf("Equilibrium temperature: %.2f °C%n",
            solver.calculateEquilibriumTemperature());

        System.out.printf("Heat lost: %.2f J%n",
            solver.calculateHeatLostByHotObject());

        System.out.printf("Heat gained: %.2f J%n",
            solver.calculateHeatGainedByColdObject());

        System.out.println("\n===== EXPANSION RESULTS =====");

        System.out.printf("Change in length: %.6f m%n",
            solver.calculateLengthChange());

        System.out.printf("Final length: %.6f m%n",
            solver.calculateFinalLength());

        double[] temperatures = {
            coldTemp - 10,
            coldTemp,
            coldTemp + 10,
            coldTemp + 20,
            coldTemp + 30
        };

        System.out.println("\n===== PARAMETRIC SWEEP =====");

        for (double temp : temperatures) {

            double result =
                solver.calculateEquilibriumForColdTemperature(temp);

            System.out.printf(
                "Cold Temp: %.2f °C | Equilibrium: %.2f °C%n",
                temp, result
            );
        }

        System.out.println("\nProgram completed!");
        System.out.println("Thank you - Rey Mark Ruca");

        input.close();
    }
}
