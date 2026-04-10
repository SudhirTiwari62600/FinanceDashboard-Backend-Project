package com.finance.finance_dashboard.Dashboard.dto;



import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategorySummaryResponse {

    private String category;
    private Double totalAmount;

}