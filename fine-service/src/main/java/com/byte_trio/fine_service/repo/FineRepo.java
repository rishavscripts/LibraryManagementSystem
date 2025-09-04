package com.byte_trio.fine_service.repo;

import com.byte_trio.fine_service.model.Fine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface FineRepo extends JpaRepository<Fine, String> {

    @Modifying
    @Transactional
    @Query("DELETE FROM Finedb s WHERE s.paidStatus = true")
    void deletefine();
}
