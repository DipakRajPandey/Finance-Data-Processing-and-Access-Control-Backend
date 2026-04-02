package com.finance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finance.entity.FinancialRecords;
@Repository
public interface FinancialResordsRepository extends JpaRepository<FinancialRecords,Long>{

}
