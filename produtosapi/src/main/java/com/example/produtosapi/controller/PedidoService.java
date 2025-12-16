package com.example.produtosapi.controller;
import com.example.produtosapi.model.ILogistica;
import com.example.produtosapi.model.Produto;
import com.example.produtosapi.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
public class PedidoService {

    private FabricaDePedidos fabricaDePedidos;
    private ILogistica logisticaAdapter;

    public PedidoService() {
        this.fabricaDePedidos = new FabricaDePedidos();
        ILogistica legado = new LogisticaLegadoService();
        this.logisticaAdapter = new LogisticaAdapter(legado);
    }

}
