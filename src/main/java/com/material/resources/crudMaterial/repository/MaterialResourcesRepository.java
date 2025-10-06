package com.material.resources.crudMaterial.repository;


import com.material.resources.crudMaterial.model.entity.MaterialResourcesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaterialResourcesRepository extends JpaRepository<MaterialResourcesEntity, Long> {
    MaterialResourcesEntity findMaterialResourceById(Long id);
}
