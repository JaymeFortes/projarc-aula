package com.example.projarc;


import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface IAcervoJpaItfRep extends CrudRepository<Livro,Long>{
    List<Livro> findAll();
    Livro findById(long id);
}