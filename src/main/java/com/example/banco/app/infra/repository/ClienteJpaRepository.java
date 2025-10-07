package com.example.banco.app.infra.repository;


import com.example.banco.app.infra.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ClienteJpaRepository extends JpaRepository<ClienteEntity, Long> {
}
