package com.example.projarc;

import java.util.List;


    public interface IAcervoRepository {
        List<Livro> getLivros();
        Livro getLivroId(long id);
    }
