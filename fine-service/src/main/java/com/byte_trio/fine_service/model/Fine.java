package com.byte_trio.fine_service.model;

import jakarta.persistence.Entity;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@Entity
public class Fine {

    @Id
    private String id;
    private String memberId;
    private double amount;
    private String reason;
    private boolean paidStatus;
}
