package lld.parking_lot.entities;

public class Vehicle {
    private final String vehicleNum;
    private final String color;
    private final SizeEnum vehicleSize;

    public Vehicle(String theVehicleNum, String theColor, SizeEnum theSize){
        vehicleNum = theVehicleNum;
        vehicleSize = theSize;
        color = theColor;
    }

    public SizeEnum getVehicleSize() {
        return vehicleSize;
    }

    public String getColor() {
        return color;
    }

    public String getVehicleNum() {
        return vehicleNum;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleNum='" + vehicleNum + '\'' +
                ", color='" + color + '\'' +
                ", vehicleSize=" + vehicleSize +
                '}';
    }
}
