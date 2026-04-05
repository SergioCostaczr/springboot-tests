package com.github.sergiocostaczr.locadora.service;

import com.github.sergiocostaczr.locadora.entity.CarroEntity;
import com.github.sergiocostaczr.locadora.repository.CarroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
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
        CarroEntity carroEntity = new CarroEntity("Sedan",10.9,2090);
        carroEntity.setId(1L);

        Mockito.when(carroRepository.save(Mockito.any())).thenReturn(carroEntity);

        CarroEntity carroSalvo = carroService.salvar(carroEntity);

        assertNotNull(carroSalvo);
        assertEquals("Sedan",carroSalvo.getModelo());

        // verifica se chama o carroRepository.save
        Mockito.verify(carroRepository).save(Mockito.any());
    }

    @Test
    void deveDarErroAoTentarSalvarCarroComDiariaNegativa(){
        CarroEntity carroEntity = new CarroEntity("Sedan",0,2090);


        Throwable erro = org.assertj.core.api.Assertions.catchThrowable(() -> carroService.salvar(carroEntity));

        org.assertj.core.api.Assertions.assertThat(erro).isInstanceOf(IllegalArgumentException.class);

        Mockito.verify(carroRepository, Mockito.never()).save(Mockito.any());
    }

    @Test
    void deveAtualizarCarroComSucesso(){
        CarroEntity carroExistente = new CarroEntity("Gol",80.0,2090);
        Mockito.when(carroRepository.findById(1L)).thenReturn(Optional.of(carroExistente));


        CarroEntity carroAtualizado = new CarroEntity("Sedan",0,2020);
        carroAtualizado.setId(1L);
        Mockito.when(carroRepository.save(Mockito.any())).thenReturn(carroAtualizado);

        CarroEntity carro = new CarroEntity("Sedan",0,2020);
        Long id = 1L;

        CarroEntity result = carroService.atualizar(id, carro);

        assertEquals("Sedan",result.getModelo());

        // Verifica se o mock carroRepository usou .save
        Mockito.verify(carroRepository).save(Mockito.any());

    }

    @Test
    void deveDarErroAoTentarAtualizarCarroInexistente(){
        Long id =1L;
        CarroEntity carro = new CarroEntity("Sedan",0,2020);

        // "mocka" o metodo para retornar um vazio.
        Mockito.when(carroRepository.findById(Mockito.any())).thenReturn(Optional.empty());

        // captura o erro de metodo
        var erro = org.assertj.core.api.Assertions.catchThrowable(() -> carroService.atualizar(id,carro));

        // verifica a instancia do metodo
        org.assertj.core.api.Assertions.assertThat(erro).isInstanceOf(EntityNotFoundException.class);

        Mockito.verify(carroRepository, Mockito.never()).save(Mockito.any());

    }

    @Test
    void deveDarErroAoTentarDeletarCarroInexistente(){

        Mockito.when(carroRepository.findById(Mockito.any())).thenReturn(Optional.empty());

        Long id =1L;
        var erro = org.assertj.core.api.Assertions.catchThrowable(() -> carroService.deletar(id));

        org.assertj.core.api.Assertions.assertThat(erro).isInstanceOf(EntityNotFoundException.class);

        Mockito.verify(carroRepository, Mockito.never()).deleteById(Mockito.any());
    }
    @Test
    void deletarCarroInexistente(){
        Long id = 1L;
        CarroEntity carro = new CarroEntity("Sedan",10,2020);

        Mockito.when(carroRepository.findById(Mockito.any())).thenReturn(Optional.of(carro));

        carroService.deletar(id);


        Mockito.verify(carroRepository, Mockito.times(1)).deleteById(Mockito.any());
    }

    @Test
    void deveBuscarCarroPorId(){
        Long id = 1L;
        CarroEntity carro = new CarroEntity("Sedan",4,2020);

        Mockito.when(carroRepository.findById(Mockito.any())).thenReturn(Optional.of(carro));

        CarroEntity carroEncontrado = carroService.buscarPorId(id);

        org.assertj.core.api.Assertions.assertThat(carroEncontrado.getModelo()).isEqualTo("Sedan");
        org.assertj.core.api.Assertions.assertThat(carroEncontrado.getValorDiaria()).isEqualTo(4);
    }

    @Test
    void deveListarTodos(){
        CarroEntity carroEntity = new CarroEntity(1L, "Sedan", 100.0, 2020);
        CarroEntity carroEntity2 = new CarroEntity(1L, "civic", 100.0, 2020);

        List<CarroEntity> list = List.of(carroEntity, carroEntity2);

        Mockito.when(carroRepository.findAll()).thenReturn(list);

        List<CarroEntity> result = carroService.listarTodos();

        org.assertj.core.api.Assertions.assertThat(result).hasSize(2);

        Mockito.verify(carroRepository,Mockito.times(1)).findAll();

        Mockito.verifyNoMoreInteractions(carroRepository);
    }

}