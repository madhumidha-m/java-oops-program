package interface_smarthome;

public class SmartHomeTest {

    public static void main(String[] args) {

        SmartDevice light = new SmartLight();
        SmartDevice fan = new SmartFan();

        light.turnOn();
        light.turnOff();

        fan.turnOn();
        fan.turnOff();
    }
}

