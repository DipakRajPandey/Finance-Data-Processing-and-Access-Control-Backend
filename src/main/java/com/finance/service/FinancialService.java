package com.finance.service;

import java.util.List;

import com.finance.dto.DashboardDTO;
import com.finance.dto.FinancialRescordsDTO;
import com.finance.entity.FinancialRecords;

public interface FinancialService {
public FinancialRecords addRecord(FinancialRecords fRecord, String id);

public List<FinancialRecords> allFinancialRecord();

public String deleteRecord(String id );

public FinancialRecords updateRecord(FinancialRescordsDTO frDTO, String id);

public List<FinancialRecords> getRecordsByCategory(String category);

public List<FinancialRecords> getRecordsByType(String type);

public List<FinancialRecords> getRecordsByDate(String date);

public DashboardDTO getDashboardDetails();

}
