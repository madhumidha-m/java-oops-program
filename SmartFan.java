package interface_smarthome;

public class SmartFan implements SmartDevice {

    @Override
    public void turnOn() {
        System.out.println("Smart Fan is ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Smart Fan is OFF");
    }
}