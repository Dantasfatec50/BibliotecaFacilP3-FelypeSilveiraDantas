package br.com.bibliotecafacil.model;

public class Usuario extends Pessoa {
    private static final long serialVersionUID = 1L;
    private int id;
    private String telefone;

    public Usuario() {}
    public Usuario(String nome, String email, String telefone) {
        super(nome, email);
        this.telefone = telefone;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    @Override public String getTipoPessoa() { return "Leitor"; }
}
