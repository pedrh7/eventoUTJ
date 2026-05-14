package com.evento.evento.entities;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "tb_bloco")
public class Bloco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Instant inicio;
    private Instant fim;

    @ManyToOne
    @JoinColumn(name = "atividade_id")
    private Atividade atividade;

    public Bloco() {
    }

    public Bloco(Long id, Instant inicio, Instant fim) {
        this.id = id;
        this.inicio = inicio;
        this.fim = fim;
    }

    public Long getId() {
        return id;
    }

    public Instant getInicio() {
        return inicio;
    }

    public Instant getFim() {
        return fim;
    }

    public Atividade getAtividade() {
        return atividade;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setInicio(Instant inicio) {
        this.inicio = inicio;
    }

    public void setFim(Instant fim) {
        this.fim = fim;
    }

    public void setAtividade(Atividade atividade) {
        this.atividade = atividade;
    }
}