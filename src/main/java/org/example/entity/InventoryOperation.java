package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_operation")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryOperation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long operationId;

    @ManyToOne
    @JoinColumn(name = "coil_id", nullable = false)
    private SteelCoil coil;

    @Enumerated(EnumType.STRING)
    private OperationType operationType;

    @ManyToOne
    @JoinColumn(name = "operator_id")
    private User operator;

    private LocalDateTime operationTime;
    private String remarks;

    public enum OperationType {
        IN, OUT
    }
}
