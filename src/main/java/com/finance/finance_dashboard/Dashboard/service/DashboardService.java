package com.finance.finance_dashboard.Dashboard.service;



import com.finance.finance_dashboard.Dashboard.dto.*;

import java.util.List;

public interface DashboardService {

    DashboardSummaryResponse getSummary();

    List<CategorySummaryResponse> getCategorySummary();
    List<RecentTransactionResponse> getRecentTransactions();

    List<MonthlyTrendResponse> getMonthlyTrends();

}