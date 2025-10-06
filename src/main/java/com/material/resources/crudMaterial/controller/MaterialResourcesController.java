package com.material.resources.crudMaterial.controller;



import com.material.resources.crudMaterial.model.dto.MaterialResourcesDto;
import com.material.resources.crudMaterial.service.MaterialResourcesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Контроллер материальных ресурсов")
@RequestMapping("/material/resources")
@RestController
public class MaterialResourcesController {
    private final MaterialResourcesService materialResourcesService;

    @Autowired
    public MaterialResourcesController(MaterialResourcesService materialResourcesService) {
        this.materialResourcesService = materialResourcesService;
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

    @Operation(description = "Изменение материального ресурса")
    @PutMapping("/update")
    public ResponseEntity<String> updateResources(@RequestBody MaterialResourcesDto materialResourcesDto){
        return materialResourcesService.updateMaterialResources(materialResourcesDto);
    }

    @Operation(description = "Удаление материального ресурса")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMaterialResources(@PathVariable Long id){
        return materialResourcesService.deleteMaterialResources(id);
    }

}
