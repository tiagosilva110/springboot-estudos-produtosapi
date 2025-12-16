package com.example.produtosapi.controller;

import com.example.produtosapi.model.ILogistica;
import com.example.produtosapi.model.ILogisticaLegado;
import com.example.produtosapi.model.Pedido;

public class LogisticaAdapter implements ILogistica {

    private ILogisticaLegado legado;

    public LogisticaAdapter(ILogisticaLegado legado) {
        this.legado = legado;
    }

    @Override
    public void enviar(Pedido pedido) {
        String endereco = pedido.getEndereco();
        String codigoRastreio = "Pedido - " + pedido.getId();
        legado.enviarPacote(endereco, codigoRastreio);
    }
}
