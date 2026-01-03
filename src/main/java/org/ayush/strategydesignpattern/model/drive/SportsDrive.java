package org.ayush.strategydesignpattern.model.drive;

import org.ayush.strategydesignpattern.strategy.DriveStrategy;

public class SportsDrive implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Sports Driving...");
    }
}
