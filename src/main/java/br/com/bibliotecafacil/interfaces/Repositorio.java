package br.com.bibliotecafacil.interfaces;

import java.sql.SQLException;
import java.util.List;

public interface Repositorio<T> {
    void salvar(T entidade) throws SQLException;
    List<T> listar() throws SQLException;
    T buscarPorId(int id) throws SQLException;
    void atualizar(T entidade) throws SQLException;
    void excluir(int id) throws SQLException;
}
