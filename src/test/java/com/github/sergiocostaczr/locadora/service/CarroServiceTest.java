package com.github.sergiocostaczr.locadora.service;

import com.github.sergiocostaczr.locadora.entity.CarroEntity;
import com.github.sergiocostaczr.locadora.repository.CarroRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CarroServiceTest {

    @InjectMocks
    CarroService carroService; // Instancia a classe e nela instancia um "mock" de uma dependencia

    @Mock // implementação vazia
    CarroRepository carroRepository;

    @Test
    void deveSalvarUmCarro(){
        Mockito.when(carroRepository
                .findById(1L)).thenReturn(Optional.of(new CarroEntity("Test mock",10.2,2020)));

    }

}