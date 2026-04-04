package com.github.sergiocostaczr.locadora.repository;

import com.github.sergiocostaczr.locadora.entity.CarroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarroRepository extends JpaRepository<CarroEntity, Long> {
}
