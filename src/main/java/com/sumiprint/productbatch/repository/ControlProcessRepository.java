package com.sumiprint.productbatch.repository;


import com.sumiprint.productbatch.model.ControlProcess;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface ControlProcessRepository extends JpaRepository<ControlProcess, Long> {

    @Transactional
    @Modifying
    @Query(value="UPDATE CONTROL_PROCESS SET LASTDATE = ?1, LASTID = ?2 WHERE PROCESS = ?3",nativeQuery = true)
    int updateControl(LocalDateTime lastDate, String fechacreacion, String process);

}
