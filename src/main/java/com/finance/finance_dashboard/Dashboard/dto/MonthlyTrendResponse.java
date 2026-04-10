package com.finance.finance_dashboard.Dashboard.dto;



import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MonthlyTrendResponse {

    private String month;
    private Double income;
    private Double expense;

}