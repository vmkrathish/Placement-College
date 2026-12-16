class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Base level: starts with the product's base price.
    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price, int warrantyMonths, String brand) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    @Override
    double finalPrice() {
        // Middle level: takes super.finalPrice() (base price) and adds 18% GST.
        return super.finalPrice() * 1.18;
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount;

    Smartphone(int id, String name, double price, int warrantyMonths, String brand,
               int ram, int storage, int battery, double exchangeDiscount) {
        super(id, name, price, warrantyMonths, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    @Override
    double finalPrice() {
        // Top level: takes super.finalPrice() (price after 18% GST)
        // and subtracts the flat exchange discount.
        double discounted = super.finalPrice() - exchangeDiscount;
        return Math.max(0, discounted);
    }
}

public class SmartphonePricingDemo {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone(
                101,
                "Pixel Pro",
                50000.0,
                12,
                "Google",
                12,
                256,
                5000,
                8000.0
        );

        System.out.println("Smartphone: " + phone.brand + " " + phone.name);
        System.out.println("Final Price: " + phone.finalPrice());
    }
}