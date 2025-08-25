package com.task.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.task.jpa.entity.Employee;
import com.task.repo.EmployeeRepo;
import com.task.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
    private EmployeeRepo employeeRepo;
	
	@Override
	public ResponseEntity<List<Employee>> getAllEmployees(){
		try {
	        List<Employee> list= this.employeeRepo.findAll();
	        if(list.isEmpty()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	        }else {
	        	 return ResponseEntity.ok(list);
	        }
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	@Override
	public ResponseEntity<Optional<Employee>> getEmployeeById(int id) {
	    try {
	        Optional<Employee> optional = this.employeeRepo.findById(id);
	        if (optional.isPresent()) {
                return ResponseEntity.ok(optional);
	        }else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			}
	    } catch (Exception e) {
	    	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	    }
    }
	
	
	@Override
	 public ResponseEntity<Employee> addEmployee(Employee e) {
		 try {
			 if(e.getAddress()==null || e.getName()==null)
			 {
				 return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
			 }
			 employeeRepo.save(e);
			 return ResponseEntity.status(HttpStatus.CREATED).body(e);
			 

		} catch (Exception e2) {
	    	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
		 
	        
	        

	}
	 @Override
	public ResponseEntity<Void> deleteEmployee(int id) { 
		try {
			Optional<Employee> existing= employeeRepo.findById(id);
		   	   if(existing.isPresent()) {
		   		   employeeRepo.deleteById(id);
		   		   return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		   	   }else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
       
	}
	 @Override
	public ResponseEntity<Employee> updateEmployee(Employee employee, int id) {
		 try {
			Optional<Employee> existing= employeeRepo.findById(id);
			if (existing.isPresent()) {
				employee.setId(id);
		        Employee updated= employeeRepo.save(employee);
		        return ResponseEntity.ok(updated);
			}else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
		
    }
	

}
