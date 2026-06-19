class FoodItem {
    private String name;
    private double price;

    FoodItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    void displayMenuItem() {
        System.out.println("Item: " + name + " | Price: NPR" + price);
    }
}

class Pizza extends FoodItem {
    private String size;
    private String[] toppings;

    Pizza(String name, double price, String size, String[] toppings) {
        super(name, price);
        this.size = size;
        this.toppings = toppings;
    }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String[] getToppings() { return toppings; }
    public void setToppings(String[] toppings) { this.toppings = toppings; }

    @Override
    void displayMenuItem() {
        super.displayMenuItem();
        System.out.print("Size: " + size + " | Toppings: ");
        for (int i = 0; i < toppings.length; i++) {
            System.out.print(toppings[i] + (i < toppings.length - 1 ? ", " : ""));
        }
        System.out.println();
    }
}

class Burger extends FoodItem {
    private boolean cheese;
    private String pattyType;

    Burger(String name, double price, boolean cheese, String pattyType) {
        super(name, price);
        this.cheese = cheese;
        this.pattyType = pattyType;
    }

    public boolean isCheese() { return cheese; }
    public void setCheese(boolean cheese) { this.cheese = cheese; }
    public String getPattyType() { return pattyType; }
    public void setPattyType(String pattyType) { this.pattyType = pattyType; }

    @Override
    void displayMenuItem() {
        super.displayMenuItem();
        System.out.println("Patty: " + pattyType + " | Cheese: " + (cheese ? "Yes" : "No"));
    }
}

class Salad extends FoodItem {
    private String[] ingredients;

    Salad(String name, double price, String[] ingredients) {
        super(name, price);
        this.ingredients = ingredients;
    }

    public String[] getIngredients() { return ingredients; }
    public void setIngredients(String[] ingredients) { this.ingredients = ingredients; }

    @Override
    void displayMenuItem() {
        super.displayMenuItem();
        System.out.print("Ingredients: ");
        for (int i = 0; i < ingredients.length; i++) {
            System.out.print(ingredients[i] + (i < ingredients.length - 1 ? ", " : ""));
        }
        System.out.println();
    }
}

public class FoodOrderApp {
    public static void main(String[] args) {
        FoodItem[] menu = {
            new Pizza("Pizza Rock", 1000, "Large", new String[]{"Mozzarella", "Chicken", "Tomato"}),
            new Burger("Big Bit Burger", 810, true, "Chicken"),
            new Salad("Dal Roti", 635, new String[]{ "Red Dal", "5 pic Roti"})
         };

        System.out.println("=== MENU ===");
        for (FoodItem item : menu) {
            item.displayMenuItem();
            System.out.println();
        }
    }
}
