package kata3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 1200.0, 5));
        products.add(new Product("Mouse", 25.0, 0));
        products.add(new Product("Keyboard", 80.0, 10));

        for (Product product : products) {
            System.out.println(product);
        }

        double totalInventoryValue = 0;

        for (Product product : products) {
            totalInventoryValue += product.getPrice() * product.getStock();
        }

        System.out.println("Total inventory value: $" + totalInventoryValue);

        System.out.println("Out-of-stock products:");

        for (Product product : products) {
            if (product.getStock() == 0) {
                System.out.println(product);
            }
        }

        Product mostExpensiveProduct = products.get(0);

        for (Product product : products) {
            if (product.getPrice() > mostExpensiveProduct.getPrice()) {
                mostExpensiveProduct = product;
            }
        }

        System.out.println("Most expensive product:");
        System.out.println(mostExpensiveProduct);
    }
}
