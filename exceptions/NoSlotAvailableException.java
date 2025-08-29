package lld.parking_lot.exceptions;

public class NoSlotAvailableException extends Exception{
    public NoSlotAvailableException(){
        System.out.println("No Slots are available!");
    }
}
