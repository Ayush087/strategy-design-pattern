package org.ayush.strategydesignpattern.model.vehicle;

import org.ayush.strategydesignpattern.strategy.DriveStrategy;

public class SportsVehicle extends Vehicle {

    public SportsVehicle(DriveStrategy driveStrategy) {
        super(driveStrategy);
    }
}
