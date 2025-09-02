package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "location")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long locationId;

    private String zoneName;
    private Float xCoord;
    private Float yCoord;
    private Float zCoord;

    private Integer xNumber;
    private Integer yNumber;
    private Integer zNumber;

    private LocalDateTime updatedAt;
}
