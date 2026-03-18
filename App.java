package com.inventory.main;

import com.inventory.dao.ProductDAO;

public class App {
    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        System.out.println("=== Products ===");
        dao.getAll().forEach(System.out::println);

        System.out.println("\n=== Sorted by Price (Ascending) ===");
        dao.sortByPriceAsc().forEach(System.out::println);

        System.out.println("\n=== Sorted by Price (Descending) ===");
        dao.sortByPriceDesc().forEach(System.out::println);

        System.out.println("\n=== Sorted by Quantity (Highest First) ===");
        dao.sortByQuantityDesc().forEach(System.out::println);

        System.out.println("\n=== Name Length > 5 ===");
        dao.nameLengthGreater(5).forEach(System.out::println);

        System.out.println("\n=== First 3 Products ===");
        dao.limitResults(3).forEach(System.out::println);
    }
}