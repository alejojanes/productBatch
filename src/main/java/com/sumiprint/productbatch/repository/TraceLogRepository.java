package com.sumiprint.productbatch.repository;

import com.sumiprint.productbatch.model.TraceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TraceLogRepository extends JpaRepository<TraceLog, Long> {



}
