package com.finance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.finance.entity.Type;
import org.springframework.stereotype.Repository;

import com.finance.dto.MonthlyTrends;
import com.finance.entity.FinancialRecords;
import java.util.List;
import java.time.LocalDate;


@Repository
public interface FinancialResordsRepository extends JpaRepository<FinancialRecords,Long>{
List<FinancialRecords> findByCategory(String category);
List<FinancialRecords> findByType(Type type);
List<FinancialRecords> findByDate(LocalDate date);

//Repository methods  for dashboard;
@Query
("Select Sum(f.amount) from FinancialRecords f where f.type = :type")
public Double getIncome(@Param("type") Type type);

@Query
("Select f.category ,SUM(f.amount) from FinancialRecords f Group By f.category")
public List<Object[]> getIncomeCategoryWise();


@Query
("SELECT FUNCTION('YEAR', f.date), FUNCTION('MONTH', f.date), SUM(f.amount) " +
	       "FROM FinancialRecords f " +
	       "GROUP BY FUNCTION('YEAR', f.date), FUNCTION('MONTH', f.date) " +
	       "ORDER BY FUNCTION('YEAR', f.date), FUNCTION('MONTH', f.date)")
	List<Object[]> getMonthlyIncomeTrendsRaw();



}
