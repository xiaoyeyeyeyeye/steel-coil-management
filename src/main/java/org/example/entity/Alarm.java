package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "alarm")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Alarm {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long alarmId;

    @ManyToOne
    @JoinColumn(name = "coil_id")
    private SteelCoil coil;

    private String message;

    @Enumerated(EnumType.STRING)
    private AlarmType alarmType;

    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private ManualResult manualResult;

    public enum AlarmType {
        LOCATION_MISMATCH, HARDWARE_ERROR, OTHER
    }

    public enum ManualResult {
        未处理, 忽略, 已解决
    }
}
