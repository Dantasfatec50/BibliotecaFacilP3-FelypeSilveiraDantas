package br.com.bibliotecafacil.service;

import java.sql.SQLException;
import java.util.List;
import br.com.bibliotecafacil.dao.UsuarioDAO;
import br.com.bibliotecafacil.model.Usuario;

public class UsuarioService {
    private final UsuarioDAO dao = new UsuarioDAO();
    private void validar(Usuario u) {
        if(u==null) throw new IllegalArgumentException("Usuário inválido.");
        u.setNome(Validador.obrigatorio(u.getNome(),"Nome"));
        u.setEmail(Validador.obrigatorio(u.getEmail(),"E-mail").toLowerCase());
        Validador.email(u.getEmail());
        if(u.getTelefone()!=null && u.getTelefone().length()>30) throw new IllegalArgumentException("Telefone deve ter até 30 caracteres.");
    }
    public void salvar(Usuario u) throws SQLException { validar(u); dao.salvar(u); }
    public void atualizar(Usuario u) throws SQLException {
        validar(u);
        if(u.getId()<=0 || dao.buscarPorId(u.getId())==null) throw new IllegalArgumentException("Usuário não encontrado.");
        dao.atualizar(u);
    }
    public Usuario buscar(int id) throws SQLException { return id>0?dao.buscarPorId(id):null; }
    public List<Usuario> listar() throws SQLException { return dao.listar(); }
    public void excluir(int id) throws SQLException {
        if(id<=0 || dao.buscarPorId(id)==null) throw new IllegalArgumentException("Usuário não encontrado.");
        dao.excluir(id);
    }
}
