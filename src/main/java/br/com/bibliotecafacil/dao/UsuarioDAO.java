package br.com.bibliotecafacil.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import br.com.bibliotecafacil.interfaces.Repositorio;
import br.com.bibliotecafacil.model.Usuario;
import br.com.bibliotecafacil.util.Conexao;

public class UsuarioDAO implements Repositorio<Usuario> {
    private Usuario mapear(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setId(rs.getInt("id")); u.setNome(rs.getString("nome"));
        u.setEmail(rs.getString("email")); u.setTelefone(rs.getString("telefone"));
        return u;
    }
    @Override public void salvar(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuarios(nome,email,telefone) VALUES(?,?,?)";
        try (Connection c=Conexao.conectar(); PreparedStatement ps=c.prepareStatement(sql)) {
            ps.setString(1,u.getNome()); ps.setString(2,u.getEmail()); ps.setString(3,u.getTelefone());
            ps.executeUpdate();
        }
    }
    @Override public List<Usuario> listar() throws SQLException {
        List<Usuario> lista=new ArrayList<>();
        try(Connection c=Conexao.conectar(); PreparedStatement ps=c.prepareStatement("SELECT * FROM usuarios ORDER BY nome");
            ResultSet rs=ps.executeQuery()) { while(rs.next()) lista.add(mapear(rs)); }
        return lista;
    }
    @Override public Usuario buscarPorId(int id) throws SQLException {
        try(Connection c=Conexao.conectar(); PreparedStatement ps=c.prepareStatement("SELECT * FROM usuarios WHERE id=?")) {
            ps.setInt(1,id); try(ResultSet rs=ps.executeQuery()) { return rs.next()?mapear(rs):null; }
        }
    }
    @Override public void atualizar(Usuario u) throws SQLException {
        String sql="UPDATE usuarios SET nome=?,email=?,telefone=? WHERE id=?";
        try(Connection c=Conexao.conectar(); PreparedStatement ps=c.prepareStatement(sql)) {
            ps.setString(1,u.getNome()); ps.setString(2,u.getEmail()); ps.setString(3,u.getTelefone()); ps.setInt(4,u.getId()); ps.executeUpdate();
        }
    }
    @Override public void excluir(int id) throws SQLException {
        try(Connection c=Conexao.conectar(); PreparedStatement ps=c.prepareStatement("DELETE FROM usuarios WHERE id=?")) {
            ps.setInt(1,id); ps.executeUpdate();
        }
    }
}
