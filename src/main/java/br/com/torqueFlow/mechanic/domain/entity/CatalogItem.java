package br.com.torqueFlow.mechanic.domain.entity;

import br.com.torqueFlow.mechanic.domain.enums.VehicleType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "catalog_item")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class CatalogItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    private VehicleType applicableType;

    private Double basePrice;
}
