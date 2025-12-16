package com.example.produtosapi.controller;

import com.example.produtosapi.model.IPedido;
import com.example.produtosapi.model.PedidoComum;
import com.example.produtosapi.model.PedidoExpresso;
import com.example.produtosapi.model.TipoPedido;

public class FabricaDePedidos {
    public IPedido criarPedido(TipoPedido tipo) {
        if (tipo == TipoPedido.COMUM) {
            return new PedidoComum();
        } else if (tipo == TipoPedido.EXPRESSO) {
            return new PedidoExpresso();
        }
        return null;
    }
}
