package StrategyPattern.Strategy;

// it is behavioural design pattern
// jab child ke methods same hone lagte hai and which is not present in the base class, toh code duplicay ho jata hai , so we use strategy design to solve it

public interface DriveStrategy {
    void drive();
}
