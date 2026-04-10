package com.finance.finance_dashboard.FinancialRecord.controller;

import com.finance.finance_dashboard.FinancialRecord.dto.FinancialRecordRequest;
import com.finance.finance_dashboard.FinancialRecord.entity.FinancialRecord;
import com.finance.finance_dashboard.FinancialRecord.service.FinancialRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
public class FinancialRecordController {
    private final FinancialRecordService service;

@PostMapping
@PreAuthorize("hasRole('ADMIN')")
public FinancialRecord createRecord(@RequestBody FinancialRecordRequest request){
    return service.createRecord(request);
}


@GetMapping
@PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
public List<FinancialRecord> getAllRecords(){
    return service.getAllRecords();
}


    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public FinancialRecord updateRecord(@PathVariable Long id,
                                        @RequestBody FinancialRecordRequest request){
        return service.updateRecord(id, request);
    }

@DeleteMapping("/{id}")
@PreAuthorize("hasRole('ADMIN')")
public void deleteRecord(@PathVariable Long id){
    service.deleteRecord(id);
}

    @GetMapping("/category")
    public List<FinancialRecord> getByCategory(@RequestParam String category){
        return service.getRecordsByCategory(category);
    }

    @GetMapping("/date")
    public List<FinancialRecord> getByDate(@RequestParam LocalDate date){
        return service.getRecordsByDate(date);
    }
}