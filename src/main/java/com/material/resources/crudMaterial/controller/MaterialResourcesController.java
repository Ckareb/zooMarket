package com.material.resources.crudMaterial.controller;



import com.material.resources.crudMaterial.model.dto.MaterialResourcesDto;
import com.material.resources.crudMaterial.service.MaterialResourcesService;
import com.material.resources.crudMaterial.service.RequestForMaterialResourcesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Контроллер материальных ресурсов")
@RequestMapping("/material/resources")
@RestController
public class MaterialResourcesController {
    private final MaterialResourcesService materialResourcesService;
    private final RequestForMaterialResourcesService requestForMaterialResourcesService;

    @Autowired
    public MaterialResourcesController(MaterialResourcesService materialResourcesService,
                                       RequestForMaterialResourcesService requestForMaterialResourcesService) {
        this.materialResourcesService = materialResourcesService;
        this.requestForMaterialResourcesService = requestForMaterialResourcesService;
    }

    @Operation(description = "Получение материального ресурса")
    @GetMapping("/{id}")
    public MaterialResourcesDto getMaterialResources(@PathVariable Long id){
        return materialResourcesService.getMaterialResources(id);
    }

    @Operation(description = "Получение материальных ресурсов")
    @GetMapping("/all")
    public Page<MaterialResourcesDto> getAllMaterialResources(@RequestParam(defaultValue = "0") long page,
                                                              @RequestParam(defaultValue = "10") long size){
        return materialResourcesService.getAllMaterialResources(page, size);
    }

    @Operation(description = "Создание материального ресурса")
    @PostMapping("/create")
    public ResponseEntity<String> createMaterialResources(@RequestBody MaterialResourcesDto materialResourcesDto){
            return materialResourcesService.createMaterialResources(materialResourcesDto);
    }

    @Operation(description = "Изменение количества материального ресурса")
    @PutMapping("/update-quantity/{id}")
    public ResponseEntity<String> updateResources(@RequestBody BigDecimal quantity, @PathVariable Long id){
        return materialResourcesService.updateQuantityMaterialResources(quantity, id);
    }

    @Operation(description = "Создание материального ресурса")
    @PutMapping("/update")
    public ResponseEntity<String> updateMaterialResources(@RequestBody MaterialResourcesDto materialResourcesDto){
        return materialResourcesService.updateMaterialResources(materialResourcesDto);
    }

    @Operation(description = "Удаление материального ресурса")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMaterialResources(@PathVariable Long id){
        return materialResourcesService.deleteMaterialResources(id);
    }

    @Operation(description = "Можно ли изменить материальный ресурс")
    @GetMapping("/can-change/{id}")
    public boolean existsRequestForMaterialResources(@PathVariable Long id){
        return !requestForMaterialResourcesService.existsRequestByMaterialResourcesId(id);
    }
}
