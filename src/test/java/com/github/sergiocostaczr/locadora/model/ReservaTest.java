package com.github.sergiocostaczr.locadora.model;

import com.github.sergiocostaczr.locadora.exception.ReservaInvalidaException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;




public class ReservaTest{
    private Cliente cliente;
    private Carro carro;

    @BeforeEach // Metodo é executado antes de cada teste.
    void setUp(){
        cliente = new Cliente("Joao");
        carro = new Carro("Ford",100.0);
    }


    @Test
    void deveCriarUmaReserva(){
        Cliente cliente1 = new Cliente("Pedro");
        Carro carro1 = new Carro("Hatcj", 50.0);
        var dias = 5;

        Reserva reserva = new Reserva(cliente1, carro1, dias);

        Assertions.assertNotNull(reserva);
        Assertions.assertDoesNotThrow(()-> new Reserva(cliente,carro,2));

    }

    @Test
    void deveDarErroAoCriarUmaReservaComDiasNegativos(){

        Assertions.assertThrows(ReservaInvalidaException.class, ()-> new Reserva(cliente,carro,0));


        //AssertJ
        Throwable erro = org.assertj.core.api.Assertions.catchThrowable(() -> new Reserva(cliente, carro, 0));

        org.assertj.core.api.Assertions.assertThat(erro)
                .isInstanceOf(ReservaInvalidaException.class)
                .hasMessage("Reserva Invalida");

    }

    @Test
    void deveCalcularOTotaldoAluguel(){
        Reserva reserva = new Reserva(cliente, carro, 2);

        var total = reserva.totalReserva();

        Assertions.assertEquals(200,total);


    }


}
