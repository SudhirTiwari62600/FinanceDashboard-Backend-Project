package com.finance.finance_dashboard.Dashboard.controller;



import com.finance.finance_dashboard.Dashboard.dto.*;
import com.finance.finance_dashboard.Dashboard.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

@GetMapping("/summary")
@PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
public DashboardSummaryResponse getSummary(){
    return dashboardService.getSummary();
}


    @GetMapping("/category-summary")
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    public List<CategorySummaryResponse> getCategorySummary(){
        return dashboardService.getCategorySummary();
    }

    @GetMapping("/recent-transactions")
    public List<RecentTransactionResponse> getRecentTransactions(){
        return dashboardService.getRecentTransactions();
    }

    @GetMapping("/monthly-trends")
    public List<MonthlyTrendResponse> getMonthlyTrends(){
        return dashboardService.getMonthlyTrends();
    }

}