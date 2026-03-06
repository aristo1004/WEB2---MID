package com.example.springmvclab.service;

import com.example.springmvclab.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1L, "Laptop ASUS ROG", "Elektronik", 12_500_000, 15));
        products.add(new Product(2L, "Mouse Logitech Wireless", "Elektronik", 350_000, 50));
        products.add(new Product(3L, "Buku Java Programming", "Buku", 150_000, 30));
        products.add(new Product(4L, "Kopi Arabica 250g", "Makanan", 85_000, 10));
        products.add(new Product(5L, "Headphone Sony", "Elektronik", 1_200_000, 20));
        products.add(new Product(6L, "Novel Laskar Pelangi", "Buku", 75_000, 45));
    }

    public List<Product> findAll() {
        return products;
    }

    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public List<Product> findByCategory(String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    public List<Product> search(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(lowerKeyword))
                .toList();
    }

    public List<String> getAllCategories() {
        return products.stream()
                .map(Product::getCategory)
                .map(String::toLowerCase)
                .distinct()
                .sorted()
                .toList();
    }

    public Map<String, Long> countByCategory() {
        return products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.getCategory().toLowerCase(),
                        Collectors.counting()
                ));
    }

    public Optional<Product> getMostExpensiveProduct() {
        return products.stream()
                .max(Comparator.comparingDouble(Product::getPrice));
    }

    public Optional<Product> getCheapestProduct() {
        return products.stream()
                .min(Comparator.comparingDouble(Product::getPrice));
    }

    public double getAveragePrice() {
        DoubleSummaryStatistics stats = products.stream()
                .collect(Collectors.summarizingDouble(Product::getPrice));
        return stats.getAverage();
    }

    public long countLowStock(int threshold) {
        return products.stream()
                .filter(p -> p.getStock() < threshold)
                .count();
    }
}

