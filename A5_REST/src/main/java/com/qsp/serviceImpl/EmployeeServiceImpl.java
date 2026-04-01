package com.qsp.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.qsp.dtos.EmployeeInputDto;
import com.qsp.entity.Employee;
import com.qsp.modelmapper.EmployeeModelMapperUtil;
import com.qsp.repository.EmployeeRepository;
import com.qsp.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepository emprepo;
	
	@Autowired
	private EmployeeModelMapperUtil empMapper;

	@Override
	public String saveEmployeeService(EmployeeInputDto dto) {
		Employee emp=empMapper.employeeInputDtoToEmployeeEntity(dto);
		emp=emprepo.save(emp);
		return "Employee save with id : " + emp.getId();
	}
}
