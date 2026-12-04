package br.com.bibliotecafacil.service;

import java.sql.SQLException;
import java.util.List;
import br.com.bibliotecafacil.dao.EmprestimoDAO;
import br.com.bibliotecafacil.model.Emprestimo;

public class EmprestimoService {
    private final EmprestimoDAO dao = new EmprestimoDAO();
    public void registrar(int livroId,int usuarioId) throws SQLException {
        if(livroId<=0 || usuarioId<=0) throw new IllegalArgumentException("Selecione um livro e um usuário.");
        dao.registrar(livroId,usuarioId);
    }
    public void devolver(int id) throws SQLException {
        if(id<=0) throw new IllegalArgumentException("Empréstimo inválido.");
        dao.devolver(id);
    }
    public List<Emprestimo> listar() throws SQLException { return dao.listar(); }
}
