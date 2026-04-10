package com.finance.finance_dashboard.Dashboard.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardSummaryResponse {

    private double totalIncome;
    private double totalExpense;
    private double netBalance;

}