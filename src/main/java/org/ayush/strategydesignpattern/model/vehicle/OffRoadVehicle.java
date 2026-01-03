package org.ayush.strategydesignpattern.model.vehicle;

import org.ayush.strategydesignpattern.strategy.DriveStrategy;

public class OffRoadVehicle extends Vehicle {
    public OffRoadVehicle(DriveStrategy driveStrategy) {
        super(driveStrategy);
    }
}
