package org.ayush.strategydesignpattern.model.vehicle;

import org.ayush.strategydesignpattern.strategy.DriveStrategy;

public class PassengerVehicle extends Vehicle {
    public PassengerVehicle(DriveStrategy driveStrategy) {
        super(driveStrategy);
    }
}
