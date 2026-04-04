package com.github.sergiocostaczr.locadora.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarroTest {

    @Test
    @DisplayName("Deve calcular o valor correto do alugel")
    void deveCalcularValorAluguel(){
        // 1. Cenário
        Carro carro = new Carro("Sedan", 100.0);

        // 2. Execução
        double total = carro.calcularValorAluguel(3);

        // 3. Verificação
        Assertions.assertEquals(300, total);
    }

    @Test
    void deveCalcularValorAluguelComDesconto(){
        // 1. Cenário
        Carro carro = new Carro("Sedan", 100.0);
        int quantidadeDias = 6;

        // 2. Execução
        Double total = carro.calcularValorAluguel(quantidadeDias);

        Assertions.assertEquals(550,total);
    }
}
