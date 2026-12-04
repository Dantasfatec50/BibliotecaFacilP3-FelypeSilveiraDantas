package br.com.bibliotecafacil.model;

public class Funcionario extends Pessoa {
    private static final long serialVersionUID = 1L;
    private String matricula;

    public Funcionario() {}
    public Funcionario(String nome, String email, String matricula) {
        super(nome, email);
        this.matricula = matricula;
    }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    @Override public String getTipoPessoa() { return "Funcionário"; }
}
