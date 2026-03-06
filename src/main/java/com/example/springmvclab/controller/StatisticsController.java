package com.example.springmvclab.controller;

import com.example.springmvclab.model.Product;
import com.example.springmvclab.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;
import java.util.Optional;

@Controller
public class StatisticsController {

    private final ProductService productService;

    public StatisticsController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/statistics")
    public String statistics(Model model) {
        int totalProducts = productService.findAll().size();
        Map<String, Long> perCategory = productService.countByCategory();
        Optional<Product> mostExpensive = productService.getMostExpensiveProduct();
        Optional<Product> cheapest = productService.getCheapestProduct();
        double averagePrice = productService.getAveragePrice();
        long lowStockCount = productService.countLowStock(20);

        model.addAttribute("title", "Statistik Produk");
        model.addAttribute("totalProducts", totalProducts);
        model.addAttribute("perCategory", perCategory);
        model.addAttribute("mostExpensive", mostExpensive.orElse(null));
        model.addAttribute("cheapest", cheapest.orElse(null));
        model.addAttribute("averagePrice", averagePrice);
        model.addAttribute("lowStockCount", lowStockCount);

        return "statistics";
    }
}

