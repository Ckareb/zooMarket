package com.material.resources.crudMaterial.service;


import com.material.resources.crudMaterial.model.dto.RequestForMaterialResourcesDto;
import com.material.resources.crudMaterial.model.entity.MaterialResourcesEntity;
import com.material.resources.crudMaterial.model.entity.RequestForMaterialResourcesEntity;
import com.material.resources.crudMaterial.model.mapper.MaterialResourcesMapper;
import com.material.resources.crudMaterial.repository.RequestForMaterialResourcesRepository;
import com.material.resources.exception.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class RequestForMaterialResourcesService {
    private final BigDecimal requestQuantity = BigDecimal.valueOf(100);

    private final RequestForMaterialResourcesRepository forMaterialResourcesRepository;
    public RequestForMaterialResourcesService(RequestForMaterialResourcesRepository forMaterialResourcesRepository) {
        this.forMaterialResourcesRepository = forMaterialResourcesRepository;
    }

    public boolean getCanFindRequest(Long materialResourcesId) {
        if (materialResourcesId == null) {
            throw new EntityNotFoundException("Продукт не найден", MaterialResourcesEntity.class);
        }
        return forMaterialResourcesRepository.existsByMaterialResourcesId(materialResourcesId);
    }


    public ResponseEntity<String> createRequest(RequestForMaterialResourcesDto dto) {
        RequestForMaterialResourcesEntity materialResourcesEntity = MaterialResourcesMapper.INSTANCE.toEntity(dto);
        materialResourcesEntity.setRequiredQuantity(requestQuantity);
        forMaterialResourcesRepository.save(materialResourcesEntity);
        return ResponseEntity.ok("Количество материалов осталось: " + dto.getQuantity() + ". Отправлен запрос на получение");
    }
}
