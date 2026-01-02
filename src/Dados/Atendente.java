package Dados;

public class Atendente {
    private String nome;
    private String cpf;
    private String cargo;
    private String turno;
    private double salario;

    public Atendente(String nome, String cpf, String cargo, String turno, double salario) {
        this.nome = nome;
        this.cpf = cpf;
        this.cargo = cargo;
        this.turno = turno;
        this.salario = salario;
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getCargo() { return cargo; }
    public String getTurno() { return turno; }
    public double getSalario() { return salario; }
}
