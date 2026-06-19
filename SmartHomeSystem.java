class Device {
    String deviceName;

    Device(String deviceName) {
        this.deviceName = deviceName;
    }

    void operate() {
        System.out.println(deviceName + " is operating.");
    }
}

class Light extends Device {
    Light(String deviceName) {
        super(deviceName);
    }

    @Override
    void operate() {
        System.out.println(deviceName + " [Light] turn on");
    }
}

class Thermostat extends Device {
    int temperature;

    Thermostat(String deviceName, int temperature) {
        super(deviceName);
        this.temperature = temperature;
    }

    @Override
    void operate() {
        System.out.println(deviceName + " [Thermostat] is setting temperature to " + temperature + "°C.");
    }
}

class SecurityCamera extends Device {
    SecurityCamera(String deviceName) {
        super(deviceName);
    }

    @Override
    void operate() {
        System.out.println(deviceName + " [Security Camera] is now recording ");
    }
}

public class SmartHomeSystem {
    public static void main(String[] args) {
        Device[] devices = {
            new Light("Living Room Light"),
            new Thermostat("Main Thermostat", 22),
            new SecurityCamera("Front Door Camera"),
            new Light("Bedroom Light")
        };

        System.out.println("=== Smart Home Activating ===");
        for (Device d : devices) {
            d.operate();
        }
    }
}
