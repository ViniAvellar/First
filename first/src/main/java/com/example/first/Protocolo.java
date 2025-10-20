package com.example.first;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "protocolo")
public class Protocolo {
    @Id
    @Column(name = "id_protocolo", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_objeto", nullable = false)
    private Objeto idObjeto;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_usuario_criador", nullable = false)
    private Usuario idUsuarioCriador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_fechador")
    private Usuario idUsuarioFechador;

    @Column(name = "id_status", nullable = false)
    private Integer idStatus;

    @Column(name = "data_criacao", nullable = false)
    private Instant dataCriacao;

    @Column(name = "data_fechamento")
    private Instant dataFechamento;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Objeto getIdObjeto() {
        return idObjeto;
    }

    public void setIdObjeto(Objeto idObjeto) {
        this.idObjeto = idObjeto;
    }

    public Usuario getIdUsuarioCriador() {
        return idUsuarioCriador;
    }

    public void setIdUsuarioCriador(Usuario idUsuarioCriador) {
        this.idUsuarioCriador = idUsuarioCriador;
    }

    public Usuario getIdUsuarioFechador() {
        return idUsuarioFechador;
    }

    public void setIdUsuarioFechador(Usuario idUsuarioFechador) {
        this.idUsuarioFechador = idUsuarioFechador;
    }

    public Integer getIdStatus() {
        return idStatus;
    }

    public void setIdStatus(Integer idStatus) {
        this.idStatus = idStatus;
    }

    public Instant getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Instant dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Instant getDataFechamento() {
        return dataFechamento;
    }

    public void setDataFechamento(Instant dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

}