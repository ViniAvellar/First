package com.example.first;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "log")
public class Log {
    @Id
    @Column(name = "id_log", nullable = false)
    private Integer id;

    @Column(name = "data_ocorrido", nullable = false)
    private Instant dataOcorrido;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_usuario_responsavel", nullable = false)
    private Usuario idUsuarioResponsavel;

    @Lob
    @Column(name = "tipo_log", nullable = false)
    private String tipoLog;

    @Lob
    @Column(name = "mudanca")
    private String mudanca;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_protocolo_relacionado")
    private Protocolo idProtocoloRelacionado;

    @Column(name = "old_status")
    private Integer oldStatus;

    @Column(name = "new_status")
    private Integer newStatus;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Instant getDataOcorrido() {
        return dataOcorrido;
    }

    public void setDataOcorrido(Instant dataOcorrido) {
        this.dataOcorrido = dataOcorrido;
    }

    public Usuario getIdUsuarioResponsavel() {
        return idUsuarioResponsavel;
    }

    public void setIdUsuarioResponsavel(Usuario idUsuarioResponsavel) {
        this.idUsuarioResponsavel = idUsuarioResponsavel;
    }

    public String getTipoLog() {
        return tipoLog;
    }

    public void setTipoLog(String tipoLog) {
        this.tipoLog = tipoLog;
    }

    public String getMudanca() {
        return mudanca;
    }

    public void setMudanca(String mudanca) {
        this.mudanca = mudanca;
    }

    public Protocolo getIdProtocoloRelacionado() {
        return idProtocoloRelacionado;
    }

    public void setIdProtocoloRelacionado(Protocolo idProtocoloRelacionado) {
        this.idProtocoloRelacionado = idProtocoloRelacionado;
    }

    public Integer getOldStatus() {
        return oldStatus;
    }

    public void setOldStatus(Integer oldStatus) {
        this.oldStatus = oldStatus;
    }

    public Integer getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(Integer newStatus) {
        this.newStatus = newStatus;
    }

}