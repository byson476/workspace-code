package com.itwill.transaction.spring;

import java.util.List;

import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
@Transactional
public interface EmployeeService {
	public abstract void registerEmployee(Employee emp);
	public abstract void deleteEmployee(int id);
	public abstract void udpateEmployee(Employee emp);
	public abstract List<Employee> getEmps();
	@Transactional(propagation = Propagation.REQUIRED,
					isolation = Isolation.READ_COMMITTED,
					rollbackFor = RuntimeException.class)
	public abstract void increaseSalaryForAllUnCheckedException();
	@Transactional(propagation = Propagation.MANDATORY,
				   isolation = Isolation.READ_COMMITTED,
				   rollbackFor = {RuntimeException.class,CustomException.class})
	public abstract void increaseSalaryForAllCheckedException() 
			throws Exception;
}