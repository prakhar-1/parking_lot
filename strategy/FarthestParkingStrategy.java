package lld.parking_lot.strategy;

import lld.parking_lot.entities.ParkingLot;
import lld.parking_lot.entities.Slot;
import lld.parking_lot.entities.Vehicle;
import lld.parking_lot.exceptions.NoSlotAvailableException;
import java.util.Comparator;
import java.util.List;

public class FarthestParkingStrategy implements IParkingStrategy {

    @Override
    public Slot getNextSlot(Vehicle vehicle, ParkingLot parkingLot) throws NoSlotAvailableException {
        List<Slot> availableSlots = parkingLot.getUnoccupiedSlots();
        if(availableSlots.isEmpty()){
            throw new NoSlotAvailableException();
        }
        availableSlots.sort(Comparator.comparingInt(Slot::getSlotId));
        return availableSlots.get(availableSlots.size()-1);
    }
}
