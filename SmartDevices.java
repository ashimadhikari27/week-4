class SmartDevice {
    String brand;
    String model;

    SmartDevice(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    void turnOn() {
        System.out.println(brand + " " + model + "  turn on.");
    }

    void turnOff() {
        System.out.println(brand + " " + model + " turn off.");
    }
}

class SmartPhone extends SmartDevice {
    SmartPhone(String brand, String model) {
        super(brand, model);
    }

    @Override
    void turnOn() {
        System.out.println(brand + " " + model + " Turn off");
    }

    @Override
    void turnOff() {
        System.out.println(brand + " " + model + " Turn off");
    }
}

class SmartWatch extends SmartDevice {
    SmartWatch(String brand, String model) {
        super(brand, model);
    }

    @Override
    void turnOn() {
        System.out.println(brand + " " + model + "Turn on");
    }

    @Override
    void turnOff() {
        System.out.println(brand + " " + model + " Turn off");
    }
}

public class SmartDevices {
    public static void main(String[] args) {
        SmartDevice[] devices = {
            new SmartPhone("Apple", "iPhone 17"),
            new SmartWatch("Samsung", "Galaxy Watch 5"),
            new SmartPhone("Samsung", "S26")
        };

        for (SmartDevice device : devices) {
            device.turnOn();
            device.turnOff();
            System.out.println();
        }
    }
}
