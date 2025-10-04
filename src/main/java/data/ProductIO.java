package data;

import business.Product;
import java.io.*;
import java.util.ArrayList;

public class ProductIO {
    public static ArrayList<Product> getProducts(String filename) {
        ArrayList<Product> products = new ArrayList<>();
        try (BufferedReader in = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String code = parts[0];
                    String description = parts[1];
                    double price = Double.parseDouble(parts[2]);
                    products.add(new Product(code, description, price));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return products;
    }
}
