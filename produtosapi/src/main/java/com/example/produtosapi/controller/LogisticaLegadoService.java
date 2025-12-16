package com.example.produtosapi.controller;

import com.example.produtosapi.model.ILogisticaLegado;

public class LogisticaLegadoService implements ILogisticaLegado {

    @Override
    public void enviarPacote(String endereco, String codigoRastreio) {
        System.out.println("Enviando pacote " + codigoRastreio + " para " + endereco);
    }
}
