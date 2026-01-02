package Dados;

public class Pedido {
    private String produto;
    private String prazo;
    private String local;

    public Pedido(String produto, String prazo, String local) {
        this.produto = produto;
        this.prazo = prazo;
        this.local = local;
    }

    public String getProduto() { return produto; }
    public String getPrazo() { return prazo; }
    public String getLocal() { return local; }
}
