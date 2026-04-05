package com.github.sergiocostaczr.locadora.repository;

import com.github.sergiocostaczr.locadora.entity.CarroEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest // Diz ao test que vai subir o contexto da aplicação spring boot so com a parte de jpa.
@ActiveProfiles("test") // Habilita o profile definido.
class CarroRepositoryTest {

    @Autowired
    CarroRepository carroRepository;

    @Test
    void deveSalvarUmCarro(){
        CarroEntity entity = new CarroEntity("Sedan", 100);

        carroRepository.save(entity);

        Assertions.assertNotNull(entity.getId());
    }
}