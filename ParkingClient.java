package lld.parking_lot;

import lld.parking_lot.entities.*;
import lld.parking_lot.exceptions.NoSlotAvailableException;
import lld.parking_lot.strategy.FarthestParkingStrategy;

public class ParkingClient {
    public static void main(String[] args) throws NoSlotAvailableException {

        ParkingLot.ParkingLotBuilder parkingLotBuilder = new ParkingLot.ParkingLotBuilder(1);
        ParkingLot parkingLot = parkingLotBuilder
                .addSlot(10, SizeEnum.SMALL)
                .addSlot(20, SizeEnum.MEDIUM)
                .addSlot(30, SizeEnum.LARGE)
                .addSlot(40, SizeEnum.COMPACT)
                .build();
        ParkingLotManager manager = new ParkingLotManager(parkingLot);
        System.out.println("Get empty slot count: " + manager.getAllEmptySlot());
        Slot s1 = manager.park(new Car("v1", "RED", SizeEnum.COMPACT));
        System.out.println(s1);
        s1 = manager.park(new Car("v2", "YELLOW", SizeEnum.LARGE));
        manager.setParkingStrategy(new FarthestParkingStrategy());
        s1 = manager.park(new Car("v3", "RED", SizeEnum.LARGE));
        s1 = manager.park(new Car("v4", "BLUE", SizeEnum.SMALL));
        System.out.println("Get occupied slot count: " + manager.getAllParkedSlot());
        System.out.println("Get RED color vehicles : " + manager.getAllVehiclesOfColor("RED"));
        System.out.println("Get LARGE size vehicle : " + manager.getSizeVehicle(SizeEnum.LARGE));
        System.out.println("Slot number for vehicle v3 : " + manager.getSlotFromVehicleNum("v3"));
        manager.unpark("v3");
        System.out.println("Get empty slot count: " + manager.getAllEmptySlot());
        System.out.println("Slot number for vehicle v3 : " + manager.getSlotFromVehicleNum("v3"));
    }
}
