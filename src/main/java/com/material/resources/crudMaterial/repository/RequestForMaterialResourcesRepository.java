package com.material.resources.crudMaterial.repository;

import com.material.resources.crudMaterial.model.entity.MaterialResourcesEntity;
import com.material.resources.crudMaterial.model.entity.RequestForMaterialResourcesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequestForMaterialResourcesRepository extends JpaRepository<RequestForMaterialResourcesEntity, Long> {
    boolean existsByMaterialResourcesId(Long materialResourcesId);
}
