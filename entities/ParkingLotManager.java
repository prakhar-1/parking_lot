package lld.parking_lot.entities;

import lld.parking_lot.exceptions.NoSlotAvailableException;
import lld.parking_lot.strategy.DefaultParkingStrategy;
import lld.parking_lot.strategy.IParkingStrategy;

import java.time.Instant;
import java.util.*;

public class ParkingLotManager {

    private final ParkingLot parkingLot;
    private IParkingStrategy parkingStrategy;
    private final List<Ticket> activeTickets;
    private final List<Ticket> inactiveTickets;
    private final Map<Slot, Vehicle> occupied;

    public ParkingLotManager(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
        this.parkingStrategy = new DefaultParkingStrategy();
        this.activeTickets = new ArrayList<>();
        this.inactiveTickets = new ArrayList<>();
        this.occupied = new HashMap<>();
    }

    public Slot park(Vehicle vehicle) throws NoSlotAvailableException {
        Slot theSlot = parkingStrategy.getNextSlot(vehicle, this.parkingLot);
        entryTicket(vehicle, theSlot);
        theSlot.setOccupied(true);
        occupied.put(theSlot, vehicle);
        parkingLot.park(theSlot);
        return theSlot;
    }

    public void unpark(String vehicleNumber){
        Slot theSlot = null;
        for(Map.Entry<Slot, Vehicle> e: occupied.entrySet()){
            if(vehicleNumber.equalsIgnoreCase(e.getValue().getVehicleNum())){
                theSlot = e.getKey();
                break;
            }
        }
        theSlot.setOccupied(false);
        unpark(theSlot);
    }

    public void unpark(Slot slot){
        exitTicket(slot);
        occupied.remove(slot);
        parkingLot.unpark(slot);
    }

    public int getAllEmptySlot(){
        return this.parkingLot.getUnoccupiedSlots().size();
    }

    public int getAllVehiclesOfColor(String color){
        int count = 0;
        for(Map.Entry<Slot, Vehicle> e: occupied.entrySet()){
            if(color.equalsIgnoreCase(e.getValue().getColor())){
                count++;
            }
        }
        return count;
    }

    public int getSlotFromVehicleNum(String num){
        for(Map.Entry<Slot, Vehicle> e: occupied.entrySet()){
            if(num.equalsIgnoreCase(e.getValue().getVehicleNum())){
                return e.getKey().getSlotId();
            }
        }
        return -1;
    }

    public int getSizeVehicle(SizeEnum size){
        int count = 0;
        for(Map.Entry<Slot, Vehicle> e: occupied.entrySet()){
            if(e.getValue().getVehicleSize() == size){
                count++;
            }
        }
        return count;
    }

    public int getAllParkedSlot(){
        return this.parkingLot.getOccupiedSlots().size();
    }

    public int getAllPastVehicle(){
        return this.inactiveTickets.size();
    }

    private void entryTicket(Vehicle vehicle, Slot theSlot) {
        Instant instant = Instant.now();
        long timeStampSeconds = instant.getEpochSecond();
        Ticket newTicket = new Ticket((int)(timeStampSeconds), theSlot.getSlotId(), this.parkingLot.getParkingLotId(), vehicle);
        activeTickets.add(newTicket);
    }

    private void exitTicket(Slot slot){
        Ticket ticket =null;
        Instant instant = Instant.now();
        long timeStampSeconds = instant.getEpochSecond();
        Iterator<Ticket> iter = activeTickets.iterator();
        while(iter.hasNext()){
            ticket = iter.next();
            if(ticket.getSlotId() == slot.getSlotId()){
                iter.remove();
                break;
            }
        }
        if(ticket!=null){
            ticket.setExitTimestamp((int)(timeStampSeconds));
            inactiveTickets.add(ticket);
        }
    }


    public void setParkingStrategy(IParkingStrategy parkingStrategy) {
        this.parkingStrategy = parkingStrategy;
    }

}
