package com.github.sergiocostaczr.locadora.service;

import com.github.sergiocostaczr.locadora.entity.CarroEntity;
import com.github.sergiocostaczr.locadora.repository.CarroRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceUnit;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {

    private final CarroRepository carroRepository;

    public CarroService(CarroRepository carroRepository) {
        this.carroRepository = carroRepository;
    }

    public CarroEntity salvar(CarroEntity carro){
        if (carro.getValorDiaria() <= 0 ){
            throw new IllegalArgumentException("Preco da diaria nao pode ser negativo");
        }
        return carroRepository.save(carro);
    }

    public CarroEntity atualizar(Long id, CarroEntity carroAtualizado){
        CarroEntity carroExistente = carroRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Carro não encontrada"));

        carroExistente.setAno(carroAtualizado.getAno());
        carroExistente.setModelo(carroAtualizado.getModelo());
        carroExistente.setValorDiaria(carroAtualizado.getValorDiaria());
        return carroRepository.save(carroExistente);
    }

    public void deletar(Long id){
        CarroEntity carroExistente = carroRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Carro não encontrada"));

        carroRepository.deleteById(carroExistente.getId());
    }
    public CarroEntity buscarPorId(Long id){
        return  carroRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Carro não encontrada"));

    }

    public List<CarroEntity> listarTodos (){
        return carroRepository.findAll();
    }
}
