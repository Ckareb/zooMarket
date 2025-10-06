package com.material.resources.auth.repository;

import com.material.resources.auth.model.entity.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<UsersEntity, Long> {
    UsersEntity findByLogin(String login);
    boolean existsByLogin(String login);
}
