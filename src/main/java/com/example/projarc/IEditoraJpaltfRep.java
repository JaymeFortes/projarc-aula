package com.example.projarc;

import org.springframework.data.repository.CrudRepository;

import java.util.List;


public interface IEditoraJpaltfRep extends CrudRepository<Editora, Long> {
    Editora findById(long id);
    List<Editora> findAll();
}

