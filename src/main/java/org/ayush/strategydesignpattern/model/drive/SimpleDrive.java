package org.ayush.strategydesignpattern.model.drive;

import org.ayush.strategydesignpattern.strategy.DriveStrategy;

public class SimpleDrive implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Simple Driving...");
    }
}
