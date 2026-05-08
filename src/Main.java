public class Main {

    public static void main(String[] args) {

        ParkingLot lot = new ParkingLot();

        ParkingFloor floor1 =
                new ParkingFloor(1);

        floor1.addSpot(
                new ParkingSpot(1, SpotType.SMALL));

        floor1.addSpot(
                new ParkingSpot(2, SpotType.MEDIUM));

        floor1.addSpot(
                new ParkingSpot(3, SpotType.LARGE));

        lot.addFloor(floor1);

        Vehicle car =
                new Vehicle.Car("TN37AB1234");

        Ticket ticket =
                lot.parkVehicle(car);

        try {
            // wait for 5 seconds
            Thread.sleep(5000);

            lot.unParkVehicle(ticket);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}