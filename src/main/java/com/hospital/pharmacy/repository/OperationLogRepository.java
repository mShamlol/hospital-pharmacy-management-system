package com.hospital.pharmacy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.pharmacy.entity.OperationLog;

public interface OperationLogRepository extends JpaRepository<OperationLog, Long>{

}
