class Ticket {

    static int counter = 1;

    int ticketId;
    Vehicle vehicle;
    ParkingSpot spot;
    long entryTime;

    Ticket(Vehicle vehicle, ParkingSpot spot) {
        this.ticketId = counter++;
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = System.currentTimeMillis();
    }
}