package org.ayush.strategydesignpattern.model.vehicle;

import org.ayush.strategydesignpattern.strategy.DriveStrategy;

public class Vehicle {
    DriveStrategy driveStrategy;

    public Vehicle(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }

    public void drive(){
        System.out.print("Driving with " + this.getClass().getSimpleName() + " -> ");
        driveStrategy.drive();
    }
}
