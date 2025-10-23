package br.com.torqueFlow.mechanic.domain.entity;

import br.com.torqueFlow.mechanic.domain.enums.TuningStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tuning_job")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TuningJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @ManyToOne(optional = false)
    @JoinColumn(name = "catalog_item_id")
    private CatalogItem catalogItem;

    @Enumerated(EnumType.STRING)
    private TuningStatus status;

    private LocalDateTime scheduledAt;
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;

    @Column(length = 1000)
    private String notes;

    @Column(nullable = false, updatable = false)
    private String processInstanceId;
}
