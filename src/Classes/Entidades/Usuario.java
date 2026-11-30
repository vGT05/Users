package Classes.Entidades;

public class Usuario {
    private int id;
    private String nome;
    private String email;
    private String senha;
    private String perfil;
    private boolean status;

    //Propriedades
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public boolean isStatus() {
        return status;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getPerfil() {
        return perfil;
    }
    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }

    //Construtor
    public Usuario(int id, String nome, String email, String senha, String perfil, boolean status) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;
        this.status = status;
    }
    public Usuario(String nome, String email, String senha, String perfil) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;
        this.status = true;
    }
    @Override
    public String toString(){
        String ativo = status ? "Ativo" : "Desativado";
        return "\nID: " + getId() +
                " | Nome: " + getNome() +
                " | E-mail: " + getEmail() +
                " | Perfil: " + getPerfil() +
                " | Status: " + ativo +
                "\n";

    }
}
