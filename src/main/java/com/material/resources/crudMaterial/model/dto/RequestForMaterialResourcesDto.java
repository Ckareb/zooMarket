package com.material.resources.crudMaterial.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class RequestForMaterialResourcesDto {
    @Schema(description = "Id запроса материального ресурса")
    private Long id;

    @Schema(description = "Id материального ресурса")
    private Long materialResourcesId;

    @Schema(description = "Код материального ресурса")
    private String code;

    @Schema(description = "Наименование материального ресурса")
    private String name;

    @Schema(description = "Описание материального ресурса")
    private String notes;

    @Schema(description = "Цена материального ресурса")
    private BigDecimal price;

    @Schema(description = "Количество материального ресурса")
    private BigDecimal quantity;

    @Schema(description = "Дата создания материального ресурса")
    private LocalDateTime createDate;
}
