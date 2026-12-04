package br.com.bibliotecafacil.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PessoaTest {
    @Test void subclassesOverridePersonType() {
        Pessoa leitor = new Usuario("Ana", "ana@example.com", "11999990000");
        Pessoa funcionario = new Funcionario("João", "joao@example.com", "F001");
        assertEquals("Leitor", leitor.getTipoPessoa());
        assertEquals("Funcionário", funcionario.getTipoPessoa());
    }

    @Test void javaBeanHasNoArgConstructorAndAccessors() {
        Usuario usuario = new Usuario();
        usuario.setNome("Maria");
        usuario.setEmail("maria@example.com");
        assertEquals("Maria", usuario.getNome());
        assertEquals("maria@example.com", usuario.getEmail());
    }
}
