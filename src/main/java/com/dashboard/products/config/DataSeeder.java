package com.dashboard.products.config;

import com.dashboard.products.model.Product;
import com.dashboard.products.repository.ProductSurveyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductSurveyRepository SurveyRepository;

    public DataSeeder(ProductSurveyRepository Repository) {
        this.SurveyRepository = Repository;
    }

    @Override
    public void run(String... args) throws Exception {
        if(SurveyRepository.count()==0){
            SurveyRepository.saveAll(List.of(
                    new Product("Product Alpha", 85),
                    new Product("Product Beta", 92),
                    new Product("Product Gamma", 78)
            ));
            System.out.println("Database seeded with initial survey data.");
        }
    }
}
