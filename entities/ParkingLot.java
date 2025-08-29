package lld.parking_lot.entities;

import lld.parking_lot.config.Constants;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private int parkingLotId;
    private final int MAX_CAPACITY = Constants.PARKING_LOT_MAX_CAPACITY;
    private List<Slot> occupiedSlots;
    private List<Slot> unoccupiedSlots;
    private int currentCapacity;

    public ParkingLot(ParkingLotBuilder builder) {
        this.parkingLotId = builder.parkingLotId;
        this.occupiedSlots = builder.occupiedSlots;
        this.unoccupiedSlots = builder.unoccupiedSlots;
        this.currentCapacity = builder.currentCapacity;
    }

    public int getParkingLotId() {
        return parkingLotId;
    }

    public int getMAX_CAPACITY() {
        return MAX_CAPACITY;
    }

    public List<Slot> getOccupiedSlots() {
        return occupiedSlots;
    }

    public List<Slot> getUnoccupiedSlots() {
        return unoccupiedSlots;
    }

    public int getCurrentCapacity() {
        return currentCapacity;
    }

    public void park(Slot slot){
        occupiedSlots.add(slot);
        unoccupiedSlots.remove(slot);
    }

    public void unpark(Slot slot){
        occupiedSlots.remove(slot);
        unoccupiedSlots.add(slot);
    }

    public static class ParkingLotBuilder{
        private final int parkingLotId;
        private final int MAX_CAPACITY = Constants.PARKING_LOT_MAX_CAPACITY;
        private List<Slot> occupiedSlots;
        private List<Slot> unoccupiedSlots;
        private int currentCapacity;

        public ParkingLotBuilder(int parkingLotId) {
            this.parkingLotId = parkingLotId;
            this.currentCapacity = 0;
            this.occupiedSlots = new ArrayList<>();
            this. unoccupiedSlots = new ArrayList<>();
        }

        public ParkingLotBuilder addSlot(int count, SizeEnum size){
            if(!validateCount(count)) return this;
            for(int i=currentCapacity+1; i <= currentCapacity+count && i <= MAX_CAPACITY; i++){
                unoccupiedSlots.add(new Slot(i, size,this.parkingLotId));
            }
            this.currentCapacity = Math.min(currentCapacity+count, MAX_CAPACITY);
            return this;
        }

        private boolean validateCount(int count) {
            if(count<=0 || currentCapacity==MAX_CAPACITY) return false;
            return true;
        }

        public ParkingLot build(){
            return new ParkingLot(this);
        }

    }
}
