
enum VehicleType {
    BIKE,
    CAR,
    TRUCK
}

enum SpotType {
    SMALL,
    MEDIUM,
    LARGE,
}
abstract class Vehicle {
    String vehicleNumber;
    VehicleType vehicleType;

    Vehicle(VehicleType vehicleType, String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    public VehicleType getType() {
        return vehicleType;
    }

    static class Bike extends Vehicle {
        Bike(String vehicleNumber) {
            super(VehicleType.BIKE, vehicleNumber);
        }
    }
    static class Car extends Vehicle{
        Car( String vehicleNumber) {
            super(VehicleType.CAR, vehicleNumber);
        }
    }
    static class Truck extends Vehicle{
        Truck( String vehicleNumber) {
            super(VehicleType.TRUCK, vehicleNumber);
        }
    }
}
