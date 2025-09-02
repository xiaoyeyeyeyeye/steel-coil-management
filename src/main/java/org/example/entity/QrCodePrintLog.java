package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "qr_code_print_log")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QrCodePrintLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long printId;

    @ManyToOne
    @JoinColumn(name = "coil_id")
    private SteelCoil coil;

    @ManyToOne
    @JoinColumn(name = "operator_id")
    private User operator;

    private LocalDateTime printTime;
    private String reason;
}
