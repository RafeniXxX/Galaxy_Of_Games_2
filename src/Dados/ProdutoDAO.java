package Dados;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public static void inserir(Produto p) {
        String sql = "INSERT INTO produto (nome, categoria, preco, estoque) VALUES (?, ?, ?, ?)";

        try (Connection con = Conexao.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNome());
            ps.setString(2, p.getCategoria());
            ps.setDouble(3, p.getPreco());
            ps.setInt(4, p.getEstoque()); // o estoque vai pro banco

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao inserir produto: " + e.getMessage());
        }
    }
       // === LISTAR ===
    public static List<Produto> listar() {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT * FROM produto";

        try (Connection con = Conexao.get();
             PreparedStatement ps = con.prepareStatement(sql);
             var rs = ps.executeQuery()) {

            while (rs.next()) {
                Produto p = new Produto(
                    rs.getString("nome"),
                    rs.getString("categoria"),
                    rs.getDouble("preco"),
                    rs.getInt("estoque")
                );
                lista.add(p);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }
   public static void excluirPorNome(String nome) {
    String sql = "DELETE FROM produto WHERE nome = ?";

    try (Connection con = Conexao.get();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, nome);
        ps.executeUpdate();

    } catch (Exception e) {
        throw new RuntimeException(e);
    }
}


}
