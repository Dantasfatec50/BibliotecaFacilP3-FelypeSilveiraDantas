package br.com.bibliotecafacil.service;

import java.sql.SQLException;
import java.util.List;
import br.com.bibliotecafacil.dao.LivroDAO;
import br.com.bibliotecafacil.model.Livro;

public class BibliotecaService {
    private final LivroDAO dao = new LivroDAO();

    private void validar(Livro l) {
        if (l == null) throw new IllegalArgumentException("Livro inválido.");
        l.setTitulo(Validador.obrigatorio(l.getTitulo(),"Título"));
        l.setAutor(Validador.obrigatorio(l.getAutor(),"Autor"));
        Validador.anoPublicacao(l.getAnoPublicacao());
        Validador.quantidade(l.getQuantidade());
        if (l.getIsbn()!=null && l.getIsbn().length()>20) throw new IllegalArgumentException("ISBN deve ter até 20 caracteres.");
    }
    public void cadastrarLivro(Livro l) throws SQLException {
        validar(l); l.setDisponiveis(l.getQuantidade()); dao.salvar(l);
    }
    public List<Livro> listarLivros() throws SQLException { return dao.listar(); }
    public Livro buscarLivro(int id) throws SQLException {
        if(id<=0) throw new IllegalArgumentException("ID inválido.");
        return dao.buscarPorId(id);
    }
    public void atualizarLivro(Livro l) throws SQLException {
        validar(l);
        if(l.getId()<=0) throw new IllegalArgumentException("ID inválido.");
        Livro atual=dao.buscarPorId(l.getId());
        if(atual==null) throw new IllegalArgumentException("Livro não encontrado.");
        int emprestados=atual.getQuantidade()-atual.getDisponiveis();
        if(l.getQuantidade()<emprestados) throw new IllegalArgumentException("Quantidade menor que os exemplares emprestados.");
        l.setDisponiveis(l.getQuantidade()-emprestados);
        dao.atualizar(l);
    }
    public void excluirLivro(int id) throws SQLException {
        if(id<=0 || dao.buscarPorId(id)==null) throw new IllegalArgumentException("Livro não encontrado.");
        dao.excluir(id);
    }
}
