package com.finance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.finance.entity.Type;
import org.springframework.stereotype.Repository;

import com.finance.entity.FinancialRecords;
import java.util.List;
import java.time.LocalDate;


@Repository
public interface FinancialResordsRepository extends JpaRepository<FinancialRecords,Long>{
List<FinancialRecords> findByCategory(String category);
List<FinancialRecords> findByType(Type type);
List<FinancialRecords> findByDate(LocalDate date);
}
