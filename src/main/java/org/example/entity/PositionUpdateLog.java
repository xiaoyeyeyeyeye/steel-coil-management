package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "position_update_log")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PositionUpdateLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;

    @ManyToOne
    @JoinColumn(name = "coil_id", nullable = false)
    private SteelCoil coil;

    @ManyToOne
    @JoinColumn(name = "old_location")
    private Location oldLocation;

    @ManyToOne
    @JoinColumn(name = "new_location")
    private Location newLocation;

    @Enumerated(EnumType.STRING)
    private UpdateSource updateSource;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    private User updatedBy;

    private LocalDateTime updatedAt;

    public enum UpdateSource {
        MANUAL, CAMERA, GPS
    }
}
