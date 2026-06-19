class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Product: " + name + " | Price: NPR" + price);
    }
}

class Electronics extends Product {
    int warrantyPeriod;

    Electronics(String name, double price, int warrantyPeriod) {
        super(name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Warranty: " + warrantyPeriod + " months");
    }
}

class Clothing extends Product {
    String size;
    String material;

    Clothing(String name, double price, String size, String material) {
        super(name, price);
        this.size = size;
        this.material = material;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Size: " + size + " | Material: " + material);
    }
}

class Grocery extends Product {
    String expiryDate;

    Grocery(String name, double price, String expiryDate) {
        super(name, price);
        this.expiryDate = expiryDate;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Expiry Date: " + expiryDate);
    }
}

public class ProductCatalog {
    public static void main(String[] args) {
        Product[] products = {
            new Electronics("Laptop", 15800, 72),
            new Clothing("T-Shirt", 5800, "M", "Cotton"),
            new Grocery("Milk", 50, "2025-07-01")
        };

        for (Product p : products) {
            p.displayDetails();
            System.out.println();
        }
    }
}
