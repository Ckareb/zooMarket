package com.material.resources.crudMaterial.service;


import com.material.resources.auth.service.AuthService;
import com.material.resources.crudMaterial.model.dto.MaterialResourcesDto;
import com.material.resources.crudMaterial.model.dto.RequestForMaterialResourcesDto;
import com.material.resources.crudMaterial.model.entity.MaterialResourcesEntity;
import com.material.resources.crudMaterial.model.mapper.MaterialResourcesMapper;
import com.material.resources.crudMaterial.repository.MaterialResourcesRepository;
import com.material.resources.exception.AccessDeniedException;
import com.material.resources.exception.EntityNotFoundException;
import com.material.resources.exception.IncorrectVariableException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class MaterialResourcesService {

    private final MaterialResourcesRepository materialResourcesRepository;
    public final RequestForMaterialResourcesService requestForMaterialResourcesService;
    public MaterialResourcesService(MaterialResourcesRepository materialResourcesRepository,
                                    RequestForMaterialResourcesService requestForMaterialResourcesService) {
        this.materialResourcesRepository = materialResourcesRepository;
        this.requestForMaterialResourcesService = requestForMaterialResourcesService;
    }

    public MaterialResourcesDto getMaterialResources(Long id) {
        if (AuthService.getCurrentLogin() == null) {
            throw new AccessDeniedException();
        }
        if (id == null) {
            throw new EntityNotFoundException("Продукт не выбран", MaterialResourcesEntity.class);
        }
        MaterialResourcesEntity entity = materialResourcesRepository.findMaterialResourceById(id);
        if (entity == null) {
            throw new EntityNotFoundException("Данные продукт не найден", MaterialResourcesEntity.class);
        }
        MaterialResourcesDto dtos = MaterialResourcesMapper.INSTANCE.fromEntity(entity);
        return  dtos;
    }

    public Page<MaterialResourcesDto> getAllMaterialResources(long page, long size) {
        if (AuthService.getCurrentLogin() == null) {
            throw new AccessDeniedException();
        }
        Pageable pageable = PageRequest.of((int) page, (int) size);
        List<MaterialResourcesEntity> entities = materialResourcesRepository.findAll();
        if (entities.isEmpty()) {
            throw new EntityNotFoundException("Данные продукты не найдены", MaterialResourcesEntity.class);
        }
        List<MaterialResourcesDto> dtos = new ArrayList<>();
        for (MaterialResourcesEntity entity : entities) {
            dtos.add(MaterialResourcesMapper.INSTANCE.fromEntity(entity));
        }
        long total = dtos.size() < pageable.getPageSize() ?
                dtos.size() : materialResourcesRepository.count();
        return  new PageImpl<>(dtos, pageable, total);
    }

    public ResponseEntity<String> createMaterialResources(MaterialResourcesDto materialResourcesDto) {
        if (AuthService.getCurrentLogin() == null) {
            throw new AccessDeniedException();
        }
        checkMaterialResourcesDto(materialResourcesDto);
        MaterialResourcesEntity materialResourcesEntity = MaterialResourcesMapper.INSTANCE.toEntity(materialResourcesDto);
        materialResourcesEntity.setId(null);
        materialResourcesRepository.save(materialResourcesEntity);
        return ResponseEntity.ok("Материал успешно сохранен");
    }

    public ResponseEntity<String> updateMaterialResources(MaterialResourcesDto materialResourcesDto) {
        if (AuthService.getCurrentLogin() == null) {
            throw new AccessDeniedException();
        }

        checkMaterialResourcesDto(materialResourcesDto);

        if (materialResourcesDto.getId() == null) {
            throw new IncorrectVariableException("Продукт не выбран");
        }

        MaterialResourcesEntity materialResourcesFromDB = materialResourcesRepository.findMaterialResourceById(materialResourcesDto.getId());

        if (materialResourcesFromDB == null) {
            throw new EntityNotFoundException("Продукт не найден", MaterialResourcesEntity.class);
        }

        BigDecimal resultQuantity = materialResourcesFromDB.getQuantity().subtract(materialResourcesDto.getQuantity());

        if (resultQuantity.compareTo(BigDecimal.TEN) <= 0
                && !requestForMaterialResourcesService.getCanFindRequest(materialResourcesFromDB.getId())){
            materialResourcesDto.setQuantity(resultQuantity);
            RequestForMaterialResourcesDto request = MaterialResourcesMapper.INSTANCE.toDto(materialResourcesDto);
            materialResourcesFromDB.setQuantity(resultQuantity);
            materialResourcesRepository.save(materialResourcesFromDB);
            return requestForMaterialResourcesService.createRequest(request);
        } else if (resultQuantity.compareTo(BigDecimal.ZERO) < 0){
            throw new IncorrectVariableException("Оставшееся количество материалов на складе = " + materialResourcesFromDB.getQuantity());
        }

        materialResourcesFromDB.setQuantity(resultQuantity);
        materialResourcesRepository.save(materialResourcesFromDB);
        return ResponseEntity.ok("Материал успешно изменен");
    }

    public ResponseEntity<String> deleteMaterialResources(Long id) {
        if (AuthService.getCurrentLogin() == null) {
            throw new AccessDeniedException();
        }
        materialResourcesRepository.deleteById(id);
        return ResponseEntity.ok("Материал успешно удален");
    }

    private void checkMaterialResourcesDto(MaterialResourcesDto materialResourcesDto) {
        if (materialResourcesDto.getCode() == null) {
            throw new IncorrectVariableException("Не указан код");
        }

        if (materialResourcesDto.getName() == null || materialResourcesDto.getName().isEmpty()) {
            throw new IncorrectVariableException("Не указано название");
        }

        if (materialResourcesDto.getPrice() == null) {
            throw new IncorrectVariableException("Не указана цена");
        }

        if (materialResourcesDto.getQuantity() == null) {
            throw new IncorrectVariableException("Не указано количество");
        }

        if (materialResourcesDto.getQuantity().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IncorrectVariableException("Количество не может быть больше 0");
        }
    }
}
