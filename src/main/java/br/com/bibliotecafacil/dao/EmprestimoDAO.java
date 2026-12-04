package br.com.bibliotecafacil.dao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import br.com.bibliotecafacil.model.*;
import br.com.bibliotecafacil.util.Conexao;

public class EmprestimoDAO {
    public void registrar(int livroId, int usuarioId) throws SQLException {
        String lock = "SELECT disponiveis FROM livros WHERE id=? FOR UPDATE";
        String insert = "INSERT INTO emprestimos(livro_id,usuario_id,data_emprestimo,status) VALUES(?,?,?,'ATIVO')";
        String update = "UPDATE livros SET disponiveis=disponiveis-1 WHERE id=? AND disponiveis>0";
        try (Connection c=Conexao.conectar()) {
            c.setAutoCommit(false);
            try {
                int disponiveis;
                try(PreparedStatement ps=c.prepareStatement(lock)) {
                    ps.setInt(1,livroId);
                    try(ResultSet rs=ps.executeQuery()) {
                        if(!rs.next()) throw new IllegalArgumentException("Livro não encontrado.");
                        disponiveis=rs.getInt(1);
                    }
                }
                if(disponiveis<=0) throw new IllegalArgumentException("Não há exemplares disponíveis.");
                try(PreparedStatement ps=c.prepareStatement("SELECT id FROM usuarios WHERE id=?")) {
                    ps.setInt(1,usuarioId);
                    try(ResultSet rs=ps.executeQuery()) {
                        if(!rs.next()) throw new IllegalArgumentException("Usuário não encontrado.");
                    }
                }
                try(PreparedStatement ps=c.prepareStatement(update)) {
                    ps.setInt(1,livroId);
                    if(ps.executeUpdate()!=1) throw new IllegalArgumentException("Não foi possível atualizar o estoque.");
                }
                try(PreparedStatement ps=c.prepareStatement(insert)) {
                    ps.setInt(1,livroId); ps.setInt(2,usuarioId); ps.setDate(3,Date.valueOf(LocalDate.now())); ps.executeUpdate();
                }
                c.commit();
            } catch(Exception e) {
                c.rollback();
                if(e instanceof SQLException se) throw se;
                if(e instanceof RuntimeException re) throw re;
                throw new SQLException(e);
            } finally { c.setAutoCommit(true); }
        }
    }

    public void devolver(int emprestimoId) throws SQLException {
        String busca="SELECT livro_id,status FROM emprestimos WHERE id=? FOR UPDATE";
        try(Connection c=Conexao.conectar()) {
            c.setAutoCommit(false);
            try {
                int livroId;
                try(PreparedStatement ps=c.prepareStatement(busca)) {
                    ps.setInt(1,emprestimoId);
                    try(ResultSet rs=ps.executeQuery()) {
                        if(!rs.next()) throw new IllegalArgumentException("Empréstimo não encontrado.");
                        if("DEVOLVIDO".equals(rs.getString("status"))) throw new IllegalArgumentException("Este empréstimo já foi devolvido.");
                        livroId=rs.getInt("livro_id");
                    }
                }
                try(PreparedStatement ps=c.prepareStatement("UPDATE emprestimos SET status='DEVOLVIDO',data_devolucao=? WHERE id=?")) {
                    ps.setDate(1,Date.valueOf(LocalDate.now())); ps.setInt(2,emprestimoId); ps.executeUpdate();
                }
                try(PreparedStatement ps=c.prepareStatement("UPDATE livros SET disponiveis=disponiveis+1 WHERE id=?")) {
                    ps.setInt(1,livroId); ps.executeUpdate();
                }
                c.commit();
            } catch(Exception e) {
                c.rollback();
                if(e instanceof SQLException se) throw se;
                if(e instanceof RuntimeException re) throw re;
                throw new SQLException(e);
            } finally { c.setAutoCommit(true); }
        }
    }

    public List<Emprestimo> listar() throws SQLException {
        List<Emprestimo> lista=new ArrayList<>();
        String sql="SELECT e.id,e.data_emprestimo,e.data_devolucao,e.status,"+
            "l.id livro_id,l.titulo,l.autor,l.isbn,l.ano_publicacao,l.quantidade,l.disponiveis,"+
            "u.id usuario_id,u.nome,u.email,u.telefone "+
            "FROM emprestimos e JOIN livros l ON l.id=e.livro_id JOIN usuarios u ON u.id=e.usuario_id "+
            "ORDER BY e.id DESC";
        try(Connection c=Conexao.conectar(); PreparedStatement ps=c.prepareStatement(sql); ResultSet rs=ps.executeQuery()) {
            while(rs.next()) {
                Livro l=new Livro(); l.setId(rs.getInt("livro_id")); l.setTitulo(rs.getString("titulo"));
                l.setAutor(rs.getString("autor")); l.setIsbn(rs.getString("isbn"));
                l.setAnoPublicacao(rs.getInt("ano_publicacao")); l.setQuantidade(rs.getInt("quantidade")); l.setDisponiveis(rs.getInt("disponiveis"));
                Usuario u=new Usuario(); u.setId(rs.getInt("usuario_id")); u.setNome(rs.getString("nome"));
                u.setEmail(rs.getString("email")); u.setTelefone(rs.getString("telefone"));
                Emprestimo e=new Emprestimo(); e.setId(rs.getInt("id")); e.setLivro(l); e.setUsuario(u);
                e.setDataEmprestimo(rs.getDate("data_emprestimo").toLocalDate());
                Date devolucao=rs.getDate("data_devolucao"); e.setDataDevolucao(devolucao==null?null:devolucao.toLocalDate());
                e.setStatus(rs.getString("status")); lista.add(e);
            }
        }
        return lista;
    }
}
