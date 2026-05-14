package com.evento.evento.config;

import com.evento.evento.entities.*;
import com.evento.evento.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.Instant;
import java.util.List;

@Configuration
public class TestConfig implements CommandLineRunner {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private AtividadeRepository atividadeRepository;

    @Autowired
    private ParticipanteRepository participanteRepository;

    @Autowired
    private BlocoRepository blocoRepository;

    @Override
    public void run(String... args) throws Exception {

        Categoria c1 = new Categoria(null, "Curso");
        Categoria c2 = new Categoria(null, "Oficina");

        categoriaRepository.saveAll(List.of(c1, c2));

        Atividade a1 = new Atividade(null,
                "Curso de HTML",
                "Aprenda HTML de forma prática",
                80.0);

        Atividade a2 = new Atividade(null,
                "Oficina de Git",
                "Controle de versão com Git",
                50.0);

        a1.setCategoria(c1);
        a2.setCategoria(c2);

        atividadeRepository.saveAll(List.of(a1, a2));

        Participante p1 = new Participante(null,
                "Maria",
                "maria@gmail.com");

        Participante p2 = new Participante(null,
                "João",
                "joao@gmail.com");

        participanteRepository.saveAll(List.of(p1, p2));

        a1.getParticipantes().add(p1);
        a1.getParticipantes().add(p2);

        a2.getParticipantes().add(p2);

        atividadeRepository.saveAll(List.of(a1, a2));

        Bloco b1 = new Bloco(null,
                Instant.parse("2026-05-13T09:00:00Z"),
                Instant.parse("2026-05-13T11:00:00Z"));

        Bloco b2 = new Bloco(null,
                Instant.parse("2026-05-14T14:00:00Z"),
                Instant.parse("2026-05-14T16:00:00Z"));

        b1.setAtividade(a1);
        b2.setAtividade(a2);

        blocoRepository.saveAll(List.of(b1, b2));
    }
}