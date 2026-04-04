package com.github.sergiocostaczr.locadora.model;

import com.github.sergiocostaczr.locadora.model.exception.ReservaInvalidaException;

public class Reserva {
    private Cliente cliente;

    private Carro carro;

    private Integer quantDias;

    public Reserva(Cliente cliente, Carro carro, Integer quantDias) {
        if (quantDias <= 0 ){
            throw new ReservaInvalidaException("Reserva Invalida");
        }
        this.cliente = cliente;
        this.carro = carro;
        this.quantDias = quantDias;
    }

    public Double totalReserva(){
        return carro.calcularValorAluguel(quantDias);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Carro getCarro() {
        return carro;
    }

    public Integer getQuantDias() {
        return quantDias;
    }
}
