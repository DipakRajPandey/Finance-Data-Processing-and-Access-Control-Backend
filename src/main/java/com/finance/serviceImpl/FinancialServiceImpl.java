package com.finance.serviceImpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finance.dto.FinancialRescordsDTO;
import com.finance.entity.FinancialRecords;
import com.finance.entity.Role;
import com.finance.entity.Type;
import com.finance.entity.Users;
import com.finance.exception.ResourceNotFoundException;
import com.finance.repository.FinancialResordsRepository;
import com.finance.repository.UsersRepository;
import com.finance.service.FinancialService;
@Service
public class FinancialServiceImpl implements FinancialService  {
@Autowired
private UsersRepository userRepo;

@Autowired 
private FinancialResordsRepository fRepo;
	@Override
	public FinancialRecords addRecord(FinancialRecords fRecord, String id) {
		// TODO Auto-generated method stub
		Users user=userRepo.findByEmail(id).orElse(null);
		if(user==null) {
			throw new ResourceNotFoundException("User of given email is "+id+ " does not exist");		
		}
		
		if(user.getRole().equals(Role.USER) && user.getActive()!=true) {
			throw new ResourceNotFoundException("User of given email is "+id+ " not Active");		

		}
		
		FinancialRecords fR=new FinancialRecords();
		fR.setAmount(fRecord.getAmount());
		fR.setCategory(fRecord.getCategory());
		fR.setDate(LocalDate.now());
		
		String type=fRecord.getType().toString();
		if( type!= null) {
		 switch(type) {
	        case "INCOME":
	        	fR.setType(Type.INCOME);
	        	break;
	        case "EXPENSE" :
	        	fR.setType(Type.EXPENSE);
	        	break;
	        default:
	        	throw new IllegalArgumentException("Unknown type: " + fRecord.getType());
	    }
		}
		fR.setNote(fRecord.getNote());
		fR.setCreatedBy(user);
		return fRepo.save(fR);
	
	}
	@Override
	public List<FinancialRecords> allFinancialRecord() {
		// TODO Auto-generated method stub
		List<FinancialRecords> fRecords=fRepo.findAll();
		if(fRecords.size()<1) {
			throw new ResourceNotFoundException("No Financial Record present yet.");
		}
		return fRecords;
	}
	@Override
	public String deleteRecord(String id) {
		// TODO Auto-generated method stub
		FinancialRecords fRecord=fRepo.findById(Long.valueOf(id)).orElseThrow(()->new ResourceNotFoundException("No Financial Record present"));
		
		fRepo.delete(fRecord);
		return "Record Deleted Successfuly";
	}
	@Override
	public FinancialRecords updateRecord(FinancialRescordsDTO frDTO, String id) {
		// TODO Auto-generated method stub
		FinancialRecords fRecord=fRepo.findById(Long.valueOf(id)).orElseThrow(()->new ResourceNotFoundException("No Financial Record present"));
		
		if(frDTO.getAmount() >=0.0 ) {
			fRecord.setAmount(frDTO.getAmount());
		}
		
		if(frDTO.getCategory() !=null && !frDTO.getCategory().isBlank() ) {
			fRecord.setCategory(frDTO.getCategory());
		}
		
		if(frDTO.getNote() !=null && !frDTO.getNote().isBlank() ) {
			fRecord.setNote(frDTO.getNote());
		}
		
		if(frDTO.getType()!=null && frDTO.getType().equals("INCOME") ) {
			fRecord.setType(Type.INCOME);
		}
		if(frDTO.getType()!=null && frDTO.getType().equals("EXPENSE") ) {
			fRecord.setType(Type.EXPENSE);
		}
		
		
		return fRepo.save(fRecord);
	}
	@Override
	public List<FinancialRecords> getRecordsByCategory(String category) {
		// TODO Auto-generated method stub
		List<FinancialRecords> fRecords=fRepo.findByCategory(category);
		if(fRecords.size()<1) {
		throw new ResourceNotFoundException("No Financial Record present of category  "+category);
		}
		return fRecords;
	}
	@Override
	public List<FinancialRecords> getRecordsByType(String type) {
		// TODO Auto-generated method stub
		Type typeEnum;

		try {
		    typeEnum = Type.valueOf(type.toUpperCase());
		} catch (Exception e) {
		    throw new IllegalArgumentException("Invalid type: " + type);
		}
		List<FinancialRecords> fRecords=fRepo.findByType(typeEnum);
		if(fRecords.size()<1) {
		throw new ResourceNotFoundException("No Financial Record present of category  "+type);
		}
		return fRecords;
	
	}
	@Override
	public List<FinancialRecords> getRecordsByDate(String date) {
		// TODO Auto-generated method stub
		LocalDate localDate = LocalDate.parse(date);

	    List<FinancialRecords> records = fRepo.findByDate(localDate);

	    if(records.isEmpty()) {
	        throw new ResourceNotFoundException("No records found for date " + date);
	    }

	    return records;

		
	}
}
