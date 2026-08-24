package com.patrick;

import com.patrick.entities.Product;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Product> list = new ArrayList<>();

        System.out.print("Enter file path: ");
        String sourceFileStr = sc.nextLine();

        try (BufferedReader reader = new BufferedReader(new FileReader(sourceFileStr))) {
            String line = reader.readLine();

            while (line != null) {
                String [] fields = line.split(",");
                String name = fields[0];
                double price = Double.parseDouble(fields[1]);

                list.add(new Product(name, price));
                line = reader.readLine();
            }

            double avg = list.stream()
                    .map(Product::getPrice)
                    .reduce(0.0, (x,y) -> x + y / list.size());
            System.out.println("Average price: " + String.format("%.2f", avg));

            Comparator<String> comp = Comparator.comparing(String::toUpperCase);
            List<String> names = list.stream()
                    .filter(p -> p.getPrice() < avg)
                    .map(Product::getName)
                    .sorted(comp.reversed())
                    .toList();

            names.forEach(System.out::println);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}