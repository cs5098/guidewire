package com.example.store;

import java.util.*;

public class StoreApp {
    static class Product {
        final int id;
        String name;
        double price;
        int stock;

        Product(int id, String name, double price, int stock) {
            this.id = id; this.name = name; this.price = price; this.stock = stock;
        }

        @Override
        public String toString() {
            return "Product{id=" + id + ", name='" + name + "', price=" + price + ", stock=" + stock + "}";
        }
    }

    static class Sale {
        final int productId;
        final int qty;
        final double amount;

        Sale(int productId, int qty, double amount) {
            this.productId = productId; this.qty = qty; this.amount = amount;
        }

        @Override
        public String toString() {
            return "Sale{productId=" + productId + ", qty=" + qty + ", amount=" + amount + "}";
        }
    }

    static final Scanner sc = new Scanner(System.in);
    static int prodSeq = 1;
    static final Map<Integer, Product> products = new LinkedHashMap<>();
    static final List<Sale> sales = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== STORE INVENTORY ===");
            System.out.println("1. Add Product");
            System.out.println("2. Update Price/Stock");
            System.out.println("3. List Products");
            System.out.println("4. Sell Product");
            System.out.println("5. Sales Report & Revenue");
            System.out.println("6. Low-Stock Items (< 5)");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            int ch = safeInt();
            switch (ch) {
                case 1 -> addProduct();
                case 2 -> updateProduct();
                case 3 -> listProducts();
                case 4 -> sellProduct();
                case 5 -> salesReport();
                case 6 -> lowStock();
                case 7 -> { System.out.println("Bye!"); return; }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    static void addProduct() {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Price: ");
        double price = safeDouble();
        System.out.print("Stock: ");
        int stock = safeInt();
        int id = prodSeq++;
        products.put(id, new Product(id, name, price, stock));
        System.out.println("Added with ID: " + id);
    }

    static void updateProduct() {
        System.out.print("Product ID: ");
        int id = safeInt();
        Product p = products.get(id);
        if (p == null) { System.out.println("Not found."); return; }
        System.out.print("New price (current " + p.price + "): ");
        p.price = safeDouble();
        System.out.print("New stock (current " + p.stock + "): ");
        p.stock = safeInt();
        System.out.println("Updated.");
    }

    static void listProducts() {
        if (products.isEmpty()) { System.out.println("No products."); return; }
        products.values().forEach(System.out::println);
    }

    static void sellProduct() {
        System.out.print("Product ID: ");
        int id = safeInt();
        Product p = products.get(id);
        if (p == null) { System.out.println("Not found."); return; }
        System.out.print("Quantity: ");
        int qty = safeInt();
        if (qty <= 0) { System.out.println("Invalid qty."); return; }
        if (qty > p.stock) { System.out.println("Insufficient stock!"); return; }
        double amount = qty * p.price;
        p.stock -= qty;
        sales.add(new Sale(id, qty, amount));
        System.out.println("Sold. Amount: " + amount);
    }

    static void salesReport() {
        if (sales.isEmpty()) { System.out.println("No sales yet."); return; }
        double revenue = 0;
        for (Sale s : sales) {
            System.out.println(s);
            revenue += s.amount;
        }
        System.out.println("Total Revenue: " + revenue);
    }

    static void lowStock() {
        products.values().stream().filter(p -> p.stock < 5).forEach(System.out::println);
    }

    static int safeInt() {
        while (true) {
            String s = sc.nextLine().trim();
            try { return Integer.parseInt(s); } catch (NumberFormatException e) { System.out.print("Enter a number: "); }
        }
    }

    static double safeDouble() {
        while (true) {
            String s = sc.nextLine().trim();
            try { return Double.parseDouble(s); } catch (NumberFormatException e) { System.out.print("Enter a decimal: "); }
        }
    }
}