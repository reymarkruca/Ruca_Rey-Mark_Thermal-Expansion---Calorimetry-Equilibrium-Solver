/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reymarkrucathermalproject;

/**
 *
 * @author Rey Mark S. Ruca
 */
public class ThermalCalorimetrySolver {

    private double hotMass;
    private double hotSpecificHeat;
    private double hotInitialTemp;

    private double coldMass;
    private double coldSpecificHeat;
    private double coldInitialTemp;

    private double expansionCoefficient;
    private double originalLength;
    private double temperatureChange;

    public ThermalCalorimetrySolver() {
        this(1.0, 4186, 80, 1.0, 4186, 20,
             0.000012, 1.0, 60);
    }

    public ThermalCalorimetrySolver(double hotMass,
            double hotSpecificHeat, double hotInitialTemp,
            double coldMass, double coldSpecificHeat,
            double coldInitialTemp, double expansionCoefficient,
            double originalLength, double temperatureChange) {

        setHotMass(hotMass);
        setHotSpecificHeat(hotSpecificHeat);
        setHotInitialTemp(hotInitialTemp);
        setColdMass(coldMass);
        setColdSpecificHeat(coldSpecificHeat);
        setColdInitialTemp(coldInitialTemp);
        setExpansionCoefficient(expansionCoefficient);
        setOriginalLength(originalLength);
        setTemperatureChange(temperatureChange);
    }

    public void setHotMass(double value) {
        hotMass = value > 0 ? value : 1.0;
    }

    public void setHotSpecificHeat(double value) {
        hotSpecificHeat = value > 0 ? value : 4186;
    }

    public void setHotInitialTemp(double value) {
        hotInitialTemp = value >= -273.15 ? value : 80;
    }

    public void setColdMass(double value) {
        coldMass = value > 0 ? value : 1.0;
    }

    public void setColdSpecificHeat(double value) {
        coldSpecificHeat = value > 0 ? value : 4186;
    }

    public void setColdInitialTemp(double value) {
        coldInitialTemp = value >= -273.15 ? value : 20;
    }

    public void setExpansionCoefficient(double value) {
        expansionCoefficient = value >= 0 ? value : 0.000012;
    }

    public void setOriginalLength(double value) {
        originalLength = value > 0 ? value : 1.0;
    }

    public void setTemperatureChange(double value) {
        temperatureChange = value >= 0 ? value : 60;
    }

    public double getHotMass() {
        return hotMass;
    }

    public double getColdMass() {
        return coldMass;
    }

    public double getHotInitialTemp() {
        return hotInitialTemp;
    }

    public double getColdInitialTemp() {
        return coldInitialTemp;
    }

    public double calculateHotHeatCapacity() {
        return hotMass * hotSpecificHeat;
    }

    public double calculateColdHeatCapacity() {
        return coldMass * coldSpecificHeat;
    }

    public double calculateEquilibriumTemperature() {
        double hot = calculateHotHeatCapacity();
        double cold = calculateColdHeatCapacity();

        return (hot * hotInitialTemp +
                cold * coldInitialTemp) / (hot + cold);
    }

    public double calculateHeatLostByHotObject() {
        return calculateHotHeatCapacity() *
                (hotInitialTemp - calculateEquilibriumTemperature());
    }

    public double calculateHeatGainedByColdObject() {
        return calculateColdHeatCapacity() *
                (calculateEquilibriumTemperature() - coldInitialTemp);
    }

    public double calculateLengthChange() {
        return expansionCoefficient *
                originalLength * temperatureChange;
    }

    public double calculateFinalLength() {
        return originalLength + calculateLengthChange();
    }

    public double calculateEquilibriumForColdTemperature(double temp) {
        if (temp < -273.15) {
            return Double.NaN;
        }

        double hot = calculateHotHeatCapacity();
        double cold = calculateColdHeatCapacity();

        return (hot * hotInitialTemp + cold * temp)
                / (hot + cold);
    }
}