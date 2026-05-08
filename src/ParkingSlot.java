 class ParkingSpot {
    int slotId;
    Vehicle vehicle;
    SpotType spotType;
    boolean isOccupied;
    ParkingSpot(int slotId,SpotType spotType){
        this.slotId=slotId;
        this.spotType=spotType;
        this.isOccupied=false;
    }

    boolean canFit(Vehicle vehicle){

        if(spotType==SpotType.SMALL &&
                vehicle.getType()==VehicleType.BIKE){
            return true;
        }

        if(spotType==SpotType.MEDIUM &&
                vehicle.getType()==VehicleType.CAR){
            return true;
        }

        return spotType==SpotType.LARGE &&
                vehicle.getType()==VehicleType.TRUCK;
    }

    void parkVehicle(Vehicle vehicle){
        this.vehicle=vehicle;
        isOccupied=true;
    }
    void removeVehicle(){
        this.vehicle=null;
        isOccupied=false;
    }


}
