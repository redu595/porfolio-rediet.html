puplic class main{}
class Flower {
    String name;
    double price;

    public Flower(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void showDetails() {
        System.out.println("Flower: " + name);
        System.out.println("Price: $" + price);
    }
}

// Child class 1
class Rose extends Flower {
    String color;

    public Rose(String name, double price, String color) {
        super(name, price);
        this.color = color;
    }

    public void showDetails() {
        System.out.println("Rose Name: " + name);
        System.out.println("Color: " + color);
        System.out.println("Price: $" + price);
    }
}

// Child class 2
class Lily extends Flower {
    String smell;

    public Lily(String name, double price, String smell) {
        super(name, price);
        this.smell = smell;
    }

    @Override
    public void showDetails() {
        System.out.println("Lily Name: " + name);
        System.out.println("Smell: " + smell);
        System.out.println("Price: $" + price);
    }
}

public class Main {
    public static void main(String[] args) {
        Rose rose = new Rose("Red Rose", 10, "Red");
        Lily lily = new Lily("White Lily", 8, "Sweet");

        rose.showDetails();
        System.out.println("----------------");
        lily.showDetails();
    }
}