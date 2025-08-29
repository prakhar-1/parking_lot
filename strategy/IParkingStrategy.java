package lld.parking_lot.strategy;

import lld.parking_lot.entities.ParkingLot;
import lld.parking_lot.entities.Slot;
import lld.parking_lot.entities.Vehicle;
import lld.parking_lot.exceptions.NoSlotAvailableException;

public interface IParkingStrategy {
    Slot getNextSlot(Vehicle vehicle, ParkingLot parkingLot) throws NoSlotAvailableException;
}
