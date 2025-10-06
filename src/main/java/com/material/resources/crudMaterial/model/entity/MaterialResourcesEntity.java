package com.material.resources.crudMaterial.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "material_resources", schema = "work")
@NoArgsConstructor
@Data
public class MaterialResourcesEntity {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull
    @Column(name = "code")
    private String code;

    @NonNull
    @Column(name = "name")
    private String name;

    @Column(name = "notes")
    private String notes;

    @NonNull
    @Column(name = "price")
    private BigDecimal price;

    @NonNull
    @Column(name = "quantity")
    private BigDecimal quantity;

    @Column(name = "create_date")
    private LocalDateTime createDate;
}
