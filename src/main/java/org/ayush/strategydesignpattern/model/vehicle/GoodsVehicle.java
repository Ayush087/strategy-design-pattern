package org.ayush.strategydesignpattern.model.vehicle;

import org.ayush.strategydesignpattern.strategy.DriveStrategy;

public class GoodsVehicle extends Vehicle {
    public GoodsVehicle(DriveStrategy driveStrategy) {
        super(driveStrategy);
    }
}
