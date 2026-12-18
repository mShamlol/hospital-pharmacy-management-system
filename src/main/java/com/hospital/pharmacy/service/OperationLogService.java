package com.hospital.pharmacy.service;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

import com.hospital.pharmacy.entity.OperationLog;
import com.hospital.pharmacy.entity.Staff;
import com.hospital.pharmacy.repository.OperationLogRepository;

@Service
public class OperationLogService {
	private final OperationLogRepository operationLogRepository;
	
	public OperationLogService(OperationLogRepository operationLogRepository){
		this.operationLogRepository = operationLogRepository;
	}
	
	public OperationLog recordOperation(OperationLog operationLog, Staff user){
		if(operationLog == null){
			throw new IllegalArgumentException("Operation can't be null.");
		}
		if(user == null){
			throw new IllegalArgumentException("Must specify a user.");
		}
		if(operationLog.getActionType() == null || operationLog.getActionType().isBlank()){
		    throw new IllegalArgumentException("Action type can't be empty.");
		}
		operationLog.setActionType(operationLog.getActionType().trim());
		operationLog.setUser(user);
		operationLog.setCreatedAt(LocalDateTime.now());
		return operationLogRepository.save(operationLog);
	}
	
	public List<OperationLog> getAllOperationLogs() {
	    return operationLogRepository.findAll(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC,"createdAt"));
	}
}
