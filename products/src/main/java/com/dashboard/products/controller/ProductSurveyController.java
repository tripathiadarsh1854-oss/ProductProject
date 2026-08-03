package com.dashboard.products.controller;

import com.dashboard.products.dto.SurveySummaryDTO;
import com.dashboard.products.model.Product;
import com.dashboard.products.repository.ProductSurveyRepository;
import com.dashboard.products.service.ProductSurveyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/surveys")
public class ProductSurveyController {

    private final ProductSurveyService SurveyService;

    public ProductSurveyController(ProductSurveyService Service) {
        this.SurveyService = Service;
    }

    @GetMapping
    public ResponseEntity<List<SurveySummaryDTO>> getAllSurveys() {
        return ResponseEntity.ok(SurveyService.getAllSummary());
    }
}
