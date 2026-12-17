class Product {
    double price;

    Product(double price) {
        this.price = price;
    }

    double finalPrice() {
        // Product contributes the original price
        return price;
    }
}

class ElectronicProduct extends Product {
    ElectronicProduct(double price) {
        super(price);
    }

    double finalPrice() {
        // ElectronicProduct adds 18% GST
        double priceWithGST = super.finalPrice() * 1.18;
        return priceWithGST;
    }
}

class Smartphone extends ElectronicProduct {
    double exchangeDiscount;

    Smartphone(double price, double exchangeDiscount) {
        super(price);
        this.exchangeDiscount = exchangeDiscount;
    }

    double finalPrice() {
        // Smartphone subtracts the exchange discount after GST
        return super.finalPrice() - exchangeDiscount;
    }
}

public class Main {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone(50000, 5000);

        System.out.println("Final price: " + phone.finalPrice());
    }
}