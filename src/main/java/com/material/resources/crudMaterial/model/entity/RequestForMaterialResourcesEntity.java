package com.material.resources.crudMaterial.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "request_for_material_resources", schema = "work")
@NoArgsConstructor
@Data
public class RequestForMaterialResourcesEntity {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull
    @Column(name = "material_resources_id")
    private Long materialResourcesId;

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
    @Column(name = "required_quantity")
    private BigDecimal requiredQuantity;

    @Column(name = "create_date")
    private LocalDateTime createDate;

}
