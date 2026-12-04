package br.com.bibliotecafacil.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import br.com.bibliotecafacil.interfaces.Repositorio;
import br.com.bibliotecafacil.model.Livro;
import br.com.bibliotecafacil.util.Conexao;

public class LivroDAO implements Repositorio<Livro> {
    private Livro mapear(ResultSet rs) throws SQLException {
        Livro l = new Livro();
        l.setId(rs.getInt("id"));
        l.setTitulo(rs.getString("titulo"));
        l.setAutor(rs.getString("autor"));
        l.setIsbn(rs.getString("isbn"));
        l.setAnoPublicacao(rs.getInt("ano_publicacao"));
        l.setQuantidade(rs.getInt("quantidade"));
        l.setDisponiveis(rs.getInt("disponiveis"));
        return l;
    }

    @Override public void salvar(Livro l) throws SQLException {
        String sql = "INSERT INTO livros(titulo,autor,isbn,ano_publicacao,quantidade,disponiveis) VALUES(?,?,?,?,?,?)";
        try (Connection c = Conexao.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, l.getTitulo()); ps.setString(2, l.getAutor());
            ps.setString(3, l.getIsbn()); ps.setInt(4, l.getAnoPublicacao());
            ps.setInt(5, l.getQuantidade()); ps.setInt(6, l.getDisponiveis());
            ps.executeUpdate();
        }
    }

    @Override public List<Livro> listar() throws SQLException {
        List<Livro> lista = new ArrayList<>();
        try (Connection c = Conexao.conectar();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM livros ORDER BY titulo");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    @Override public Livro buscarPorId(int id) throws SQLException {
        try (Connection c = Conexao.conectar();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM livros WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; }
        }
    }

    @Override public void atualizar(Livro l) throws SQLException {
        String sql = "UPDATE livros SET titulo=?,autor=?,isbn=?,ano_publicacao=?,quantidade=?,disponiveis=? WHERE id=?";
        try (Connection c = Conexao.conectar(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, l.getTitulo()); ps.setString(2, l.getAutor());
            ps.setString(3, l.getIsbn()); ps.setInt(4, l.getAnoPublicacao());
            ps.setInt(5, l.getQuantidade()); ps.setInt(6, l.getDisponiveis());
            ps.setInt(7, l.getId()); ps.executeUpdate();
        }
    }

    @Override public void excluir(int id) throws SQLException {
        try (Connection c = Conexao.conectar();
             PreparedStatement ps = c.prepareStatement("DELETE FROM livros WHERE id=?")) {
            ps.setInt(1, id); ps.executeUpdate();
        }
    }
}
