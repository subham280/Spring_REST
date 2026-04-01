package com.qsp.modelmapper;

import com.qsp.dtos.EmployeeInputDto;
import com.qsp.entity.Employee;

public class EmployeeModelMapperUtil {
	public Employee employeeInputDtoToEmployeeEntity(EmployeeInputDto dto) {
		Employee emp=new Employee();
		emp.setName(dto.getName());
		emp.setAddress(dto.getAddress());
		emp.setSalary(dto.getSalary());
		emp.setYoe(dto.getYoe());
		emp.setActive(true);
		return emp;
		
	}
}
