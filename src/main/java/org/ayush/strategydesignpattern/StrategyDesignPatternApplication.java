package org.ayush.strategydesignpattern;

import org.ayush.strategydesignpattern.model.drive.SimpleDrive;
import org.ayush.strategydesignpattern.model.drive.SportsDrive;
import org.ayush.strategydesignpattern.model.vehicle.GoodsVehicle;
import org.ayush.strategydesignpattern.model.vehicle.OffRoadVehicle;
import org.ayush.strategydesignpattern.model.vehicle.Vehicle;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class StrategyDesignPatternApplication {

    public static void main(String[] args) {
        List<Vehicle> vehicleList = new ArrayList<>();
        vehicleList.add(new GoodsVehicle(new SimpleDrive()));
        vehicleList.add(new OffRoadVehicle(new SportsDrive()));

        for (Vehicle vehicle : vehicleList) {
            vehicle.drive();
        }
    }

}
