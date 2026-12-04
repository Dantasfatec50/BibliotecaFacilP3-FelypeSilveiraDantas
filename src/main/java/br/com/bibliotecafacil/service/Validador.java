package br.com.bibliotecafacil.service;

import java.time.Year;

public final class Validador {
    private Validador() {}
    public static String obrigatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException(campo + " é obrigatório.");
        return valor.trim();
    }
    public static void anoPublicacao(int ano) {
        if (ano < 1 || ano > Year.now().getValue()) throw new IllegalArgumentException("Ano de publicação inválido.");
    }
    public static void quantidade(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
    }
    public static void email(String email) {
        if (email == null || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"))
            throw new IllegalArgumentException("Informe um e-mail válido.");
    }
}
