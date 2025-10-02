package com.example.projarc;

import java.util.List;

public interface IEditoraRepository {
    Editora getEditoraId(long id);
    List<Editora> getEditoras();
}
