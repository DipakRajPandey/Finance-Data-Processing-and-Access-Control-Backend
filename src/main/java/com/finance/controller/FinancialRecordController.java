package com.finance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.dto.FinancialRescordsDTO;
import com.finance.entity.FinancialRecords;
import com.finance.service.FinancialService;

import io.swagger.v3.oas.annotations.tags.Tag;
@Tag(name="Financial Apis")
@RestController
@RequestMapping("/financialrecord")
public class FinancialRecordController {
	@Autowired
	private FinancialService fService;
	
	
	@PostMapping("/add/{id}")
	public ResponseEntity<FinancialRecords> addFRecord(@RequestBody FinancialRecords fRecord,@PathVariable("id") String id){
		return new ResponseEntity<>(fService.addRecord(fRecord,id),HttpStatus.CREATED);
	}
	
	@GetMapping("/allRecord")
	public ResponseEntity<List<FinancialRecords>> allFinancialRecord(){
		return new ResponseEntity<>(fService.allFinancialRecord(),HttpStatus.OK);
	}
	
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteRecord(@PathVariable("id") String id ){
		return new ResponseEntity<>(fService.deleteRecord(id),HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<FinancialRecords> updateRecord(@RequestBody FinancialRescordsDTO frDTO, @PathVariable("id") String id){
		return new ResponseEntity<>(fService.updateRecord(frDTO,id),HttpStatus.OK);
	}
// getting records by category 
	@GetMapping("getRecordByCategory/{category}")
	public ResponseEntity<List<FinancialRecords>> getRecordSByCategory(@PathVariable("category") String category ){
		return new ResponseEntity<>(fService.getRecordsByCategory(category),HttpStatus.OK);
	}
	// getting records by type
	
	@GetMapping("getRecordByType/{type}")
	public ResponseEntity<List<FinancialRecords>> getRecordSByType(@PathVariable("type") String type ){
		return new ResponseEntity<>(fService.getRecordsByType(type),HttpStatus.OK);
	}
	// getting records by date
	@GetMapping("getRecordByDate/{date}")
	public ResponseEntity<List<FinancialRecords>> getRecordSByDate(@PathVariable("date") String date ){
		return new ResponseEntity<>(fService.getRecordsByDate(date),HttpStatus.OK);
	}
	
}

