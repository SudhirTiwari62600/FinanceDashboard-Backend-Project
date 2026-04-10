package com.finance.finance_dashboard.Dashboard.service;



import com.finance.finance_dashboard.Dashboard.dto.*;
import com.finance.finance_dashboard.FinancialRecord.entity.FinancialRecord;
import com.finance.finance_dashboard.FinancialRecord.entity.RecordType;
import com.finance.finance_dashboard.FinancialRecord.repository.FinancialRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final FinancialRecordRepository repository;

    @Override
    public DashboardSummaryResponse getSummary() {

        List<FinancialRecord> records = repository.findAll();

        double totalIncome = records.stream()
                .filter(r -> r.getType() == RecordType.INCOME)
                .mapToDouble(FinancialRecord::getAmount)
                .sum();

        double totalExpense = records.stream()
                .filter(r -> r.getType() == RecordType.EXPENSE)
                .mapToDouble(FinancialRecord::getAmount)
                .sum();

        double netBalance = totalIncome - totalExpense;

        return new DashboardSummaryResponse(totalIncome, totalExpense, netBalance);
    }
    @Override
    public List<RecentTransactionResponse> getRecentTransactions() {

        return repository.findAll().stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                .limit(5)
                .map(r -> new RecentTransactionResponse(
                        r.getAmount(),
                        r.getType(),
                        r.getCategory(),
                        r.getDate()
                ))
                .toList();
    }
    @Override
    public List<MonthlyTrendResponse> getMonthlyTrends() {

        List<FinancialRecord> records = repository.findAll();

        Map<String, List<FinancialRecord>> grouped =
                records.stream().collect(Collectors.groupingBy(
                        r -> r.getDate().getMonth().toString()
                ));

        List<MonthlyTrendResponse> response = new ArrayList<>();

        grouped.forEach((month, recs) -> {

            double income = recs.stream()
                    .filter(r -> r.getType() == RecordType.INCOME)
                    .mapToDouble(FinancialRecord::getAmount)
                    .sum();

            double expense = recs.stream()
                    .filter(r -> r.getType() == RecordType.EXPENSE)
                    .mapToDouble(FinancialRecord::getAmount)
                    .sum();

            response.add(new MonthlyTrendResponse(month, income, expense));

        });

        return response;
    }

    @Override
    public List<CategorySummaryResponse> getCategorySummary() {

        List<FinancialRecord> records = repository.findAll();

        Map<String, Double> categoryTotals =
                records.stream()
                        .collect(Collectors.groupingBy(
                                FinancialRecord::getCategory,
                                Collectors.summingDouble(FinancialRecord::getAmount)
                        ));

        List<CategorySummaryResponse> response = new ArrayList<>();

        categoryTotals.forEach((category, amount) ->
                response.add(new CategorySummaryResponse(category, amount))
        );

        return response;
    }
}