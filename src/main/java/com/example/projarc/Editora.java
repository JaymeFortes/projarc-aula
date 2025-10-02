package com.example.projarc;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Editora {

    @Id
    private Long id;
    private String nome;

    public Editora(long id, String nome) {
        this.nome = nome;
        this.id = id;
    }

    public Editora() {}
}
