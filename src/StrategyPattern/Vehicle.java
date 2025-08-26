package StrategyPattern;

import StrategyPattern.Strategy.DriveStrategy;

// vehicle class has a drive strategy
public class Vehicle {
    DriveStrategy driveObject;

    // this is known as constructor injection
    Vehicle(DriveStrategy driveObj){
        this.driveObject = driveObj;
    }

    public void drive(){
        driveObject.drive();
    }

}
