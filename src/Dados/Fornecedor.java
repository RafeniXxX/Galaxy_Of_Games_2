package Dados;

public class Fornecedor {
    private String nome;
    private String cnpj;
    private String cidade;
    private String estado;
    private String email;
    private String telefone;

    public Fornecedor(String nome, String cnpj, String cidade, String estado, String email, String telefone) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.cidade = cidade;
        this.estado = estado;
        this.email = email;
        this.telefone = telefone;
    }

    public String getNome() { return nome; }
    public String getCnpj() { return cnpj; }
    public String getCidade() { return cidade; }
    public String getEstado() { return estado; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
}
