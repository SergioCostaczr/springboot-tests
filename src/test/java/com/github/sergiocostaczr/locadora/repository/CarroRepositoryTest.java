package com.github.sergiocostaczr.locadora.repository;

import com.github.sergiocostaczr.locadora.entity.CarroEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest // Diz ao test que vai subir o contexto da aplicação spring boot so com a parte de jpa.
@ActiveProfiles("test") // Habilita o profile definido.
class CarroRepositoryTest {

    @Autowired
    CarroRepository carroRepository;

    CarroEntity carroEntity;

    @BeforeEach
    void setUp(){
        carroEntity = new CarroEntity("Civic", 200.0, 2029);
    }

    @Test
    void deveSalvarUmCarro(){
        CarroEntity entity = new CarroEntity("Sedan", 100,2025);

        carroRepository.save(entity);

        Assertions.assertNotNull(entity.getId());
    }

    @Test
    void deveBuscarCarroPorId(){
        CarroEntity carroEntity = new CarroEntity("Civic", 200.0, 2029);
        CarroEntity carroSave = carroRepository.save(carroEntity);

        Optional<CarroEntity> byId = carroRepository.findById(carroSave.getId());

        org.assertj.core.api.Assertions.assertThat(byId).isPresent();
        org.assertj.core.api.Assertions.assertThat(byId.get().getModelo()).isEqualTo("Civic");
    }

    @Test
    void deveAtualizarCarro(){
        CarroEntity carroPersistido = carroRepository.save(carroEntity);

        carroPersistido.setAno(2099);

        CarroEntity carroAtualizado = carroRepository.save(carroPersistido);

        Assertions.assertEquals(carroAtualizado.getAno(),2099);
    }


    @Test
    void deveDeletarCarro(){
        CarroEntity save = carroRepository.save(carroEntity);

        carroRepository.deleteById(save.getId());

        Optional<CarroEntity> byId = carroRepository.findById(save.getId());

        org.assertj.core.api.Assertions.assertThat(byId).isEmpty();

    }

}