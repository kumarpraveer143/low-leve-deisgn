package WithStrategicPattern;

import WithStrategicPattern.strategy.SportsDriveStrategy;

public class OffRoadsVehicle extends Vehicle{
    OffRoadsVehicle(){
        super(new SportsDriveStrategy());
    }
}
