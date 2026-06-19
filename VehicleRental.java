class Vehicle {
    String plateNumber;
    double baseRate;

    Vehicle(String plateNumber, double baseRate) {
        this.plateNumber = plateNumber;
        this.baseRate = baseRate;
    }

    double calculateRental(int days) {
        return baseRate * days;
    }

    void displayRental(int days) {
        System.out.println(getClass().getSimpleName() + " [" + plateNumber + "] rental for " + days + " days: NPR" + calculateRental(days));
    }
}

class Car extends Vehicle {
    Car(String plateNumber, double baseRate) {
        super(plateNumber, baseRate);
    }

    @Override
    double calculateRental(int days) {
        return baseRate * days;
    }
}

class Truck extends Vehicle {
    double loadFee;

    Truck(String plateNumber, double baseRate, double loadFee) {
        super(plateNumber, baseRate);
        this.loadFee = loadFee;
    }

    @Override
    double calculateRental(int days) {
        return baseRate * days + loadFee;
    }
}

class Bike extends Vehicle {
    double fixedRate;

    Bike(String plateNumber, double fixedRate) {
        super(plateNumber, fixedRate);
        this.fixedRate = fixedRate;
    }

    @Override
    double calculateRental(int days) {
        return fixedRate;
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Car("001", 5000),
            new Truck("002", 10000, 20000),
            new Bike("003", 3000)
        };

        int rentalDays = 5;
        for (Vehicle v : vehicles) {
            v.displayRental(rentalDays);
        }
    }
}
