import java.util.*;

class ParkingLot {

    List<ParkingFloor> floors;

    ParkingLot() {
        floors = new ArrayList<>();
    }

    void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    Ticket parkVehicle(Vehicle vehicle) {

        for (ParkingFloor floor : floors) {

            ParkingSpot spot =
                    floor.getAvailableSpot(vehicle);

            if (spot != null) {

                spot.parkVehicle(vehicle);

                Ticket ticket =
                        new Ticket(vehicle, spot);

                System.out.println("Vehicle Parked");
                System.out.println("Ticket ID: "
                        + ticket.ticketId);

                return ticket;
            }
        }

        System.out.println("Parking Full");
        return null;
    }

    void unParkVehicle(Ticket ticket) {

        ticket.spot.removeVehicle();

        long exitTime = System.currentTimeMillis();

        long duration =
                (exitTime - ticket.entryTime) / 1000;

        System.out.println("Vehicle Removed");

        System.out.println("Parking Duration: "
                + duration + " seconds");
    }
}