package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "steel_coil")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SteelCoil {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long coilId;

    @Column(nullable = false, unique = true)
    private String coilNo;

    private String coilName;
    private String coilGrade;
    private String coilSize;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    @ManyToOne
    @JoinColumn(name = "manufacturer_id")
    private Manufacturer manufacturer;

    private String remark;

    public enum Status {
        在库, 已出库, 废弃
    }
}
