package dev.portfolio.cadastrandousuarios.models;

public class UserModel {

    private Long id;
    private String nome;
    private String email;
    private String idade;

    public UserModel() {
    }

    public UserModel(Long id, String nome, String email, String idade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIdade() {
        return idade;
    }

    public void setIdade(String idade) {
        this.idade = idade;
    }
}
