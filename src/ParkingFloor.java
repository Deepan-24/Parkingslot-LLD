import java.util.*;

class ParkingFloor {

    int floorNumber;
    List<ParkingSpot> spots;

    ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        spots = new ArrayList<>();
    }

    void addSpot(ParkingSpot spot) {
        spots.add(spot);
    }

    ParkingSpot getAvailableSpot(Vehicle vehicle) {

        for (ParkingSpot spot : spots) {

            if (!spot.isOccupied &&
                    spot.canFit(vehicle)) {

                return spot;
            }
        }

        return null;
    }
}