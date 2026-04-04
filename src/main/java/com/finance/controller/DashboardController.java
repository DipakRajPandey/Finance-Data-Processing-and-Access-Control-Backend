package com.finance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.dto.DashboardDTO;
import com.finance.service.FinancialService;

import io.swagger.v3.oas.annotations.tags.Tag;
@Tag(name="Dashboard apis")
@RestController
@RequestMapping("/dashboard")
public class DashboardController {
	@Autowired
	private FinancialService fService;
	
@GetMapping("/records")
public ResponseEntity<DashboardDTO> dashBoardData(){
	return new  ResponseEntity<>(fService.getDashboardDetails(),HttpStatus.OK);
}
}
