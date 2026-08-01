package com.dashboard.products.service;

import com.dashboard.products.dto.SurveySummaryDTO;
import com.dashboard.products.model.Product;
import com.dashboard.products.repository.ProductSurveyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductSurveyService {

    private final ProductSurveyRepository SurveyRepository;

    public ProductSurveyService(ProductSurveyRepository Repository) {
        this.SurveyRepository = Repository;
    }

    public List<SurveySummaryDTO> getAllSummary() {
        List<Product> Surveys = SurveyRepository.findAll();

         return Surveys.stream()
                 .map(survey -> new SurveySummaryDTO(
                        survey.getId(),
                        survey.getProductName(),
                        survey.getMarketScore()
                ))
                 .collect(Collectors.toList());
    }
}
