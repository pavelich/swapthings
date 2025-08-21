package com.swapthings.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class Swap {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "item1_id")
    private Item item1;

    @ManyToOne
    @JoinColumn(name = "item2_id")
    private Item item2;

    private LocalDateTime swapDate;

    @Enumerated(EnumType.STRING)
    private SwapStatus status;

    public enum SwapStatus {
        PENDING, COMPLETED, CANCELLED
    }
}