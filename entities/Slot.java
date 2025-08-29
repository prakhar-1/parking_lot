package lld.parking_lot.entities;

public class Slot {

    private final int slotId;
    private final SizeEnum slotSize;
    private final int parkingLotId;
    private boolean isOccupied;

    public Slot(int slotId, SizeEnum slotSize, int parkingLotId) {
        this.slotId = slotId;
        this.slotSize = slotSize;
        this.parkingLotId = parkingLotId;
        this.isOccupied = false;
    }

    public int getSlotId() {
        return slotId;
    }

    public SizeEnum getSlotSize() {
        return slotSize;
    }

    public int getParkingLotId() {
        return parkingLotId;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    @Override
    public String toString() {
        return "Slot{" +
                "slotId=" + slotId +
                ", slotSize=" + slotSize +
                ", parkingLotId=" + parkingLotId +
                ", isOccupied=" + isOccupied +
                '}';
    }
}
