package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "location_contrast")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LocationContrast {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long contrastId;

    @ManyToOne
    @JoinColumn(name = "coil_id")
    private SteelCoil coil;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    @Enumerated(EnumType.STRING)
    private SteelCoil.Status status;

    @Enumerated(EnumType.STRING)
    private ContrastResult contrastResult;

    private LocalDateTime createdAt;

    public enum ContrastResult {
        匹配, 不匹配
    }
}
