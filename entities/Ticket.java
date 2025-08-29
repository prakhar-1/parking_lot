package lld.parking_lot.entities;

import java.util.UUID;

public class Ticket {
    private final String ticketId;
    private final int entryTimestamp;
    private final int slotId;
    private final int parkingLotId;
    private int exitTimestamp;
    private final Vehicle vehicle;

    public Ticket(int entryTimestamp, int slotId, int parkingLotId, Vehicle vehicle) {
        this.ticketId = UUID.randomUUID().toString().replace("-", "");
        this.entryTimestamp = entryTimestamp;
        this.slotId = slotId;
        this.parkingLotId = parkingLotId;
        this.vehicle = vehicle;
    }

    public String getTicketId() {
        return ticketId;
    }

    public int getEntryTimestamp() {
        return entryTimestamp;
    }

    public int getSlotId() {
        return slotId;
    }

    public int getParkingLotId() {
        return parkingLotId;
    }

    public int getExitTimestamp() {
        return exitTimestamp;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setExitTimestamp(int exitTimestamp) {
        this.exitTimestamp = exitTimestamp;
    }
}
