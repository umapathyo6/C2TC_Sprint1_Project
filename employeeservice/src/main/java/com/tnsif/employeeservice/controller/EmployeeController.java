package com.tnsif.employeeservice.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tnsif.employeeservice.entity.Employee;
import com.tnsif.employeeservice.service.EmployeeService;



@RestController 
public class EmployeeController {
	@Autowired 
	private EmployeeService employeeService;

	// Retrieve operation (retrieving all employees)
	@GetMapping("/employeeservice")    //("/api/Employees") // used to retrieve resource from server.
	public List<Employee> listAll() {
		return employeeService.listAll();
	}

	// Retrieve Operation (retrieving employee by id)
	@GetMapping("/employeeservice/{id}")
	public ResponseEntity<Employee> get(@PathVariable Integer id) {
		try {
			Employee employee = employeeService.get(id);
			return new ResponseEntity<Employee>(employee, HttpStatus.OK);
		} catch (NoSuchElementException e) {
			return new ResponseEntity<Employee>(HttpStatus.NOT_FOUND);
		}

	}

	// Create Operation
	 @PostMapping("/employeeservice")
	    public ResponseEntity<?> add(@RequestBody Employee employee) {
		 employeeService.save(employee);
	        return new ResponseEntity<>(HttpStatus.CREATED);
	    }


	// Update Operation
	 @PutMapping("/employeeservice/{id}")
	 public ResponseEntity<?> update(@RequestBody Employee employee, @PathVariable Integer id) {
	     try {
	         Employee existingEmployee = employeeService.get(id);

	         existingEmployee.setName(employee.getName());
	         existingEmployee.setPosition(employee.getPosition());
	         existingEmployee.setSalary(employee.getSalary());

	         // Newly added fields
	         existingEmployee.setDepartment(employee.getDepartment());
	         existingEmployee.setEmail(employee.getEmail());
	         existingEmployee.setPhoneNumber(employee.getPhoneNumber());
	         existingEmployee.setDateOfJoining(employee.getDateOfJoining());
	         existingEmployee.setExperience(employee.getExperience());
	         existingEmployee.setAddress(employee.getAddress());

	         employeeService.save(existingEmployee);

	         return new ResponseEntity<>(HttpStatus.OK);
	     } catch (NoSuchElementException e) {
	         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	     }
	 }


	// Delete Operation // It Maps the HTTP DELETE requests
	@DeleteMapping("/employeeservice/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        try {
        	employeeService.delete(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
