package com.example.produtosapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.stat.internal.StatsHelper;
import org.springframework.context.annotation.Primary;

import java.util.Date;

@Entity
@Table(name="pedido")
public class Pedido {

    @Id
    @Column(name = "id")
    private int id;

    @Column(name = "datacriacao")
    private Date dataCriacao;

    @Column(name = "statuspedido")
    private Status statusPedido;

    @Column(name = "endereco")
    private String endereco;

    @Column(name = "itens")
    private Produto[] itens;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Status getStatusPedido() {
        return statusPedido;
    }

    public void setStatusPedido(Status statusPedido) {
        this.statusPedido = statusPedido;
    }

    public Produto[] getItens() {
        return itens;
    }

    public void setItens(Produto[] itens) {
        this.itens = itens;
    }
}
